/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.DebugProbesKt
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.CallableReference
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CancellableContinuation
 *  kotlinx.coroutines.CancellableContinuationImpl
 *  kotlinx.coroutines.CompletableDeferred
 *  kotlinx.coroutines.CompletableDeferredKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.TimeoutCancellationException
 *  kotlinx.coroutines.TimeoutKt
 *  kotlinx.coroutines.channels.Channel
 *  kotlinx.coroutines.channels.ChannelIterator
 *  kotlinx.coroutines.channels.ChannelKt
 *  kotlinx.coroutines.channels.ChannelResult
 *  kotlinx.coroutines.channels.SendChannel
 *  kotlinx.coroutines.flow.Flow
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonArray
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementBuildersKt
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonObject
 *  kotlinx.serialization.json.JsonObjectBuilder
 *  kotlinx.serialization.json.JsonPrimitive
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.cast.CastV2Message;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastClientKt;
import com.darkdeveloper.kawaiianimes.data.cast.ChromecastException;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.lang.invoke.LambdaMetafactory;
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
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.CallableReference;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelIterator;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.Flow;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u0000 \u0081\u00012\u00060\u0001j\u0002`\u0002:\u0006~\u007f\u0080\u0001\u0081\u0001Bs\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012:\b\u0002\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f\u00a2\u0006\u0004\b\u0013\u0010\u0014J \u00109\u001a\u00020:2\u0006\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0010\u0010>\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0016\u0010?\u001a\u00020:2\u0006\u0010@\u001a\u00020\u0007H\u0086@\u00a2\u0006\u0002\u0010AJ6\u0010B\u001a\u00020:2\u0006\u0010C\u001a\u00020\u00072\u0006\u0010D\u001a\u00020\u00072\u0006\u0010E\u001a\u00020\u00072\u0006\u0010F\u001a\u00020\u000f2\u0006\u0010G\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010HJ \u0010I\u001a\u0004\u0018\u00010\u00072\u000e\u0010J\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070KH\u0082@\u00a2\u0006\u0002\u0010LJ\u0006\u0010M\u001a\u00020:J\u0006\u0010N\u001a\u00020$J\u0006\u0010O\u001a\u00020$J\u0006\u0010P\u001a\u00020$J\u000e\u0010Q\u001a\u00020$2\u0006\u0010R\u001a\u00020\u000fJ\u000e\u0010S\u001a\u00020$2\u0006\u0010T\u001a\u00020UJ\u000e\u0010V\u001a\u00020$2\u0006\u0010W\u001a\u00020$J\u0006\u0010X\u001a\u00020:J+\u0010Y\u001a\u00020$2\u0006\u0010Z\u001a\u00020\u00072\u0019\b\u0002\u0010[\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\\u00a2\u0006\u0002\b^H\u0002J\u000e\u0010_\u001a\u00020:H\u0086@\u00a2\u0006\u0002\u0010`J!\u0010a\u001a\u00020$2\u0017\u0010b\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\\u00a2\u0006\u0002\b^H\u0002J4\u0010c\u001a\u0004\u0018\u0001Hd\"\u0004\b\u0000\u0010d2\u001c\u0010e\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002Hd0f\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\\H\u0082@\u00a2\u0006\u0002\u0010gJ\b\u0010h\u001a\u00020\u000bH\u0002J9\u0010i\u001a\u00020:2\u0006\u0010j\u001a\u00020\u00072\u0006\u0010k\u001a\u00020\u00072\u0006\u0010l\u001a\u00020\u00072\u0017\u0010b\u001a\u0013\u0012\u0004\u0012\u00020]\u0012\u0004\u0012\u00020:0\\\u00a2\u0006\u0002\b^H\u0002J\u0010\u0010m\u001a\u00020:2\u0006\u0010=\u001a\u00020\rH\u0002J\u0010\u0010n\u001a\u00020:2\u0006\u0010o\u001a\u00020\u001dH\u0002J\u0010\u0010p\u001a\u00020:2\u0006\u0010q\u001a\u00020rH\u0002J\u0010\u0010s\u001a\u00020:2\u0006\u0010q\u001a\u00020rH\u0002J+\u0010t\u001a\u00020:2\b\u0010u\u001a\u0004\u0018\u00010\u000b2\b\u0010v\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010w\u001a\u00020$H\u0002\u00a2\u0006\u0002\u0010xJ\b\u0010y\u001a\u00020:H\u0002J\b\u0010z\u001a\u00020:H\u0016J\b\u0010{\u001a\u00020\u000fH\u0002J\u0016\u0010|\u001a\u0004\u0018\u00010\u0007*\u00020r2\u0006\u0010}\u001a\u00020\u0007H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R@\u0010\u0005\u001a4\u0012\u0013\u0012\u00110\u0007\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u000b\u00a2\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"0\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010%\u001a\u0004\u0018\u00010\rX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u000fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010)\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010+\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010,\u001a\u0004\u0018\u00010*X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010-\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010.\u001a\u0004\u0018\u00010/X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0019\u00101\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 02\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u00104R\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\"02\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u00104R\u0017\u00107\u001a\b\u0012\u0004\u0012\u00020$02\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00104\u00ca\u0001\u000e\b\u0083\u0001\u0012\t\b\u0084\u0001\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0082\u0001"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "openSocket", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "host", "", "port", "Ljava/net/Socket;", "heartbeatMs", "", "requestTimeoutMs", "transportTimeoutMs", "heartbeatTimeoutMs", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;JJJJ)V", "log", "Lco/touchlab/kermit/Logger;", "requestIds", "Ljava/util/concurrent/atomic/AtomicInteger;", "connectionLock", "", "outgoing", "Lkotlinx/coroutines/channels/Channel;", "Lcom/darkdeveloper/kawaiianimes/data/cast/CastV2Message;", "_media", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Media;", "_receiver", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "_lost", "", "socket", "closed", "lastPongMs", "lastMediaStatusMs", "writerJob", "Lkotlinx/coroutines/Job;", "readerJob", "heartbeatJob", "transportId", "pendingLoad", "Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Load;", "loadedUrl", "media", "Lkotlinx/coroutines/flow/StateFlow;", "getMedia", "()Lkotlinx/coroutines/flow/StateFlow;", "receiver", "getReceiver", "lost", "getLost", "connect", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ownSocket", "opened", "startWriter", "launch", "appId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "url", "title", "contentType", "startMs", "durationMs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "awaitLoad", "result", "Lkotlinx/coroutines/CompletableDeferred;", "(Lkotlinx/coroutines/CompletableDeferred;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "requestStatus", "play", "pause", "stopMedia", "seek", "positionMs", "setVolume", "level", "", "setMuted", "muted", "stopApplication", "mediaCommand", "type", "extra", "Lkotlin/Function1;", "Lkotlinx/serialization/json/JsonObjectBuilder;", "Lkotlin/ExtensionFunctionType;", "stopAndClose", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiverCommand", "build", "awaitOrLost", "T", "block", "Lkotlin/coroutines/Continuation;", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nextId", "send", "source", "destination", "namespace", "readLoop", "handle", "message", "readReceiver", "body", "Lkotlinx/serialization/json/JsonObject;", "readMedia", "settleLoad", "requestId", "failure", "verifiedContent", "(Ljava/lang/Integer;Ljava/lang/String;Z)V", "markLost", "close", "nowMs", "string", "key", "Media", "Receiver", "Load", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nChromecastClient.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 JsonElementBuilders.kt\nkotlinx/serialization/json/JsonElementBuildersKt\n+ 5 Logger.kt\nco/touchlab/kermit/Logger\n+ 6 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n*L\n1#1,433:1\n433#2,10:434\n1#3:444\n29#4,3:445\n85#4:460\n29#4,2:461\n85#4:463\n29#4,3:464\n31#4:467\n85#4:468\n29#4,3:469\n85#4:472\n29#4,3:473\n71#5,2:448\n73#5:459\n31#6,9:450\n*S KotlinDebug\n*F\n+ 1 ChromecastClient.kt\ncom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient\n*L\n95#1:434,10\n284#1:445,3\n178#1:460\n178#1:461,2\n183#1:463\n183#1:464,3\n178#1:467\n230#1:468\n230#1:469,3\n235#1:472\n235#1:473,3\n295#1:448,2\n295#1:459\n295#1:450,9\n*E\n"})
public final class ChromecastClient
implements AutoCloseable {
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
    private static final long HEARTBEAT_MS = 5000L;
    private static final long REQUEST_TIMEOUT_MS = 15000L;

    /*
     * WARNING - void declaration
     */
    private ChromecastClient(CoroutineScope scope, Function2<? super String, ? super Integer, ? extends Socket> openSocket, long heartbeatMs, long requestTimeoutMs, long transportTimeoutMs, long heartbeatTimeoutMs) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)scope, (String)"scope");
        this.scope = var1_1;
        this.openSocket = var2_2;
        this.heartbeatMs = var3_3;
        this.requestTimeoutMs = requestTimeoutMs;
        this.transportTimeoutMs = transportTimeoutMs;
        this.heartbeatTimeoutMs = heartbeatTimeoutMs;
        this.log = Logger.Companion.withTag("ChromecastClient");
        this.requestIds = new AtomicInteger(1);
        this.connectionLock = new Object();
        this.outgoing = ChannelKt.Channel$default((int)64, null, null, (int)6, null);
        this._media = StateFlowKt.MutableStateFlow(null);
        this._receiver = StateFlowKt.MutableStateFlow(null);
        this._lost = StateFlowKt.MutableStateFlow((Object)Boolean.FALSE);
        this.lastPongMs = System.nanoTime() / 1000000L;
        this.lastMediaStatusMs = System.nanoTime() / 1000000L;
        this.media = FlowKt.asStateFlow(this._media);
        this.receiver = FlowKt.asStateFlow(this._receiver);
        this.lost = FlowKt.asStateFlow(this._lost);
    }

    public /* synthetic */ ChromecastClient(CoroutineScope coroutineScope, Function2 function2, long l, long l2, long l3, long l4, int n) {
        this(coroutineScope, null, 5000L, 15000L, 5000L, 15000L);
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

    /*
     * Unable to fully structure code
     */
    public final Object connect(String host, int port, Continuation<? super Unit> $completion) {
        if (!($completion instanceof connect.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.connect(null, 0, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = host;
                $continuation.I$0 = port;
                $continuation.label = 1;
                uCont$iv = (Continuation)$continuation;
                cancellable$iv = new CancellableContinuationImpl(IntrinsicsKt.intercepted((Continuation)uCont$iv), 1);
                cancellable$iv.initCancellability();
                continuation = (CancellableContinuation)cancellable$iv;
                var7_7 = this;
                connecting = BuildersKt.launch$default((CoroutineScope)var7_7.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, host, (int)var2_2, (CancellableContinuation<? super Unit>)continuation, null){
                    private int label;
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ String $host;
                    private /* synthetic */ int $port;
                    private /* synthetic */ CancellableContinuation<Unit> $continuation;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$host = var2_2;
                        this.$port = var3_3;
                        this.$continuation = $continuation;
                        super(2, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Object invokeSuspend(Object $result) {
                        Job deadline2;
                        block6: {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            ResultKt.throwOnFailure((Object)$result);
                            deadline2 = BuildersKt.launch$default((CoroutineScope)ChromecastClient.access$getScope$p(this.this$0), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ ChromecastClient this$0;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.this$0 = var1_1;
                                    super(2, (Continuation)var2_2);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            this.label = 1;
                                            if (DelayKt.delay((long)ChromecastClient.access$getTransportTimeoutMs$p(this.this$0), (Continuation)((Continuation)this)) == var2_2) {
                                                return var2_2;
                                            }
                                            ** GOTO lbl11
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                                            // 2 sources

                                            ChromecastClient.access$markLost(this.this$0);
                                            return Unit.INSTANCE;
                                        }
                                    }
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
                                Socket socket;
                                Object object = ChromecastClient.access$getOpenSocket$p(this.this$0);
                                if (object != null && (object = (Socket)object.invoke((Object)this.$host, (Object)Boxing.boxInt((int)this.$port))) != null) {
                                    Object object2 = object;
                                    ChromecastClient chromecastClient = this.this$0;
                                    Object p0 = object2;
                                    ChromecastClient.access$ownSocket(chromecastClient, (Socket)p0);
                                    socket = object2;
                                } else {
                                    socket = ChromecastClientKt.openTrustingTlsSocket(this.$host, this.$port, (int)ChromecastClient.access$getTransportTimeoutMs$p(this.this$0), (Function1<? super Socket, Unit>)((Function1)new Function1<Socket, Unit>(this.this$0){
                                        {
                                            super(1, (Object)var1_1, ChromecastClient.class, "ownSocket", "ownSocket(Ljava/net/Socket;)V", 0);
                                            void var1_1;
                                        }

                                        /*
                                         * WARNING - void declaration
                                         */
                                        private void invoke(Socket p0) {
                                            void var1_1;
                                            Intrinsics.checkNotNullParameter((Object)p0, (String)"p0");
                                            ChromecastClient.access$ownSocket((ChromecastClient)((CallableReference)this).receiver, (Socket)var1_1);
                                        }
                                    }));
                                }
                                Socket opened2 = socket;
                                Job.cancel$default((Job)deadline2, null, (int)1, null);
                                ChromecastClient.access$setLastPongMs$p(this.this$0, ChromecastClient.access$nowMs(this.this$0));
                                ChromecastClient.access$startWriter(this.this$0, opened2);
                                ChromecastClient.access$setReaderJob$p(this.this$0, BuildersKt.launch$default((CoroutineScope)ChromecastClient.access$getScope$p(this.this$0), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, opened2, null){
                                    private int label;
                                    private /* synthetic */ ChromecastClient this$0;
                                    private /* synthetic */ Socket $opened;
                                    {
                                        void var3_3;
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        this.$opened = var2_2;
                                        super(2, (Continuation)var3_3);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void var1_1;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        ChromecastClient.access$readLoop(this.this$0, this.$opened);
                                        return Unit.INSTANCE;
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
                                }), (int)2, null));
                                ChromecastClient.access$send(this.this$0, "sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.tp.connection", connect.2.connecting.2.INSTANCE);
                                ChromecastClient.access$setHeartbeatJob$p(this.this$0, BuildersKt.launch$default((CoroutineScope)ChromecastClient.access$getScope$p(this.this$0), (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ ChromecastClient this$0;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.this$0 = var1_1;
                                        super(2, (Continuation)var2_2);
                                    }

                                    /*
                                     * Unable to fully structure code
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        var2_3 = (CoroutineScope)this.L$0;
                                        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        switch (this.label) {
                                            case 0: {
                                                ResultKt.throwOnFailure((Object)$result);
lbl6:
                                                // 3 sources

                                                while (CoroutineScopeKt.isActive((CoroutineScope)$this$launch)) {
                                                    this.L$0 = $this$launch;
                                                    this.label = 1;
                                                    if (DelayKt.delay((long)ChromecastClient.access$getHeartbeatMs$p(this.this$0), (Continuation)((Continuation)this)) == var4_4) {
                                                        return var4_4;
                                                    }
                                                    ** GOTO lbl15
                                                }
                                                ** GOTO lbl31
                                            }
                                            case 1: {
                                                ResultKt.throwOnFailure((Object)var1_1);
lbl15:
                                                // 2 sources

                                                if (ChromecastClient.access$nowMs(this.this$0) - ChromecastClient.access$getLastPongMs$p(this.this$0) < ChromecastClient.access$getHeartbeatTimeoutMs$p(this.this$0) && (ChromecastClient.access$get_media$p(this.this$0).getValue() == null || ChromecastClient.access$nowMs(this.this$0) - ChromecastClient.access$getLastMediaStatusMs$p(this.this$0) < ChromecastClient.access$getHeartbeatTimeoutMs$p(this.this$0))) ** GOTO lbl18
                                                ChromecastClient.access$markLost(this.this$0);
                                                ** GOTO lbl31
lbl18:
                                                // 1 sources

                                                var3_5 = this.this$0;
                                                try {
                                                    ChromecastClient.access$send(var3_5, "sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.tp.heartbeat", connect.2.connecting.1.1.INSTANCE);
                                                    var1_1 = Result.constructor-impl((Object)Unit.INSTANCE);
                                                }
                                                catch (Throwable var1_2) {
                                                    var1_1 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var1_2));
                                                }
                                                var3_5 = this.this$0;
                                                if (Result.exceptionOrNull-impl((Object)var1_1) == null) ** GOTO lbl6
                                                ChromecastClient.access$markLost(var3_5);
                                                ** GOTO lbl6
lbl31:
                                                // 2 sources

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
                                        connect.2.connecting.3 var2_2;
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
                                }), (int)2, null));
                                ChromecastClient.access$send(this.this$0, "sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.receiver", (Function1)new Function1<JsonObjectBuilder, Unit>(this.this$0){
                                    private /* synthetic */ ChromecastClient this$0;
                                    {
                                        void var1_1;
                                        this.this$0 = var1_1;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private void invoke(JsonObjectBuilder $this$send) {
                                        void var1_1;
                                        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
                                        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"GET_STATUS");
                                        JsonElementBuildersKt.put((JsonObjectBuilder)var1_1, (String)"requestId", (Number)ChromecastClient.access$nextId(this.this$0));
                                    }
                                });
                                if (!this.$continuation.isActive()) break block6;
                                ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)Unit.INSTANCE));
                            }
                            catch (Exception error) {
                                block7: {
                                    try {
                                        void var2_3;
                                        ChromecastClient.access$markLost(this.this$0);
                                        if (!this.$continuation.isActive()) break block7;
                                        ((Continuation)this.$continuation).resumeWith(Result.constructor-impl((Object)ResultKt.createFailure((Throwable)((Throwable)var2_3))));
                                    }
                                    catch (Throwable throwable) {
                                        void var1_1;
                                        Job.cancel$default((Job)var1_1, null, (int)1, null);
                                        throw throwable;
                                    }
                                }
                                Job.cancel$default((Job)deadline2, null, (int)1, null);
                            }
                        }
                        Job.cancel$default((Job)deadline2, null, (int)1, null);
                        return Unit.INSTANCE;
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
                }), (int)2, null);
                continuation.invokeOnCancellation((Function1)new Function1<Throwable, Unit>(this, (Job)var1_1){
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ Job $connecting;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$connecting = var2_2;
                    }

                    private void invoke$786b7c60() {
                        this.this$0.close();
                        Job.cancel$default((Job)this.$connecting, null, (int)1, null);
                    }
                });
                v0 = var3_3.getResult();
                if (v0 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    DebugProbesKt.probeCoroutineSuspended((Continuation)((Continuation)$continuation));
                }
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl34
            }
            case 1: {
                $continuation.I$0;
                (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var3_3);
lbl34:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object connect$default$7ea803b8(ChromecastClient chromecastClient, String string2, int n, Continuation continuation, int n2) {
        if ((n2 & 2) != 0) {
            n = 8009;
        }
        return chromecastClient.connect(string2, n, (Continuation<? super Unit>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    private final void ownSocket(Socket opened2) {
        Object object = this.connectionLock;
        synchronized (object) {
            void var1_1;
            if (this.closed) {
                opened2.close();
                throw new ChromecastException("Conexi\u00f3n cancelada");
            }
            this.socket = var1_1;
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void startWriter(Socket opened2) {
        void var1_1;
        this.writerJob = BuildersKt.launch$default((CoroutineScope)this.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Socket)var1_1, null){
            private ChannelIterator L$0$5f790d9c;
            private int label;
            private /* synthetic */ ChromecastClient this$0;
            private /* synthetic */ Socket $opened;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.this$0 = var1_1;
                this.$opened = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var4_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        var2_4 = ChromecastClient.access$getOutgoing$p(this.this$0).iterator();
lbl6:
                        // 2 sources

                        while (true) {
                            this.L$0$5f790d9c = var2_4;
                            this.label = 1;
                            v0 = var2_4.hasNext((Continuation)this);
                            if (v0 == var4_3) {
                                return var4_3;
                            }
                            ** GOTO lbl17
                            break;
                        }
                    }
                    case 1: {
                        var2_4 = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl17:
                        // 2 sources

                        if (((Boolean)v0).booleanValue()) {
                            message = (CastV2Message)var2_4.next();
                            deadline = BuildersKt.launch$default((CoroutineScope)ChromecastClient.access$getScope$p(this.this$0), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, null){
                                private int label;
                                private /* synthetic */ ChromecastClient this$0;
                                {
                                    void var2_2;
                                    void var1_1;
                                    this.this$0 = var1_1;
                                    super(2, (Continuation)var2_2);
                                }

                                /*
                                 * Unable to fully structure code
                                 */
                                public final Object invokeSuspend(Object $result) {
                                    var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                    switch (this.label) {
                                        case 0: {
                                            ResultKt.throwOnFailure((Object)$result);
                                            this.label = 1;
                                            if (DelayKt.delay((long)ChromecastClient.access$getTransportTimeoutMs$p(this.this$0), (Continuation)((Continuation)this)) == var2_2) {
                                                return var2_2;
                                            }
                                            ** GOTO lbl11
                                        }
                                        case 1: {
                                            ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                                            // 2 sources

                                            ChromecastClient.access$markLost(this.this$0);
                                            return Unit.INSTANCE;
                                        }
                                    }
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
                                v1 = this.$opened.getOutputStream();
                                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getOutputStream(...)");
                                CastV2Message.Companion.write(v1, (CastV2Message)var1_1);
                            }
                            catch (Exception v2) {
                                try {
                                    ChromecastClient.access$markLost(this.this$0);
                                }
                                catch (Throwable var1_2) {
                                    Job.cancel$default((Job)var3_5, null, (int)1, null);
                                    throw var1_2;
                                }
                                Job.cancel$default((Job)deadline, null, (int)1, null);
                            }
                            Job.cancel$default((Job)deadline, null, (int)1, null);
                            ** continue;
                        }
                        return Unit.INSTANCE;
                    }
                }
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
        }), (int)2, null);
    }

    /*
     * Unable to fully structure code
     */
    public final Object launch(String appId, Continuation<? super Unit> $completion) {
        if (!($completion instanceof launch.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.launch(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                current = (Receiver)this._receiver.getValue();
                if (!Intrinsics.areEqual((Object)(current != null ? current.getAppId() : null), (Object)appId) || current.getTransportId() == null) {
                    this.send("sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.receiver", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, launch$lambda$0(java.lang.String com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)((String)appId, (ChromecastClient)this));
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)appId);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.label = 1;
                v0 = this.awaitOrLost((Function1<? super Continuation<? super T>, ? extends Object>)((Function1)new Function1<Continuation<? super Receiver>, Object>(this, (String)appId, null){
                    private int label;
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ String $appId;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$appId = var2_2;
                        super(1, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                Object object2 = FlowKt.first((Flow)((Flow)ChromecastClient.access$get_receiver$p(this.this$0)), (Function2)((Function2)new Function2<Receiver, Continuation<? super Boolean>, Object>(this.$appId, null){
                                    private int label;
                                    private /* synthetic */ Object L$0;
                                    private /* synthetic */ String $appId;
                                    {
                                        void var2_2;
                                        void var1_1;
                                        this.$appId = var1_1;
                                        super(2, (Continuation)var2_2);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void it;
                                        void var1_1;
                                        Receiver receiver = (Receiver)this.L$0;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        void v0 = it;
                                        return Boxing.boxBoolean((Intrinsics.areEqual((Object)(v0 != null ? v0.getAppId() : null), (Object)this.$appId) && receiver.getTransportId() != null ? 1 : 0) != 0);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var1_1;
                                        launch.running.1 var2_2;
                                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                                        v0.L$0 = var1_1;
                                        return (Continuation)var2_2;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(Receiver p1, Continuation<? super Boolean> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this));
                                if (object2 != object) return object2;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = var1_1;
                                return object2;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    /*
                     * WARNING - void declaration
                     */
                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        void var1_1;
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    /*
                     * WARNING - void declaration
                     */
                    private Object invoke(Continuation<? super Receiver> p1) {
                        void var1_1;
                        return (this.create((Continuation)var1_1)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation<? super T>)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl29
            }
            case 1: {
                (Receiver)$continuation.L$1;
                (String)var3_3.L$0;
                ResultKt.throwOnFailure((Object)var2_2);
                v0 = var2_2;
lbl29:
                // 2 sources

                v1 = (Receiver)v0;
                if (v1 == null) {
                    throw new ChromecastException("El dispositivo no inici\u00f3 la aplicaci\u00f3n de reproducci\u00f3n.");
                }
                appId = v1;
                v2 = v1.getTransportId();
                Intrinsics.checkNotNull((Object)v2);
                destination = v2;
                if (!Intrinsics.areEqual((Object)this.transportId, (Object)destination)) {
                    this.transportId = destination;
                    this.send("sender-kawaii", (String)var1_1, "urn:x-cast:com.google.cast.tp.connection", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, launch$lambda$1(kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)());
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    public final Object load(String url, String title, String contentType, long startMs, long durationMs, Continuation<? super Unit> $completion) {
        if (!($completion instanceof load.1)) ** GOTO lbl-1000
        var11_9 = $completion;
        if ((var11_9.label & -2147483648) != 0) {
            var11_9.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                long J$0;
                long J$1;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.load(null, null, null, 0L, 0L, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.transportId;
                if (v0 == null) {
                    var10_11 = "La aplicaci\u00f3n de reproducci\u00f3n no est\u00e1 lista";
                    throw new IllegalStateException(var10_11.toString());
                }
                destination = v0;
                var9_13 = this;
                requestId = var9_13.requestIds.getAndIncrement();
                result = CompletableDeferredKt.CompletableDeferred$default(null, (int)1, null);
                v1 = this.pendingLoad;
                if (v1 != null && (v1 = v1.getResult()) != null) {
                    Job.cancel$default((Job)((Job)v1), null, (int)1, null);
                }
                this.pendingLoad = new Load(requestId, url, (CompletableDeferred<String>)result);
                this._media.setValue(null);
                this.send("sender-kawaii", destination, "urn:x-cast:com.google.cast.media", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, load$lambda$1(int com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient long java.lang.String java.lang.String long java.lang.String kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)((int)requestId, (ChromecastClient)this, (long)startMs, (String)url, (String)contentType, (long)durationMs, (String)title));
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)url);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_4);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_5);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)destination);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)result);
                $continuation.J$0 = startMs;
                $continuation.J$1 = durationMs;
                $continuation.I$0 = requestId;
                $continuation.label = 1;
                v2 = TimeoutKt.withTimeout((long)this.requestTimeoutMs, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super String>, Object>(this, (CompletableDeferred<String>)result, null){
                    private int label;
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ CompletableDeferred<String> $result;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$result = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                Object object2 = ChromecastClient.access$awaitLoad(this.this$0, this.$result, (Continuation)this);
                                if (object2 != object) return object2;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = var1_1;
                                return object2;
                            }
                        }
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
                    private Object invoke(CoroutineScope p1, Continuation<? super String> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
                ** if (v2 != var12_10) goto lbl39
lbl38:
                // 1 sources

                return var12_10;
lbl39:
                // 1 sources

                ** GOTO lbl59
            }
            case 1: {
                requestId = $continuation.I$0;
                $continuation.J$1;
                $continuation.J$0;
                (CompletableDeferred)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)var8_8);
                    v2 = var8_8;
lbl59:
                    // 2 sources

                    if ((failure = (String)v2) != null) {
                        throw new ChromecastException(failure);
                    }
                    v3 = this.pendingLoad;
                }
                catch (CancellationException cancelled) {
                    try {
                        this.close();
                        throw var1_2;
                    }
                    catch (Throwable var1_3) {
                        v5 = this.pendingLoad;
                        v6 = v5 != null ? v5.getId() == requestId : false;
                        if (v6) {
                            this.pendingLoad = null;
                        }
                        throw var1_3;
                    }
                }
                v4 = v3 != null ? v3.getId() == requestId : false;
                if (v4) {
                    this.pendingLoad = null;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object awaitLoad(CompletableDeferred<String> result, Continuation<? super String> $completion) {
        if (!($completion instanceof awaitLoad.1)) ** GOTO lbl-1000
        var4_5 = $completion;
        if ((var4_5.label & -2147483648) != 0) {
            var4_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Job L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return ChromecastClient.access$awaitLoad(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                lostWatcher = BuildersKt.launch$default((CoroutineScope)this.scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, result, null){
                    private int label;
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ CompletableDeferred<String> $result;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$result = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object $result) {
                        var2_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                if (FlowKt.first((Flow)((Flow)ChromecastClient.access$get_lost$p(this.this$0)), (Function2)((Function2)new Function2<Boolean, Continuation<? super Boolean>, Object>(null){
                                    private int label;
                                    private /* synthetic */ boolean Z$0;
                                    {
                                        super(2, (Continuation)var1_1);
                                        void var1_1;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Object invokeSuspend(Object $result) {
                                        void var1_1;
                                        boolean bl = this.Z$0;
                                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        return Boxing.boxBoolean((boolean)bl);
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                        void var1_1;
                                        awaitLoad.lostWatcher.1 var2_2;
                                        var2_2 = new /* invalid duplicate definition of identical inner class */;
                                        v0.Z$0 = (Boolean)var1_1;
                                        return (Continuation)var2_2;
                                    }

                                    /*
                                     * WARNING - void declaration
                                     */
                                    private Object invoke(boolean p1, Continuation<? super Boolean> p2) {
                                        void var2_2;
                                        void var1_1;
                                        return (this.create((boolean)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                                    }
                                }), (Continuation)((Continuation)this)) == var2_2) {
                                    return var2_2;
                                }
                                ** GOTO lbl11
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)var1_1);
lbl11:
                                // 2 sources

                                Job.cancel$default((Job)((Job)this.$result), null, (int)1, null);
                                return Unit.INSTANCE;
                            }
                        }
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
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(result);
                $continuation.L$1$5f790d9c = lostWatcher;
                $continuation.label = 1;
                v0 = result.await((Continuation)$continuation);
                ** if (v0 != var5_7) goto lbl20
lbl19:
                // 1 sources

                return var5_7;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                lostWatcher = $continuation.L$1$5f790d9c;
                (CompletableDeferred)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = var3_6;
lbl28:
                    // 2 sources

                    result = v0;
                }
                catch (CancellationException cancelled) {
                    try {
                        if (((Boolean)this._lost.getValue()).booleanValue()) {
                            throw new ChromecastException("Se perdi\u00f3 la conexi\u00f3n con el dispositivo.");
                        }
                        throw var1_2;
                    }
                    catch (Throwable var1_3) {
                        Job.cancel$default((Job)var2_4, null, (int)1, null);
                        throw var1_3;
                    }
                }
                Job.cancel$default((Job)lostWatcher, null, (int)1, null);
                return result;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public final void requestStatus() {
        ChromecastClient $this$requestStatus_u24lambda_u240;
        String string2 = this.transportId;
        if (string2 == null) {
            return;
        }
        String destination = string2;
        ChromecastClient chromecastClient = this;
        try {
            void var1_1;
            $this$requestStatus_u24lambda_u240 = chromecastClient;
            $this$requestStatus_u24lambda_u240.send(SENDER, (String)var1_1, NS_MEDIA, (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.requestStatus$lambda$0$0($this$requestStatus_u24lambda_u240, arg_0)));
            Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        $this$requestStatus_u24lambda_u240 = this;
        try {
            ChromecastClient $this$requestStatus_u24lambda_u241 = $this$requestStatus_u24lambda_u240;
            $this$requestStatus_u24lambda_u241.send(SENDER, RECEIVER, NS_RECEIVER, (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.requestStatus$lambda$1$0(chromecastClient, arg_0)));
            Result.constructor-impl((Object)Unit.INSTANCE);
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    public final boolean play() {
        return ChromecastClient.mediaCommand$default$55e6b9e3(this, "PLAY", null, 2);
    }

    public final boolean pause() {
        return ChromecastClient.mediaCommand$default$55e6b9e3(this, "PAUSE", null, 2);
    }

    public final boolean stopMedia() {
        return ChromecastClient.mediaCommand$default$55e6b9e3(this, "STOP", null, 2);
    }

    /*
     * WARNING - void declaration
     */
    public final boolean seek(long positionMs) {
        void var1_1;
        return this.mediaCommand("SEEK", (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.seek$lambda$0((long)var1_1, arg_0)));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean setVolume(float level) {
        void var1_1;
        return this.receiverCommand((Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.setVolume$lambda$0((float)var1_1, arg_0)));
    }

    /*
     * WARNING - void declaration
     */
    public final boolean setMuted(boolean muted) {
        void var1_1;
        return this.receiverCommand((Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.setMuted$lambda$0((boolean)var1_1, arg_0)));
    }

    /*
     * WARNING - void declaration
     */
    private void stopApplication() {
        Object object = (Receiver)this._receiver.getValue();
        if (object == null || (object = ((Receiver)object).getSessionId()) == null) {
            return;
        }
        Object sessionId = object;
        ChromecastClient chromecastClient = this;
        try {
            void var1_1;
            ChromecastClient $this$stopApplication_u24lambda_u240 = chromecastClient;
            $this$stopApplication_u24lambda_u240.send(SENDER, RECEIVER, NS_RECEIVER, (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.stopApplication$lambda$0$0((String)var1_1, chromecastClient, arg_0)));
            Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        this.transportId = null;
        this._media.setValue(null);
    }

    /*
     * WARNING - void declaration
     */
    private final boolean mediaCommand(String type, Function1<? super JsonObjectBuilder, Unit> extra) {
        String string2 = this.transportId;
        if (string2 == null) {
            return false;
        }
        String destination = string2;
        Media media = (Media)this._media.getValue();
        if (media == null) {
            return false;
        }
        int mediaSessionId = media.getMediaSessionId();
        Object object = this;
        try {
            void var2_3;
            void var1_1;
            void var3_4;
            ChromecastClient $this$mediaCommand_u24lambda_u241 = object;
            $this$mediaCommand_u24lambda_u241.send(SENDER, (String)var3_4, NS_MEDIA, (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.mediaCommand$lambda$1$0((String)var1_1, mediaSessionId, $this$mediaCommand_u24lambda_u241, (Function1)var2_3, arg_0)));
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return Result.isSuccess-impl((Object)object);
    }

    private static /* synthetic */ boolean mediaCommand$default$55e6b9e3(ChromecastClient chromecastClient, String string2, Function1 function1, int n) {
        function1 = ChromecastClient::mediaCommand$lambda$0;
        return chromecastClient.mediaCommand(string2, (Function1<? super JsonObjectBuilder, Unit>)function1);
    }

    /*
     * Unable to fully structure code
     */
    public final Object stopAndClose(Continuation<? super Unit> $completion) {
        if (!($completion instanceof stopAndClose.1)) ** GOTO lbl-1000
        var2_3 = $completion;
        if ((var2_3.label & -2147483648) != 0) {
            var2_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.stopAndClose((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = (Receiver)this._receiver.getValue();
                previousSession = v0 != null ? v0.getSessionId() : null;
                v1 = this.heartbeatJob;
                if (v1 != null) {
                    Job.cancel$default((Job)v1, null, (int)1, null);
                }
                var4_5 = this;
                v2 = (Receiver)var4_5._receiver.getValue();
                if (v2 != null && (v2 = v2.getSessionId()) != null) {
                    var5_6 = v2;
                    var6_8 = var4_5;
                    try {
                        var6_8.send("sender-kawaii", "receiver-0", "urn:x-cast:com.google.cast.receiver", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, stopApplication$lambda$0$0(java.lang.String com.darkdeveloper.kawaiianimes.data.cast.ChromecastClient kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)((String)var5_6, (ChromecastClient)var6_8));
                        Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable var5_7) {
                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_7));
                    }
                    var4_5.transportId = null;
                    var4_5._media.setValue(null);
                }
                SendChannel.close$default((SendChannel)((SendChannel)this.outgoing), null, (int)1, null);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                $continuation.label = 1;
                if (TimeoutKt.withTimeout((long)this.transportTimeoutMs, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, previousSession, null){
                    private int label;
                    private /* synthetic */ ChromecastClient this$0;
                    private /* synthetic */ String $previousSession;
                    {
                        void var3_3;
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        this.$previousSession = var2_2;
                        super(2, (Continuation)var3_3);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                Job job2 = ChromecastClient.access$getWriterJob$p(this.this$0);
                                if (job2 == null) break;
                                this.label = 1;
                                if (job2.join((Continuation)this) != object) break;
                                return object;
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                break;
                            }
                        }
                        if (this.$previousSession == null) return Unit.INSTANCE;
                        this.label = 2;
                        if (FlowKt.first((Flow)FlowKt.combine((Flow)((Flow)ChromecastClient.access$get_receiver$p(this.this$0)), (Flow)((Flow)ChromecastClient.access$get_lost$p(this.this$0)), (Function3)((Function3)new Function3<Receiver, Boolean, Continuation<? super Boolean>, Object>(this.$previousSession, null){
                            private int label;
                            private /* synthetic */ Receiver L$0$5f790d9c;
                            private /* synthetic */ boolean Z$0;
                            private /* synthetic */ String $previousSession;
                            {
                                void var2_2;
                                void var1_1;
                                this.$previousSession = var1_1;
                                super(3, (Continuation)var2_2);
                            }

                            /*
                             * WARNING - void declaration
                             * Enabled aggressive block sorting
                             */
                            public final Object invokeSuspend(Object $result) {
                                boolean bl;
                                void var1_1;
                                Receiver receiver = this.L$0$5f790d9c;
                                boolean bl2 = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                if (!bl2) {
                                    Receiver receiver2 = receiver;
                                    if (Intrinsics.areEqual((Object)(receiver2 != null ? receiver2.getSessionId() : null), (Object)this.$previousSession)) {
                                        bl = false;
                                        return Boxing.boxBoolean((boolean)bl);
                                    }
                                }
                                bl = true;
                                return Boxing.boxBoolean((boolean)bl);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(Receiver p1, boolean p2, Continuation<? super Boolean> p3) {
                                void var2_2;
                                void var1_1;
                                var var3_3;
                                var3_3 = new /* invalid duplicate definition of identical inner class */;
                                v0.L$0$5f790d9c = var1_1;
                                var3_3.Z$0 = var2_2;
                                return var3_3.invokeSuspend(Unit.INSTANCE);
                            }
                        })), (Function2)((Function2)new Function2<Boolean, Continuation<? super Boolean>, Object>(null){
                            private int label;
                            private /* synthetic */ boolean Z$0;
                            {
                                super(2, (Continuation)var1_1);
                                void var1_1;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Object invokeSuspend(Object $result) {
                                void var1_1;
                                boolean bl = this.Z$0;
                                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                ResultKt.throwOnFailure((Object)var1_1);
                                return Boxing.boxBoolean((boolean)bl);
                            }

                            /*
                             * WARNING - void declaration
                             */
                            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                                void var1_1;
                                stopAndClose.2 var2_2;
                                var2_2 = new /* invalid duplicate definition of identical inner class */;
                                v0.Z$0 = (Boolean)var1_1;
                                return (Continuation)var2_2;
                            }

                            /*
                             * WARNING - void declaration
                             */
                            private Object invoke(boolean p1, Continuation<? super Boolean> p2) {
                                void var2_2;
                                void var1_1;
                                return (this.create((boolean)var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                            }
                        }), (Continuation)((Continuation)this)) != object) return Unit.INSTANCE;
                        return object;
                        {
                            case 2: {
                                void var1_1;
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
                }), (Continuation)$continuation) == var3_4) {
                    return var3_4;
                }
                ** GOTO lbl53
            }
            case 1: {
                (String)var2_3.L$0;
                ResultKt.throwOnFailure((Object)var1_1);
            }
            {
                finally {
                    this.close();
                }
            }
lbl53:
            // 2 sources

            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final boolean receiverCommand(Function1<? super JsonObjectBuilder, Unit> build2) {
        Object object = this;
        try {
            void var1_1;
            ChromecastClient $this$receiverCommand_u24lambda_u240 = object;
            $this$receiverCommand_u24lambda_u240.send(SENDER, RECEIVER, NS_RECEIVER, (Function1<? super JsonObjectBuilder, Unit>)((Function1)arg_0 -> ChromecastClient.receiverCommand$lambda$0$0((ChromecastClient)object, (Function1)var1_1, arg_0)));
            object = Result.constructor-impl((Object)Unit.INSTANCE);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return Result.isSuccess-impl((Object)object);
    }

    /*
     * Unable to fully structure code
     */
    private final <T> Object awaitOrLost(Function1<? super Continuation<? super T>, ? extends Object> block, Continuation<? super T> $completion) {
        if (!($completion instanceof awaitOrLost.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ ChromecastClient this$0;
                int label;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super((Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    this.result = var1_1;
                    this.label |= Integer.MIN_VALUE;
                    return ChromecastClient.access$awaitOrLost(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable(var1_1);
                $continuation.label = 1;
                v0 = TimeoutKt.withTimeout((long)this.requestTimeoutMs, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super T>, Object>(block, null){
                    private int label;
                    private /* synthetic */ Function1<Continuation<? super T>, Object> $block;
                    {
                        void var2_2;
                        void var1_1;
                        this.$block = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object $result) {
                        Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)$result);
                                this.label = 1;
                                Object object2 = this.$block.invoke((Object)((Object)this));
                                if (object2 != object) return object2;
                                return object;
                            }
                            case 1: {
                                void var1_1;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object2 = var1_1;
                                return object2;
                            }
                        }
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
                    private Object invoke(CoroutineScope p1, Continuation<? super T> p2) {
                        void var2_2;
                        void var1_1;
                        return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), $continuation);
                ** if (v0 != var4_4) goto lbl18
lbl17:
                // 1 sources

                return var4_4;
lbl18:
                // 1 sources

                ** GOTO lbl25
            }
            case 1: {
                (Function1)var3_3.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = var2_2;
lbl25:
                    // 2 sources

                    var1_1 = v0;
                }
                catch (TimeoutCancellationException v1) {
                    var1_1 = null;
                }
                return var1_1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final int nextId() {
        return this.requestIds.getAndIncrement();
    }

    /*
     * WARNING - void declaration
     */
    private final void send(String source, String destination, String namespace, Function1<? super JsonObjectBuilder, Unit> build2) {
        void var3_3;
        void var2_2;
        void var1_1;
        JsonObjectBuilder builder$iv = new JsonObjectBuilder();
        build2.invoke((Object)builder$iv);
        String payload = builder$iv.build().toString();
        if (!(!this.closed && this.socket != null && ChannelResult.isSuccess-impl((Object)this.outgoing.trySend-JP2dKIU((Object)new CastV2Message((String)var1_1, (String)var2_2, (String)var3_3, payload))))) {
            String string2 = "Sin conexi\u00f3n con el dispositivo";
            throw new IllegalStateException(string2.toString());
        }
    }

    /*
     * Unable to fully structure code
     */
    private final void readLoop(Socket opened) {
        try {
            v0 = opened.getInputStream();
            Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getInputStream(...)");
            var3_2 = v0;
            v1 = input = v0 instanceof BufferedInputStream != false ? (BufferedInputStream)var3_2 : new BufferedInputStream((InputStream)var3_2, 8192);
            block26: while (CoroutineScopeKt.isActive((CoroutineScope)this.scope) && !opened.isClosed()) {
                block53: {
                    block52: {
                        block51: {
                            var4_10 = CastV2Message.Companion.read(input);
                            var3_2 = this;
                            var5_12 = var3_2;
                            try {
                                var5_12 = Result.constructor-impl((Object)JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(var4_10.getPayload())));
                            }
                            catch (Throwable var5_13) {
                                var5_12 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_13));
                            }
                            v2 = (JsonObject)(Result.isFailure-impl((Object)var5_12) != false ? null : var5_12);
                            if (v2 == null) continue;
                            var5_12 = v2;
                            var6_14 = var4_10.getNamespace();
                            switch (var6_14.hashCode()) {
                                case 1869065811: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.receiver")) {
                                        ** break;
                                    }
                                    break block51;
                                }
                                case 230114220: {
                                    if (var6_14.equals("urn:x-cast:com.google.cast.tp.connection")) break;
                                    ** break;
                                }
                                case -1777555968: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.media")) {
                                        ** break;
                                    }
                                    break block52;
                                }
                                case -1152132498: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.tp.heartbeat")) ** break;
                                    if (Intrinsics.areEqual((Object)(var5_12 = ChromecastClient.string((JsonObject)var5_12, "type")), (Object)"PONG")) {
                                        var3_2.lastPongMs = System.nanoTime() / 1000000L;
                                        ** break;
                                    }
                                    if (!Intrinsics.areEqual((Object)var5_12, (Object)"PING")) ** break;
                                    var3_2.lastPongMs = System.nanoTime() / 1000000L;
                                    var5_12 = var3_2;
                                    try {
                                        var5_12 = (ChromecastClient)var5_12;
                                        var5_12.send("sender-kawaii", var4_10.getSource(), "urn:x-cast:com.google.cast.tp.heartbeat", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, handle$lambda$1$0(kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)());
                                        Result.constructor-impl((Object)Unit.INSTANCE);
                                    }
                                    catch (Throwable var3_3) {
                                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var3_3));
                                    }
                                    ** break;
                                }
                            }
                            if (!Intrinsics.areEqual((Object)ChromecastClient.string((JsonObject)var5_12, "type"), (Object)"CLOSE")) ** break;
                            v3 = var4_10.getSource();
                            v4 = var3_2.transportId;
                            if (v4 == null) {
                                v4 = "receiver-0";
                            }
                            if (!Intrinsics.areEqual((Object)v3, (Object)v4)) ** break;
                            super.markLost();
                            continue;
                        }
                        if (Intrinsics.areEqual((Object)ChromecastClient.string((JsonObject)var5_12, "type"), (Object)"RECEIVER_STATUS") && (v5 = (JsonElement)(var4_10 = var5_12).get((Object)"status")) != null && (v5 = JsonElementKt.getJsonObject((JsonElement)v5)) != null) {
                            var5_12 = v5;
                            var6_14 = v5.get((Object)"applications");
                            v6 = var6_14 instanceof JsonArray != false ? (JsonArray)var6_14 : null;
                            var6_14 = v6 != null && (v6 = (JsonElement)CollectionsKt.firstOrNull((List)((List)v6))) != null ? JsonElementKt.getJsonObject((JsonElement)v6) : null;
                            v7 = (JsonElement)var5_12.get((Object)"volume");
                            var4_10 = v7 != null ? JsonElementKt.getJsonObject((JsonElement)v7) : null;
                            v8 = var6_14;
                            v9 = var6_14;
                            v10 = var6_14;
                            var3_2._receiver.setValue((Object)new Receiver(v8 != null ? ChromecastClient.string((JsonObject)v8, "appId") : null, v9 != null ? ChromecastClient.string((JsonObject)v9, "sessionId") : null, v10 != null ? ChromecastClient.string((JsonObject)v10, "transportId") : null, (v11 = var4_10) != null && (v11 = (JsonElement)v11.get((Object)"level")) != null && (v11 = JsonElementKt.getJsonPrimitive((JsonElement)v11)) != null && (v11 = JsonElementKt.getDoubleOrNull((JsonPrimitive)v11)) != null ? Float.valueOf((float)v11.doubleValue()) : null, (v12 = var4_10) != null && (v12 = (JsonElement)v12.get((Object)"muted")) != null && (v12 = JsonElementKt.getJsonPrimitive((JsonElement)v12)) != null && (v12 = JsonElementKt.getContentOrNull((JsonPrimitive)v12)) != null ? StringsKt.toBooleanStrictOrNull((String)v12) : null));
                            if (var6_14 != null) continue;
                            var3_2.transportId = null;
                            continue;
                        }
                        break block53;
                    }
                    var4_10 = var5_12;
                    v13 = (JsonElement)var4_10.get((Object)"requestId");
                    var5_12 = v13 != null && (v13 = JsonElementKt.getJsonPrimitive((JsonElement)v13)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v13) : null;
                    var6_14 = ChromecastClient.string((JsonObject)var4_10, "type");
                    if (var6_14 == null) ** break;
                    tmp = -1;
                    switch (var6_14.hashCode()) {
                        case 431600379: {
                            if (var6_14.equals("INVALID_PLAYER_STATE")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -1125000185: {
                            if (var6_14.equals("INVALID_REQUEST")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 823510221: {
                            if (var6_14.equals("MEDIA_STATUS")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case -1830647528: {
                            if (var6_14.equals("LOAD_CANCELLED")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -262628938: {
                            if (var6_14.equals("LOAD_FAILED")) {
                                tmp = 1;
                            }
                            break;
                        }
                    }
                    switch (tmp) {
                        case 2: {
                            var7_17 = var4_10.get((Object)"status");
                            v14 = var7_17 instanceof JsonArray != false ? (JsonArray)var7_17 : null;
                            if ((v14 != null && (v14 = (JsonElement)CollectionsKt.firstOrNull((List)((List)v14))) != null ? JsonElementKt.getJsonObject((JsonElement)v14) : (var4_10 = null)) == null) break;
                            var6_14 = (Media)var3_2._media.getValue();
                            v15 = (JsonElement)var4_10.get((Object)"media");
                            var7_17 = v15 != null && (v15 = JsonElementKt.getJsonObject((JsonElement)v15)) != null ? ChromecastClient.string((JsonObject)v15, "contentId") : null;
                            var8_20 = var3_2.pendingLoad;
                            if (var8_20 == null || var7_17 != null && !Intrinsics.areEqual((Object)var7_17, (Object)var8_20.getUrl())) ** GOTO lbl-1000
                            v16 = var5_12;
                            var10_22 = var8_20.getId();
                            if (v16 != null && v16.intValue() == var10_22 || (var5_12 == null || var5_12.intValue() == 0) && Intrinsics.areEqual((Object)var7_17, (Object)var8_20.getUrl())) {
                                v17 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v17 = var9_21 = false;
                            }
                            if (var8_20 == null || var9_21) {
                                v18 = (JsonElement)var4_10.get((Object)"mediaSessionId");
                                v19 = v18 != null && (v18 = JsonElementKt.getJsonPrimitive((JsonElement)v18)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v18) : (var10_23 = null);
                                if (var8_20 == null) {
                                    if (var7_17 != null && var3_2.loadedUrl != null && !Intrinsics.areEqual((Object)var7_17, (Object)var3_2.loadedUrl)) continue block26;
                                    if (var6_14 != null && var10_23 != null) {
                                        var7_18 = var6_14.getMediaSessionId();
                                        if (var10_23.intValue() != var7_18) continue block26;
                                    }
                                }
                                if (ChromecastClient.string((JsonObject)var4_10, "playerState") == null) continue block26;
                                v20 = (JsonElement)var4_10.get((Object)"media");
                                var10_23 = v20 != null && (v20 = JsonElementKt.getJsonObject((JsonElement)v20)) != null && (v20 = (JsonElement)v20.get((Object)"duration")) != null && (v20 = JsonElementKt.getJsonPrimitive((JsonElement)v20)) != null ? JsonElementKt.getDoubleOrNull((JsonPrimitive)v20) : null;
                                v21 = var7_19;
                                v22 = (JsonElement)var4_10.get((Object)"currentTime");
                                v23 = (long)((v22 != null && (v22 = JsonElementKt.getJsonPrimitive((JsonElement)v22)) != null && (v22 = JsonElementKt.getDoubleOrNull((JsonPrimitive)v22)) != null ? v22.doubleValue() : 0.0) * 1000.0);
                                v24 = var10_23;
                                if (v24 != null) {
                                    var27_24 = ((Number)v24).doubleValue();
                                    var30_25 = v23;
                                    var10_23 = v21;
                                    var32_9 = (long)(var27_24 * 1000.0);
                                    v21 = var10_23;
                                    v23 = var30_25;
                                    v25 = var32_9;
                                } else {
                                    v26 = var6_14;
                                    v25 = v26 != null ? v26.getDurationMs() : 0L;
                                }
                                if ((v27 = (JsonElement)var4_10.get((Object)"mediaSessionId")) != null && (v27 = JsonElementKt.getJsonPrimitive((JsonElement)v27)) != null && (v27 = JsonElementKt.getIntOrNull((JsonPrimitive)v27)) != null) {
                                    v28 = v27.intValue();
                                } else {
                                    v29 = var6_14;
                                    v28 = v29 != null ? v29.getMediaSessionId() : 0;
                                }
                                var4_10 = ChromecastClient.string((JsonObject)var4_10, "idleReason");
                                var6_15 = v28;
                                var36_11 = v25;
                                var38_16 = v23;
                                var10_23 = v21;
                                var4_10 = new Media((String)var10_23, var38_16, var36_11, var6_15, (String)var4_10);
                                var3_2._media.setValue(var4_10);
                                var3_2.lastMediaStatusMs = System.nanoTime() / 1000000L;
                                if (var9_21) {
                                    v30 = var8_20;
                                    v31 = var3_2.loadedUrl = v30 != null ? v30.getUrl() : null;
                                }
                                if (Intrinsics.areEqual((Object)var7_19, (Object)"IDLE") && Intrinsics.areEqual((Object)var4_10.getIdleReason(), (Object)"ERROR")) {
                                    super.settleLoad((Integer)var5_12, "El dispositivo no pudo reproducir el v\u00eddeo.", var9_21);
                                    continue block26;
                                }
                                if (!Intrinsics.areEqual((Object)var7_19, (Object)"IDLE")) {
                                    super.settleLoad((Integer)var5_12, null, var9_21);
                                    continue block26;
                                }
                            }
                            break;
                        }
                        case 1: {
                            v32 = var5_12;
                            var3_4 = 4;
                            var3_4 = 0;
                            var5_12 = "El dispositivo rechaz\u00f3 el v\u00eddeo (" + ChromecastClient.string((JsonObject)var4_10, "type") + ").";
                            var4_10 = v32;
                            super.settleLoad((Integer)var4_10, (String)var5_12, false);
                        }
                    }
                }
            }
            return;
        }
        catch (Exception error) {
            if (!opened.isClosed()) {
                $this$iv = this.log;
                $this$iv.getTag();
                opened = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                    "Conexi\u00f3n Cast cerrada: " + var2_7.getMessage();
                }
            }
            return;
        }
        finally {
            this.markLost();
        }
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final void handle(CastV2Message message2) {
        JsonObject jsonObject;
        block16: {
            block15: {
                void var1_1;
                void var2_7;
                ChromecastClient chromecastClient = this;
                try {
                    Object object = Result.constructor-impl((Object)JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(message2.getPayload())));
                }
                catch (Throwable throwable) {
                    Object object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                }
                void var2_8 = var2_7;
                JsonObject jsonObject2 = (JsonObject)(Result.isFailure-impl((Object)var2_8) ? null : var2_8);
                if (jsonObject2 == null) {
                    return;
                }
                jsonObject = jsonObject2;
                String string2 = message2.getNamespace();
                switch (string2.hashCode()) {
                    case 1869065811: {
                        if (!string2.equals(NS_RECEIVER)) {
                            return;
                        }
                        break block15;
                    }
                    case 230114220: {
                        if (string2.equals(NS_CONNECTION)) break;
                        return;
                    }
                    case -1777555968: {
                        if (!string2.equals(NS_MEDIA)) {
                            return;
                        }
                        break block16;
                    }
                    case -1152132498: {
                        if (!string2.equals(NS_HEARTBEAT)) return;
                        String string3 = ChromecastClient.string(jsonObject, "type");
                        if (Intrinsics.areEqual((Object)string3, (Object)"PONG")) {
                            this.lastPongMs = System.nanoTime() / 1000000L;
                            return;
                        }
                        if (!Intrinsics.areEqual((Object)string3, (Object)"PING")) return;
                        this.lastPongMs = System.nanoTime() / 1000000L;
                        ChromecastClient chromecastClient2 = this;
                        try {
                            ChromecastClient chromecastClient3 = chromecastClient2;
                            chromecastClient3.send(SENDER, message2.getSource(), NS_HEARTBEAT, (Function1<? super JsonObjectBuilder, Unit>)((Function1)ChromecastClient::handle$lambda$1$0));
                            Result.constructor-impl((Object)Unit.INSTANCE);
                            return;
                        }
                        catch (Throwable message2) {
                            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)message2));
                            return;
                        }
                    }
                }
                if (!Intrinsics.areEqual((Object)ChromecastClient.string(jsonObject, "type"), (Object)"CLOSE")) return;
                String string4 = var1_1.getSource();
                String string5 = this.transportId;
                if (string5 == null) {
                    string5 = RECEIVER;
                }
                if (!Intrinsics.areEqual((Object)string4, (Object)string5)) return;
                this.markLost();
                return;
            }
            if (!Intrinsics.areEqual((Object)ChromecastClient.string(jsonObject, "type"), (Object)"RECEIVER_STATUS")) return;
            this.readReceiver(jsonObject);
            return;
        }
        this.readMedia(jsonObject);
    }

    /*
     * WARNING - void declaration
     */
    private final void readReceiver(JsonObject body) {
        void var1_1;
        Object object;
        Object object2;
        JsonElement jsonElement = (JsonElement)body.get((Object)"status");
        if (jsonElement == null || (jsonElement = JsonElementKt.getJsonObject((JsonElement)jsonElement)) == null) {
            return;
        }
        JsonElement status = jsonElement;
        Object object3 = jsonElement.get((Object)"applications");
        JsonArray jsonArray = object3 instanceof JsonArray ? (JsonArray)object3 : null;
        JsonObject application = jsonArray != null && (jsonArray = (JsonElement)CollectionsKt.firstOrNull((List)((List)jsonArray))) != null ? JsonElementKt.getJsonObject((JsonElement)jsonArray) : null;
        JsonElement jsonElement2 = (JsonElement)status.get((Object)"volume");
        JsonObject volume = jsonElement2 != null ? JsonElementKt.getJsonObject((JsonElement)jsonElement2) : null;
        JsonObject jsonObject = application;
        JsonObject jsonObject2 = application;
        JsonObject jsonObject3 = application;
        this._receiver.setValue((Object)new Receiver(jsonObject != null ? ChromecastClient.string(jsonObject, "appId") : null, jsonObject2 != null ? ChromecastClient.string(jsonObject2, "sessionId") : null, jsonObject3 != null ? ChromecastClient.string(jsonObject3, "transportId") : null, (object2 = volume) != null && (object2 = (JsonElement)object2.get((Object)"level")) != null && (object2 = JsonElementKt.getJsonPrimitive((JsonElement)object2)) != null && (object2 = JsonElementKt.getDoubleOrNull((JsonPrimitive)object2)) != null ? Float.valueOf((float)((Double)object2).doubleValue()) : null, (object = var1_1) != null && (object = (JsonElement)object.get((Object)"muted")) != null && (object = JsonElementKt.getJsonPrimitive((JsonElement)object)) != null && (object = JsonElementKt.getContentOrNull((JsonPrimitive)object)) != null ? StringsKt.toBooleanStrictOrNull((String)object) : null));
        if (object3 == null) {
            this.transportId = null;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final void readMedia(JsonObject body) {
        block26: {
            block27: {
                block28: {
                    block29: {
                        v0 = (JsonElement)body.get((Object)"requestId");
                        requestId = v0 != null && (v0 = JsonElementKt.getJsonPrimitive((JsonElement)v0)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v0) : null;
                        var3_5 = ChromecastClient.string(body, "type");
                        if (var3_5 == null) break block26;
                        switch (var3_5.hashCode()) {
                            case 431600379: {
                                if (!var3_5.equals("INVALID_PLAYER_STATE")) {
                                    return;
                                }
                                break block27;
                            }
                            case -1125000185: {
                                if (!var3_5.equals("INVALID_REQUEST")) {
                                    return;
                                }
                                break block27;
                            }
                            case 823510221: {
                                if (var3_5.equals("MEDIA_STATUS")) break;
                                return;
                            }
                            case -1830647528: {
                                if (!var3_5.equals("LOAD_CANCELLED")) {
                                    return;
                                }
                                break block27;
                            }
                            case -262628938: {
                                if (!var3_5.equals("LOAD_FAILED")) {
                                    return;
                                }
                                break block27;
                            }
                        }
                        var4_7 = body.get((Object)"status");
                        v1 = var4_7 instanceof JsonArray != false ? (JsonArray)var4_7 : null;
                        if ((v1 != null && (v1 = (JsonElement)CollectionsKt.firstOrNull((List)((List)v1))) != null ? JsonElementKt.getJsonObject((JsonElement)v1) : (entry /* !! */  = null)) == null) {
                            return;
                        }
                        previous = (Media)this._media.getValue();
                        v2 = (JsonElement)entry /* !! */ .get((Object)"media");
                        contentId = v2 != null && (v2 = JsonElementKt.getJsonObject((JsonElement)v2)) != null ? ChromecastClient.string((JsonObject)v2, "contentId") : null;
                        loading = this.pendingLoad;
                        if (loading == null || contentId != null && !Intrinsics.areEqual((Object)contentId, (Object)loading.getUrl())) ** GOTO lbl-1000
                        v3 = requestId;
                        var7_11 = loading.getId();
                        if (v3 != null && v3 == var7_11 || (requestId == null || requestId == 0) && Intrinsics.areEqual((Object)contentId, (Object)loading.getUrl())) {
                            v4 = true;
                        } else lbl-1000:
                        // 2 sources

                        {
                            v4 = matchingLoad = false;
                        }
                        if (loading != null && !matchingLoad) {
                            return;
                        }
                        v5 = (JsonElement)entry /* !! */ .get((Object)"mediaSessionId");
                        v6 = v5 != null && (v5 = JsonElementKt.getJsonPrimitive((JsonElement)v5)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v5) : (sessionId = null);
                        if (loading != null) break block28;
                        if (contentId != null && this.loadedUrl != null && !Intrinsics.areEqual((Object)contentId, (Object)this.loadedUrl)) break block29;
                        if (previous == null || sessionId == null) break block28;
                        contentId = previous.getMediaSessionId();
                        if (sessionId == contentId) break block28;
                    }
                    return;
                }
                v7 = ChromecastClient.string(entry /* !! */ , "playerState");
                if (v7 == null) {
                    return;
                }
                state = v7;
                v8 = (JsonElement)entry /* !! */ .get((Object)"media");
                duration = v8 != null && (v8 = JsonElementKt.getJsonObject((JsonElement)v8)) != null && (v8 = (JsonElement)v8.get((Object)"duration")) != null && (v8 = JsonElementKt.getJsonPrimitive((JsonElement)v8)) != null ? JsonElementKt.getDoubleOrNull((JsonPrimitive)v8) : null;
                v9 = state;
                v10 = (JsonElement)entry /* !! */ .get((Object)"currentTime");
                v11 = (long)((v10 != null && (v10 = JsonElementKt.getJsonPrimitive((JsonElement)v10)) != null && (v10 = JsonElementKt.getDoubleOrNull((JsonPrimitive)v10)) != null ? v10.doubleValue() : 0.0) * 1000.0);
                v12 = duration;
                if (v12 != null) {
                    var13_14 = ((Number)v12).doubleValue();
                    var16_15 = v11;
                    var7_12 = v9;
                    var18_16 = (long)(it * 1000.0);
                    v9 = var7_12;
                    v11 = var16_15;
                    v13 = var18_16;
                } else {
                    v14 = previous;
                    v13 = v14 != null ? v14.getDurationMs() : 0L;
                }
                if ((v15 = (JsonElement)entry /* !! */ .get((Object)"mediaSessionId")) != null && (v15 = JsonElementKt.getJsonPrimitive((JsonElement)v15)) != null && (v15 = JsonElementKt.getIntOrNull((JsonPrimitive)v15)) != null) {
                    v16 = v15.intValue();
                } else {
                    v17 = var3_5;
                    v16 = v17 != null ? v17.getMediaSessionId() : 0;
                }
                entry /* !! */  = ChromecastClient.string(entry /* !! */ , "idleReason");
                var3_6 = v16;
                var22_17 = v13;
                var24_18 = v11;
                var7_12 = v9;
                status = new Media(var7_12, var24_18, var22_17, var3_6, (String)entry /* !! */ );
                this._media.setValue((Object)status);
                this.lastMediaStatusMs = System.nanoTime() / 1000000L;
                if (matchingLoad) {
                    v18 = loading;
                    v19 = this.loadedUrl = v18 != null ? v18.getUrl() : null;
                }
                if (Intrinsics.areEqual((Object)state, (Object)"IDLE") && Intrinsics.areEqual((Object)var1_1.getIdleReason(), (Object)"ERROR")) {
                    this.settleLoad(requestId, "El dispositivo no pudo reproducir el v\u00eddeo.", matchingLoad);
                    return;
                }
                if (Intrinsics.areEqual((Object)state, (Object)"IDLE")) ** break;
                this.settleLoad(requestId, null, matchingLoad);
                return;
            }
            var1_2 = 4;
            var1_2 = 0;
            var3_5 = "El dispositivo rechaz\u00f3 el v\u00eddeo (" + ChromecastClient.string((JsonObject)var1_1, "type") + ").";
            var1_3 = this;
            var1_3.settleLoad((Integer)var2_4, (String)var3_5, false);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void settleLoad(Integer requestId, String failure2, boolean verifiedContent) {
        void var2_3;
        void var3_4;
        Load load2 = this.pendingLoad;
        if (load2 == null) {
            return;
        }
        Load loading = load2;
        if (var3_4 == false) {
            void var1_1;
            void v1 = var1_1;
            int n = loading.getId();
            if (v1 == null) {
                return;
            }
            if (v1.intValue() != n) {
                return;
            }
        }
        loading.getResult().complete((Object)var2_3);
    }

    private static /* synthetic */ void settleLoad$default$1360dd56(ChromecastClient chromecastClient, Integer n, String string2, boolean bl, int n2) {
        chromecastClient.settleLoad(n, string2, false);
    }

    private final void markLost() {
        this._lost.setValue((Object)Boolean.TRUE);
        this.close();
    }

    @Override
    public final void close() {
        CompletableDeferred<String> completableDeferred;
        AutoCloseable autoCloseable;
        Object object = this.connectionLock;
        synchronized (object) {
            this.closed = true;
            autoCloseable = this.socket;
            this.socket = null;
        }
        Socket opened2 = autoCloseable;
        SendChannel.close$default((SendChannel)((SendChannel)this.outgoing), null, (int)1, null);
        Job job2 = this.writerJob;
        if (job2 != null) {
            Job.cancel$default((Job)job2, null, (int)1, null);
        }
        Job job3 = this.heartbeatJob;
        if (job3 != null) {
            Job.cancel$default((Job)job3, null, (int)1, null);
        }
        Job job4 = this.readerJob;
        if (job4 != null) {
            Job.cancel$default((Job)job4, null, (int)1, null);
        }
        if ((completableDeferred = this.pendingLoad) != null && (completableDeferred = completableDeferred.getResult()) != null) {
            Job.cancel$default((Job)((Job)completableDeferred), null, (int)1, null);
        }
        autoCloseable = this;
        try {
            Unit unit;
            ChromecastClient cfr_ignored_0 = (ChromecastClient)autoCloseable;
            Object object2 = object;
            if (object2 != null) {
                ((Socket)object2).close();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.constructor-impl((Object)unit);
            return;
        }
        catch (Throwable throwable) {
            Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
            return;
        }
    }

    private static long nowMs() {
        return System.nanoTime() / 1000000L;
    }

    /*
     * WARNING - void declaration
     */
    private static String string(JsonObject $this$string, String key) {
        void var1_1;
        Object object = $this$string.get((Object)var1_1);
        JsonPrimitive jsonPrimitive = object instanceof JsonPrimitive ? (JsonPrimitive)object : null;
        if (jsonPrimitive != null) {
            return JsonElementKt.getContentOrNull((JsonPrimitive)jsonPrimitive);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit launch$lambda$0(String $appId, ChromecastClient this$0, JsonObjectBuilder $this$send) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"LAUNCH");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"appId", (String)string2);
        string2 = var1_1;
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_2, (String)"requestId", (Number)((ChromecastClient)((Object)string2)).requestIds.getAndIncrement());
        return Unit.INSTANCE;
    }

    private static final Unit launch$lambda$1(JsonObjectBuilder $this$send) {
        JsonObjectBuilder jsonObjectBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)jsonObjectBuilder, (String)"type", (String)"CONNECT");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit load$lambda$1(int $requestId2, ChromecastClient this$0, long $startMs, String $url, String $contentType, long $durationMs, String $title, JsonObjectBuilder $this$send) {
        void var0_1;
        void var1_2;
        void var2_4;
        void $this$load_u24lambda_u241_u240_u240;
        void $this$putJsonObject$iv;
        String key$iv;
        void $this$load_u24lambda_u241_u240;
        void $this$putJsonObject$iv2;
        String key$iv2;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"LOAD");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"requestId", (Number)$requestId2);
        Object object = (Receiver)this$0._receiver.getValue();
        if (object == null || (object = ((Receiver)object).getSessionId()) == null) {
            object = "";
        }
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"sessionId", (String)object);
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"autoplay", (Boolean)Boolean.TRUE);
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"currentTime", (Number)((double)RangesKt.coerceAtLeast((long)$startMs, (long)0L) / 1000.0));
        JsonObjectBuilder $requestId2 = $this$send;
        String string2 = key$iv2 = "media";
        JsonObjectBuilder builder$iv$iv = new JsonObjectBuilder();
        key$iv2 = builder$iv$iv;
        String string3 = string2;
        void var9_9 = $this$putJsonObject$iv2;
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$load_u24lambda_u241_u240, (String)"contentId", (String)$url);
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$load_u24lambda_u241_u240, (String)"contentType", (String)$contentType);
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$load_u24lambda_u241_u240, (String)"streamType", (String)"BUFFERED");
        if ($durationMs > 0L) {
            JsonElementBuildersKt.put((JsonObjectBuilder)$this$load_u24lambda_u241_u240, (String)"duration", (Number)((double)$durationMs / 1000.0));
        }
        String string4 = key$iv = "metadata";
        JsonObjectBuilder builder$iv$iv2 = new JsonObjectBuilder();
        key$iv = builder$iv$iv2;
        String string5 = string4;
        void var4_5 = $this$putJsonObject$iv;
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$load_u24lambda_u241_u240_u240, (String)"metadataType", (Number)0);
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_4, (String)"title", (String)$title);
        var4_5.put(string5, (JsonElement)var1_2.build());
        var9_9.put(string3, (JsonElement)var0_1.build());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit requestStatus$lambda$0$0(ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        ChromecastClient chromecastClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"GET_STATUS");
        JsonElementBuildersKt.put((JsonObjectBuilder)var1_1, (String)"requestId", (Number)chromecastClient.requestIds.getAndIncrement());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit requestStatus$lambda$1$0(ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        ChromecastClient chromecastClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"GET_STATUS");
        JsonElementBuildersKt.put((JsonObjectBuilder)var1_1, (String)"requestId", (Number)chromecastClient.requestIds.getAndIncrement());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit seek$lambda$0(long $positionMs, JsonObjectBuilder $this$mediaCommand) {
        void var2_1;
        long l;
        Intrinsics.checkNotNullParameter((Object)$this$mediaCommand, (String)"$this$mediaCommand");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$mediaCommand, (String)"currentTime", (Number)((double)RangesKt.coerceAtLeast((long)l, (long)0L) / 1000.0));
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_1, (String)"resumeState", (String)"PLAYBACK_START");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit setVolume$lambda$0(float $level, JsonObjectBuilder $this$receiverCommand) {
        void var1_1;
        float f;
        void var2_2;
        void $this$putJsonObject$iv;
        String key$iv;
        Intrinsics.checkNotNullParameter((Object)$this$receiverCommand, (String)"$this$receiverCommand");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$receiverCommand, (String)"type", (String)"SET_VOLUME");
        String string2 = key$iv = "volume";
        JsonObjectBuilder builder$iv$iv = new JsonObjectBuilder();
        key$iv = builder$iv$iv;
        String string3 = string2;
        void var3_4 = $this$putJsonObject$iv;
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_2, (String)"level", (Number)RangesKt.coerceIn((float)f, (float)0.0f, (float)1.0f));
        var3_4.put(string3, (JsonElement)var1_1.build());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit setMuted$lambda$0(boolean $muted, JsonObjectBuilder $this$receiverCommand) {
        void var1_1;
        boolean bl;
        void var2_2;
        void $this$putJsonObject$iv;
        String key$iv;
        Intrinsics.checkNotNullParameter((Object)$this$receiverCommand, (String)"$this$receiverCommand");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$receiverCommand, (String)"type", (String)"SET_VOLUME");
        String string2 = key$iv = "volume";
        JsonObjectBuilder builder$iv$iv = new JsonObjectBuilder();
        key$iv = builder$iv$iv;
        String string3 = string2;
        void var3_4 = $this$putJsonObject$iv;
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_2, (String)"muted", (Boolean)bl);
        var3_4.put(string3, (JsonElement)var1_1.build());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit stopApplication$lambda$0$0(String $sessionId, ChromecastClient $this_runCatching, JsonObjectBuilder $this$send) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)"STOP");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"sessionId", (String)string2);
        string2 = var1_1;
        JsonElementBuildersKt.put((JsonObjectBuilder)var2_2, (String)"requestId", (Number)((ChromecastClient)((Object)string2)).requestIds.getAndIncrement());
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit mediaCommand$lambda$1$0(String $type, int $mediaSessionId, ChromecastClient $this_runCatching, Function1 $extra, JsonObjectBuilder $this$send) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"type", (String)string2);
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"mediaSessionId", (Number)((int)var1_1));
        string2 = var2_2;
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"requestId", (Number)((ChromecastClient)((Object)string2)).requestIds.getAndIncrement());
        var3_3.invoke((Object)$this$send);
        return Unit.INSTANCE;
    }

    private static final Unit mediaCommand$lambda$0(JsonObjectBuilder jsonObjectBuilder) {
        Intrinsics.checkNotNullParameter((Object)jsonObjectBuilder, (String)"<this>");
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit receiverCommand$lambda$0$0(ChromecastClient $this_runCatching, Function1 $build, JsonObjectBuilder $this$send) {
        void var2_2;
        void var1_1;
        ChromecastClient chromecastClient;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)$this$send, (String)"requestId", (Number)chromecastClient.requestIds.getAndIncrement());
        var1_1.invoke((Object)var2_2);
        return Unit.INSTANCE;
    }

    private static final Unit handle$lambda$1$0(JsonObjectBuilder $this$send) {
        JsonObjectBuilder jsonObjectBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$send, (String)"$this$send");
        JsonElementBuildersKt.put((JsonObjectBuilder)jsonObjectBuilder, (String)"type", (String)"PONG");
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ CoroutineScope access$getScope$p(ChromecastClient $this) {
        return $this.scope;
    }

    public static final /* synthetic */ long access$getTransportTimeoutMs$p(ChromecastClient $this) {
        return $this.transportTimeoutMs;
    }

    public static final /* synthetic */ void access$markLost(ChromecastClient $this) {
        $this.markLost();
    }

    public static final /* synthetic */ Function2 access$getOpenSocket$p(ChromecastClient $this) {
        return $this.openSocket;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$ownSocket(ChromecastClient $this, Socket opened2) {
        ChromecastClient chromecastClient = $this;
        Object object = chromecastClient.connectionLock;
        synchronized (object) {
            void var1_2;
            if (chromecastClient.closed) {
                var1_2.close();
                throw new ChromecastException("Conexi\u00f3n cancelada");
            }
            chromecastClient.socket = var1_2;
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setLastPongMs$p(ChromecastClient $this, long l) {
        void var1_1;
        $this.lastPongMs = var1_1;
    }

    public static final /* synthetic */ long access$nowMs(ChromecastClient $this) {
        return System.nanoTime() / 1000000L;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$startWriter(ChromecastClient $this, Socket opened2) {
        void var1_1;
        ChromecastClient chromecastClient = $this;
        $this.writerJob = BuildersKt.launch$default((CoroutineScope)chromecastClient.scope, (CoroutineContext)((CoroutineContext)Dispatchers.getIO()), null, (Function2)((Function2)new /* invalid duplicate definition of identical inner class */), (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setReaderJob$p(ChromecastClient $this, Job job2) {
        void var1_1;
        $this.readerJob = var1_1;
    }

    /*
     * Unable to fully structure code
     */
    public static final /* synthetic */ void access$readLoop(ChromecastClient $this, Socket opened) {
        var0 = $this;
        try {
            v0 = var1_1.getInputStream();
            Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getInputStream(...)");
            var3_2 = v0;
            v1 = var2_6 = v0 instanceof BufferedInputStream != false ? (BufferedInputStream)var3_2 : new BufferedInputStream((InputStream)var3_2, 8192);
            block26: while (CoroutineScopeKt.isActive((CoroutineScope)var0.scope) && !var1_1.isClosed()) {
                block53: {
                    block52: {
                        block51: {
                            var4_11 = CastV2Message.Companion.read(var2_6);
                            var3_2 = var0;
                            var5_12 = var3_2;
                            try {
                                var5_12 = Result.constructor-impl((Object)JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(var4_11.getPayload())));
                            }
                            catch (Throwable var5_13) {
                                var5_12 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var5_13));
                            }
                            v2 = (JsonObject)(Result.isFailure-impl((Object)var5_12) != false ? null : var5_12);
                            if (v2 == null) continue;
                            var5_12 = v2;
                            var6_14 = var4_11.getNamespace();
                            switch (var6_14.hashCode()) {
                                case 1869065811: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.receiver")) {
                                        ** break;
                                    }
                                    break block51;
                                }
                                case 230114220: {
                                    if (var6_14.equals("urn:x-cast:com.google.cast.tp.connection")) break;
                                    ** break;
                                }
                                case -1777555968: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.media")) {
                                        ** break;
                                    }
                                    break block52;
                                }
                                case -1152132498: {
                                    if (!var6_14.equals("urn:x-cast:com.google.cast.tp.heartbeat")) ** break;
                                    if (Intrinsics.areEqual((Object)(var5_12 = ChromecastClient.string((JsonObject)var5_12, "type")), (Object)"PONG")) {
                                        var3_2.lastPongMs = System.nanoTime() / 1000000L;
                                        ** break;
                                    }
                                    if (!Intrinsics.areEqual((Object)var5_12, (Object)"PING")) ** break;
                                    var3_2.lastPongMs = System.nanoTime() / 1000000L;
                                    var5_12 = var3_2;
                                    try {
                                        var5_12 = (ChromecastClient)var5_12;
                                        var5_12.send("sender-kawaii", var4_11.getSource(), "urn:x-cast:com.google.cast.tp.heartbeat", (Function1<? super JsonObjectBuilder, Unit>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, handle$lambda$1$0(kotlinx.serialization.json.JsonObjectBuilder ), (Lkotlinx/serialization/json/JsonObjectBuilder;)Lkotlin/Unit;)());
                                        Result.constructor-impl((Object)Unit.INSTANCE);
                                    }
                                    catch (Throwable var3_3) {
                                        Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var3_3));
                                    }
                                    ** break;
                                }
                            }
                            if (!Intrinsics.areEqual((Object)ChromecastClient.string((JsonObject)var5_12, "type"), (Object)"CLOSE")) ** break;
                            v3 = var4_11.getSource();
                            v4 = var3_2.transportId;
                            if (v4 == null) {
                                v4 = "receiver-0";
                            }
                            if (!Intrinsics.areEqual((Object)v3, (Object)v4)) ** break;
                            super.markLost();
                            continue;
                        }
                        if (Intrinsics.areEqual((Object)ChromecastClient.string((JsonObject)var5_12, "type"), (Object)"RECEIVER_STATUS") && (v5 = (JsonElement)(var4_11 = var5_12).get((Object)"status")) != null && (v5 = JsonElementKt.getJsonObject((JsonElement)v5)) != null) {
                            var5_12 = v5;
                            var6_14 = v5.get((Object)"applications");
                            v6 = var6_14 instanceof JsonArray != false ? (JsonArray)var6_14 : null;
                            var6_14 = v6 != null && (v6 = (JsonElement)CollectionsKt.firstOrNull((List)((List)v6))) != null ? JsonElementKt.getJsonObject((JsonElement)v6) : null;
                            v7 = (JsonElement)var5_12.get((Object)"volume");
                            var4_11 = v7 != null ? JsonElementKt.getJsonObject((JsonElement)v7) : null;
                            v8 = var6_14;
                            v9 = var6_14;
                            v10 = var6_14;
                            var3_2._receiver.setValue((Object)new Receiver(v8 != null ? ChromecastClient.string((JsonObject)v8, "appId") : null, v9 != null ? ChromecastClient.string((JsonObject)v9, "sessionId") : null, v10 != null ? ChromecastClient.string((JsonObject)v10, "transportId") : null, (v11 = var4_11) != null && (v11 = (JsonElement)v11.get((Object)"level")) != null && (v11 = JsonElementKt.getJsonPrimitive((JsonElement)v11)) != null && (v11 = JsonElementKt.getDoubleOrNull((JsonPrimitive)v11)) != null ? Float.valueOf((float)v11.doubleValue()) : null, (v12 = var4_11) != null && (v12 = (JsonElement)v12.get((Object)"muted")) != null && (v12 = JsonElementKt.getJsonPrimitive((JsonElement)v12)) != null && (v12 = JsonElementKt.getContentOrNull((JsonPrimitive)v12)) != null ? StringsKt.toBooleanStrictOrNull((String)v12) : null));
                            if (var6_14 != null) continue;
                            var3_2.transportId = null;
                            continue;
                        }
                        break block53;
                    }
                    var4_11 = var5_12;
                    v13 = (JsonElement)var4_11.get((Object)"requestId");
                    var5_12 = v13 != null && (v13 = JsonElementKt.getJsonPrimitive((JsonElement)v13)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v13) : null;
                    var6_14 = ChromecastClient.string((JsonObject)var4_11, "type");
                    if (var6_14 == null) ** break;
                    tmp = -1;
                    switch (var6_14.hashCode()) {
                        case 431600379: {
                            if (var6_14.equals("INVALID_PLAYER_STATE")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -1125000185: {
                            if (var6_14.equals("INVALID_REQUEST")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case 823510221: {
                            if (var6_14.equals("MEDIA_STATUS")) {
                                tmp = 2;
                            }
                            break;
                        }
                        case -1830647528: {
                            if (var6_14.equals("LOAD_CANCELLED")) {
                                tmp = 1;
                            }
                            break;
                        }
                        case -262628938: {
                            if (var6_14.equals("LOAD_FAILED")) {
                                tmp = 1;
                            }
                            break;
                        }
                    }
                    switch (tmp) {
                        case 2: {
                            var7_17 = var4_11.get((Object)"status");
                            v14 = var7_17 instanceof JsonArray != false ? (JsonArray)var7_17 : null;
                            if ((v14 != null && (v14 = (JsonElement)CollectionsKt.firstOrNull((List)((List)v14))) != null ? JsonElementKt.getJsonObject((JsonElement)v14) : (var4_11 = null)) == null) break;
                            var6_14 = (Media)var3_2._media.getValue();
                            v15 = (JsonElement)var4_11.get((Object)"media");
                            var7_17 = v15 != null && (v15 = JsonElementKt.getJsonObject((JsonElement)v15)) != null ? ChromecastClient.string((JsonObject)v15, "contentId") : null;
                            var8_20 = var3_2.pendingLoad;
                            if (var8_20 == null || var7_17 != null && !Intrinsics.areEqual((Object)var7_17, (Object)var8_20.getUrl())) ** GOTO lbl-1000
                            v16 = var5_12;
                            var10_23 = var8_20.getId();
                            if (v16 != null && v16.intValue() == var10_23 || (var5_12 == null || var5_12.intValue() == 0) && Intrinsics.areEqual((Object)var7_17, (Object)var8_20.getUrl())) {
                                v17 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v17 = var9_22 = false;
                            }
                            if (var8_20 == null || var9_22) {
                                v18 = (JsonElement)var4_11.get((Object)"mediaSessionId");
                                v19 = v18 != null && (v18 = JsonElementKt.getJsonPrimitive((JsonElement)v18)) != null ? JsonElementKt.getIntOrNull((JsonPrimitive)v18) : (var10_24 = null);
                                if (var8_20 == null) {
                                    if (var7_17 != null && var3_2.loadedUrl != null && !Intrinsics.areEqual((Object)var7_17, (Object)var3_2.loadedUrl)) continue block26;
                                    if (var6_14 != null && var10_24 != null) {
                                        var7_18 = var6_14.getMediaSessionId();
                                        if (var10_24.intValue() != var7_18) continue block26;
                                    }
                                }
                                if (ChromecastClient.string((JsonObject)var4_11, "playerState") == null) continue block26;
                                v20 = (JsonElement)var4_11.get((Object)"media");
                                var10_24 = v20 != null && (v20 = JsonElementKt.getJsonObject((JsonElement)v20)) != null && (v20 = (JsonElement)v20.get((Object)"duration")) != null && (v20 = JsonElementKt.getJsonPrimitive((JsonElement)v20)) != null ? JsonElementKt.getDoubleOrNull((JsonPrimitive)v20) : null;
                                v21 = var7_19;
                                v22 = (JsonElement)var4_11.get((Object)"currentTime");
                                v23 = (long)((v22 != null && (v22 = JsonElementKt.getJsonPrimitive((JsonElement)v22)) != null && (v22 = JsonElementKt.getDoubleOrNull((JsonPrimitive)v22)) != null ? v22.doubleValue() : 0.0) * 1000.0);
                                v24 = var10_24;
                                if (v24 != null) {
                                    var29_25 = ((Number)v24).doubleValue();
                                    var32_9 = v23;
                                    var10_24 = v21;
                                    var34_10 = (long)(var29_25 * 1000.0);
                                    v21 = var10_24;
                                    v23 = var32_9;
                                    v25 = var34_10;
                                } else {
                                    v26 = var6_14;
                                    v25 = v26 != null ? v26.getDurationMs() : 0L;
                                }
                                if ((v27 = (JsonElement)var4_11.get((Object)"mediaSessionId")) != null && (v27 = JsonElementKt.getJsonPrimitive((JsonElement)v27)) != null && (v27 = JsonElementKt.getIntOrNull((JsonPrimitive)v27)) != null) {
                                    v28 = v27.intValue();
                                } else {
                                    v29 = var6_14;
                                    v28 = v29 != null ? v29.getMediaSessionId() : 0;
                                }
                                var4_11 = ChromecastClient.string((JsonObject)var4_11, "idleReason");
                                var6_15 = v28;
                                var38_16 = v25;
                                var40_21 = v23;
                                var10_24 = v21;
                                var4_11 = new Media((String)var10_24, var40_21, var38_16, var6_15, (String)var4_11);
                                var3_2._media.setValue(var4_11);
                                var3_2.lastMediaStatusMs = System.nanoTime() / 1000000L;
                                if (var9_22) {
                                    v30 = var8_20;
                                    v31 = var3_2.loadedUrl = v30 != null ? v30.getUrl() : null;
                                }
                                if (Intrinsics.areEqual((Object)var7_19, (Object)"IDLE") && Intrinsics.areEqual((Object)var4_11.getIdleReason(), (Object)"ERROR")) {
                                    super.settleLoad((Integer)var5_12, "El dispositivo no pudo reproducir el v\u00eddeo.", var9_22);
                                    continue block26;
                                }
                                if (!Intrinsics.areEqual((Object)var7_19, (Object)"IDLE")) {
                                    super.settleLoad((Integer)var5_12, null, var9_22);
                                    continue block26;
                                }
                            }
                            break;
                        }
                        case 1: {
                            v32 = var5_12;
                            var3_4 = 4;
                            var3_4 = 0;
                            var5_12 = "El dispositivo rechaz\u00f3 el v\u00eddeo (" + ChromecastClient.string((JsonObject)var4_11, "type") + ").";
                            var4_11 = v32;
                            super.settleLoad((Integer)var4_11, (String)var5_12, false);
                        }
                    }
                }
            }
            return;
        }
        catch (Exception var2_7) {
            if (!var1_1.isClosed()) {
                var3_5 = var0.log;
                var3_5.getTag();
                var1_1 = (BaseLogger)var3_5;
                var3_5 = Severity.Debug;
                if (var1_1.getConfig().getMinSeverity().compareTo((Enum)var3_5) <= 0) {
                    "Conexi\u00f3n Cast cerrada: " + var2_7.getMessage();
                }
            }
            return;
        }
        finally {
            var0.markLost();
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$send(ChromecastClient $this, String source, String destination, String namespace, Function1 build2) {
        void var3_3;
        void var2_2;
        void var1_1;
        $this.send((String)var1_1, (String)var2_2, (String)var3_3, (Function1<? super JsonObjectBuilder, Unit>)build2);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$setHeartbeatJob$p(ChromecastClient $this, Job job2) {
        void var1_1;
        $this.heartbeatJob = var1_1;
    }

    public static final /* synthetic */ long access$getHeartbeatMs$p(ChromecastClient $this) {
        return $this.heartbeatMs;
    }

    public static final /* synthetic */ long access$getLastPongMs$p(ChromecastClient $this) {
        return $this.lastPongMs;
    }

    public static final /* synthetic */ long access$getHeartbeatTimeoutMs$p(ChromecastClient $this) {
        return $this.heartbeatTimeoutMs;
    }

    public static final /* synthetic */ MutableStateFlow access$get_media$p(ChromecastClient $this) {
        return $this._media;
    }

    public static final /* synthetic */ long access$getLastMediaStatusMs$p(ChromecastClient $this) {
        return $this.lastMediaStatusMs;
    }

    public static final /* synthetic */ int access$nextId(ChromecastClient $this) {
        ChromecastClient chromecastClient = $this;
        return chromecastClient.requestIds.getAndIncrement();
    }

    public static final /* synthetic */ Channel access$getOutgoing$p(ChromecastClient $this) {
        return $this.outgoing;
    }

    public static final /* synthetic */ MutableStateFlow access$get_receiver$p(ChromecastClient $this) {
        return $this._receiver;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$awaitLoad(ChromecastClient $this, CompletableDeferred result2, Continuation $completion) {
        void var2_2;
        void var1_1;
        return $this.awaitLoad((CompletableDeferred<String>)var1_1, (Continuation<? super String>)var2_2);
    }

    public static final /* synthetic */ MutableStateFlow access$get_lost$p(ChromecastClient $this) {
        return $this._lost;
    }

    public static final /* synthetic */ Job access$getWriterJob$p(ChromecastClient $this) {
        return $this.writerJob;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$awaitOrLost(ChromecastClient $this, Function1 block, Continuation $completion) {
        void var2_2;
        return $this.awaitOrLost(null, (Continuation)var2_2);
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Companion;", "", "<init>", "()V", "DEFAULT_PORT", "", "DEFAULT_MEDIA_RECEIVER", "", "SENDER", "RECEIVER", "NS_CONNECTION", "NS_HEARTBEAT", "NS_RECEIVER", "NS_MEDIA", "HEARTBEAT_MS", "", "REQUEST_TIMEOUT_MS", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u00c6\u0003J/\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Load;", "", "id", "", "url", "", "result", "Lkotlinx/coroutines/CompletableDeferred;", "<init>", "(ILjava/lang/String;Lkotlinx/coroutines/CompletableDeferred;)V", "getId", "()I", "getUrl", "()Ljava/lang/String;", "getResult", "()Lkotlinx/coroutines/CompletableDeferred;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class Load {
        private final int id;
        private final String url;
        private final CompletableDeferred<String> result;

        /*
         * WARNING - void declaration
         */
        public Load(int id, String url, CompletableDeferred<String> result2) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            Intrinsics.checkNotNullParameter(result2, (String)"result");
            this.id = var1_1;
            this.url = var2_2;
            this.result = var3_3;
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

        private int component1() {
            return this.id;
        }

        private String component2() {
            return this.url;
        }

        private CompletableDeferred<String> component3() {
            return this.result;
        }

        /*
         * WARNING - void declaration
         */
        private static Load copy(int id, String url, CompletableDeferred<String> result2) {
            void var2_2;
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            Intrinsics.checkNotNullParameter(result2, (String)"result");
            return new Load(n, (String)var1_1, (CompletableDeferred<String>)var2_2);
        }

        private static /* synthetic */ Load copy$default$1cb855d5(Load load2, int n, String completableDeferred, CompletableDeferred completableDeferred2, int n2) {
            if ((n2 & 1) != 0) {
                n = load2.id;
            }
            if ((n2 & 2) != 0) {
                completableDeferred = load2.url;
            }
            if ((n2 & 4) != 0) {
                completableDeferred2 = load2.result;
            }
            CompletableDeferred<String> completableDeferred3 = completableDeferred;
            completableDeferred = completableDeferred2;
            CompletableDeferred<String> completableDeferred4 = completableDeferred3;
            int n3 = n;
            Intrinsics.checkNotNullParameter(completableDeferred4, (String)"url");
            Intrinsics.checkNotNullParameter(completableDeferred, (String)"result");
            return new Load(n3, (String)completableDeferred4, completableDeferred);
        }

        public final String toString() {
            return "Load(id=" + this.id + ", url=" + this.url + ", result=" + this.result + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.id);
            n = n * 31 + this.url.hashCode();
            n = n * 31 + this.result.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            Load load2;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Load)) {
                return false;
            }
            load2 = load2;
            if (this.id != load2.id) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.url, (Object)load2.url)) {
                return false;
            }
            return Intrinsics.areEqual(this.result, load2.result);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J=\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\bH\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r\u00ca\u0001\f\b \u0012\b\b!\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Media;", "", "playerState", "", "positionMs", "", "durationMs", "mediaSessionId", "", "idleReason", "<init>", "(Ljava/lang/String;JJILjava/lang/String;)V", "getPlayerState", "()Ljava/lang/String;", "getPositionMs", "()J", "getDurationMs", "getMediaSessionId", "()I", "getIdleReason", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Media {
        private final String playerState;
        private final long positionMs;
        private final long durationMs;
        private final int mediaSessionId;
        private final String idleReason;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Media(String playerState, long positionMs, long durationMs, int mediaSessionId, String idleReason) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)playerState, (String)"playerState");
            this.playerState = var1_1;
            this.positionMs = var2_2;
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

        /*
         * WARNING - void declaration
         */
        private static Media copy(String playerState, long positionMs, long durationMs, int mediaSessionId, String idleReason) {
            void var3_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)playerState, (String)"playerState");
            return new Media(string2, (long)var1_1, (long)var3_2, mediaSessionId, idleReason);
        }

        private static /* synthetic */ Media copy$default$9a030ad(Media object, String string2, long l, long l2, int n, String string3, int n2) {
            if ((n2 & 1) != 0) {
                string2 = ((Media)object).playerState;
            }
            if ((n2 & 2) != 0) {
                l = ((Media)object).positionMs;
            }
            if ((n2 & 4) != 0) {
                l2 = ((Media)object).durationMs;
            }
            if ((n2 & 8) != 0) {
                n = ((Media)object).mediaSessionId;
            }
            if ((n2 & 0x10) != 0) {
                string3 = ((Media)object).idleReason;
            }
            String string4 = string3;
            int n3 = n;
            long l3 = l2;
            long l4 = l;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"playerState");
            return new Media((String)object, l4, l3, n3, string4);
        }

        public final String toString() {
            return "Media(playerState=" + this.playerState + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", mediaSessionId=" + this.mediaSessionId + ", idleReason=" + this.idleReason + ")";
        }

        public final int hashCode() {
            int n = this.playerState.hashCode();
            n = n * 31 + Long.hashCode(this.positionMs);
            n = n * 31 + Long.hashCode(this.durationMs);
            n = n * 31 + Integer.hashCode(this.mediaSessionId);
            n = n * 31 + (this.idleReason == null ? 0 : this.idleReason.hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            Media media;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Media)) {
                return false;
            }
            media = media;
            if (!Intrinsics.areEqual((Object)this.playerState, (Object)media.playerState)) {
                return false;
            }
            if (this.positionMs != media.positionMs) {
                return false;
            }
            if (this.durationMs != media.durationMs) {
                return false;
            }
            if (this.mediaSessionId != media.mediaSessionId) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.idleReason, (Object)media.idleReason);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0011J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0014JJ\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001cJ\u0014\u0010\u001d\u001a\u00020\t2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001f\u001a\u00020 H\u00d6\u0081\u0004J\n\u0010!\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "", "appId", "", "sessionId", "transportId", "volume", "", "muted", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;)V", "getAppId", "()Ljava/lang/String;", "getSessionId", "getTransportId", "getVolume", "()Ljava/lang/Float;", "Ljava/lang/Float;", "getMuted", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Float;Ljava/lang/Boolean;)Lcom/darkdeveloper/kawaiianimes/data/cast/ChromecastClient$Receiver;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Receiver {
        private final String appId;
        private final String sessionId;
        private final String transportId;
        private final Float volume;
        private final Boolean muted;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Receiver(String appId, String sessionId, String transportId, Float volume, Boolean muted) {
            void var3_3;
            void var2_2;
            void var1_1;
            this.appId = var1_1;
            this.sessionId = var2_2;
            this.transportId = var3_3;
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

        /*
         * WARNING - void declaration
         */
        private static Receiver copy(String appId, String sessionId, String transportId, Float volume, Boolean muted) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            return new Receiver(string2, (String)var1_1, (String)var2_2, (Float)var3_3, muted);
        }

        private static /* synthetic */ Receiver copy$default$6c34c11e(Receiver object, String string2, String string3, String object2, Float constable, Boolean bl, int n) {
            if ((n & 1) != 0) {
                string2 = ((Receiver)object).appId;
            }
            if ((n & 2) != 0) {
                string3 = ((Receiver)object).sessionId;
            }
            if ((n & 4) != 0) {
                object2 = ((Receiver)object).transportId;
            }
            if ((n & 8) != 0) {
                constable = ((Receiver)object).volume;
            }
            if ((n & 0x10) != 0) {
                bl = ((Receiver)object).muted;
            }
            String string4 = string2;
            String string5 = string3;
            String string6 = object2;
            Float f = constable;
            constable = bl;
            object2 = f;
            string3 = string6;
            string2 = string5;
            object = string4;
            return new Receiver((String)object, string2, string3, (Float)object2, (Boolean)constable);
        }

        public final String toString() {
            return "Receiver(appId=" + this.appId + ", sessionId=" + this.sessionId + ", transportId=" + this.transportId + ", volume=" + this.volume + ", muted=" + this.muted + ")";
        }

        public final int hashCode() {
            int n = this.appId == null ? 0 : this.appId.hashCode();
            n = n * 31 + (this.sessionId == null ? 0 : this.sessionId.hashCode());
            n = n * 31 + (this.transportId == null ? 0 : this.transportId.hashCode());
            n = n * 31 + (this.volume == null ? 0 : ((Object)this.volume).hashCode());
            n = n * 31 + (this.muted == null ? 0 : ((Object)this.muted).hashCode());
            return n;
        }

        public final boolean equals(Object other) {
            Receiver receiver;
            if (this == other) {
                return true;
            }
            if (!(other instanceof Receiver)) {
                return false;
            }
            receiver = receiver;
            if (!Intrinsics.areEqual((Object)this.appId, (Object)receiver.appId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.sessionId, (Object)receiver.sessionId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.transportId, (Object)receiver.transportId)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.volume, (Object)receiver.volume)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.muted, (Object)receiver.muted);
        }
    }
}

