/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  io.ktor.client.HttpClient
 *  io.ktor.client.request.HttpRequestBuilder
 *  io.ktor.client.request.HttpRequestKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.client.statement.ReadersKt
 *  io.ktor.http.ContentType
 *  io.ktor.http.Headers
 *  io.ktor.http.HeadersBuilder
 *  io.ktor.http.HttpMessage
 *  io.ktor.http.HttpMessageBuilder
 *  io.ktor.http.HttpMessagePropertiesKt
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.http.content.OutgoingContent$ByteArrayContent
 *  io.ktor.http.content.OutgoingContent$NoContent
 *  io.ktor.server.application.Application
 *  io.ktor.server.application.ApplicationCall
 *  io.ktor.server.cio.CIO
 *  io.ktor.server.cio.CIOApplicationEngine
 *  io.ktor.server.engine.ApplicationEngineFactory
 *  io.ktor.server.engine.EmbeddedServer
 *  io.ktor.server.engine.EmbeddedServerKt
 *  io.ktor.server.engine.EngineConnectorConfig
 *  io.ktor.server.routing.Route
 *  io.ktor.server.routing.Routing
 *  io.ktor.server.routing.RoutingBuilderKt
 *  io.ktor.server.routing.RoutingContext
 *  io.ktor.server.routing.RoutingRootKt
 *  io.ktor.util.reflect.TypeInfo
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.IntIterator
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.CoroutineContext$Key
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.IntProgression
 *  kotlin.ranges.RangesKt
 *  kotlin.reflect.KClass
 *  kotlin.reflect.KType
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  kotlinx.coroutines.CoroutineExceptionHandler$Key
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.CoroutineStart
 *  kotlinx.coroutines.Deferred
 *  kotlinx.coroutines.DelayKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  kotlinx.coroutines.SupervisorKt
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.cast.CastHlsVariants;
import com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer;
import com.darkdeveloper.kawaiianimes.data.cast.LocalResourceCache;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.statement.ReadersKt;
import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessage;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.content.OutgoingContent;
import io.ktor.server.application.Application;
import io.ktor.server.application.ApplicationCall;
import io.ktor.server.cio.CIO;
import io.ktor.server.cio.CIOApplicationEngine;
import io.ktor.server.engine.ApplicationEngineFactory;
import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.engine.EngineConnectorConfig;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.Routing;
import io.ktor.server.routing.RoutingBuilderKt;
import io.ktor.server.routing.RoutingContext;
import io.ktor.server.routing.RoutingRootKt;
import io.ktor.util.reflect.TypeInfo;
import java.io.IOException;
import java.lang.invoke.LambdaMetafactory;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002\\]B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\u0004\b\f\u0010\rJ>\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0.2\u0006\u0010/\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\u001f2\b\b\u0002\u00101\u001a\u00020#J\u0006\u00102\u001a\u00020\bJ\u000e\u00103\u001a\u00020#H\u0086@\u00a2\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\tJ\u0006\u00106\u001a\u00020\tJ\u0006\u00107\u001a\u00020\tJ\u001e\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020#H\u0082@\u00a2\u0006\u0002\u0010<J&\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0082@\u00a2\u0006\u0002\u0010CJ&\u0010D\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0082@\u00a2\u0006\u0002\u0010CJ\u001a\u0010E\u001a\u0004\u0018\u00010>2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J \u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020>2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J(\u0010H\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\u0003H\u0082@\u00a2\u0006\u0002\u0010JJ\u0010\u0010K\u001a\u00020B2\u0006\u0010@\u001a\u00020\bH\u0002J\u0018\u0010L\u001a\u00020\b2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0002J \u0010O\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J\u0018\u0010P\u001a\u00020Q2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J8\u0010R\u001a\u00020\t2\u0006\u00109\u001a\u00020:2\u0006\u0010G\u001a\u00020>2\u0006\u0010S\u001a\u00020Q2\u0006\u0010;\u001a\u00020#2\b\b\u0002\u0010T\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0002\u0010UJ \u0010V\u001a\u00020W2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\bH\u0002J$\u0010Z\u001a\u00020\t*\u00020[2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0019\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\b$\u0010%R\u0018\u0010&\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010'X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020#8F\u00a2\u0006\u0006\u001a\u0004\b*\u0010%\u00ca\u0001\f\b_\u0012\b\b`\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006^"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;", "", "port", "", "httpClient", "Lio/ktor/client/HttpClient;", "onDiagnostic", "Lkotlin/Function1;", "", "", "localCache", "Lcom/darkdeveloper/kawaiianimes/data/cast/LocalResourceCache;", "<init>", "(ILio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/data/cast/LocalResourceCache;)V", "getOnDiagnostic", "()Lkotlin/jvm/functions/Function1;", "setOnDiagnostic", "(Lkotlin/jvm/functions/Function1;)V", "requestedPort", "boundPort", "getPort", "()I", "_quality", "Lkotlinx/coroutines/flow/MutableStateFlow;", "quality", "Lkotlinx/coroutines/flow/StateFlow;", "getQuality", "()Lkotlinx/coroutines/flow/StateFlow;", "stream", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;", "durationMs", "", "getDurationMs", "()J", "hasReceiverRequests", "", "getHasReceiverRequests", "()Z", "server", "Lio/ktor/server/engine/EmbeddedServer;", "engineScope", "Lkotlinx/coroutines/CoroutineScope;", "isAlive", "configureStream", "streamUrl", "headers", "", "ip", "positionMs", "flattenMaster", "playlistUrl", "prefetchM3u8", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelActiveStream", "start", "stop", "serve", "call", "Lio/ktor/server/application/ApplicationCall;", "head", "(Lio/ktor/server/application/ApplicationCall;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetch", "", "active", "url", "kind", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUpstream", "readLocalResource", "validateResource", "bytes", "playlist", "depth", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "classify", "resolve", "parent", "relative", "localUrl", "mime", "Lio/ktor/http/ContentType;", "respondBytes", "type", "length", "(Lio/ktor/server/application/ApplicationCall;[BLio/ktor/http/ContentType;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "relayHeaders", "Lio/ktor/http/Headers;", "range", "origin", "resourceHeaders", "Lio/ktor/client/request/HttpRequestBuilder;", "Kind", "Stream", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ApplicationResponseFunctions.kt\nio/ktor/server/response/ApplicationResponseFunctionsKt\n+ 6 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Headers.kt\nio/ktor/http/Headers$Companion\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 11 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,420:1\n1#2:421\n56#3,4:422\n184#4,2:426\n48#5,2:428\n25#5:430\n26#5:444\n50#5:445\n48#5,2:446\n25#5:448\n26#5:462\n50#5:463\n25#5:464\n26#5:478\n25#5:490\n26#5:504\n25#5:505\n26#5:519\n48#5,2:520\n25#5:522\n26#5:536\n50#5:537\n48#5,2:538\n25#5:540\n26#5:554\n50#5:555\n25#5:582\n26#5:596\n25#5:597\n26#5:611\n25#5:612\n26#5:626\n97#6,4:431\n119#6,8:435\n101#6:443\n97#6,4:449\n119#6,8:453\n101#6:461\n97#6,4:465\n119#6,8:469\n101#6:477\n97#6,4:491\n119#6,8:495\n101#6:503\n97#6,4:506\n119#6,8:510\n101#6:518\n97#6,4:523\n119#6,8:527\n101#6:535\n97#6,4:541\n119#6,8:545\n101#6:553\n97#6,4:583\n119#6,8:587\n101#6:595\n97#6,4:598\n119#6,8:602\n101#6:610\n97#6,4:613\n119#6,8:617\n101#6:625\n691#7:479\n467#7,3:480\n692#7,3:483\n470#7,3:486\n42#7:489\n595#7:556\n377#7:557\n596#7,3:558\n201#7,2:561\n42#7:563\n1945#8,3:564\n1745#8:567\n1820#8,3:568\n2091#8,3:571\n777#8:574\n873#8,2:575\n2199#8,2:577\n777#8:579\n873#8,2:580\n31#9:627\n635#10,7:628\n221#11,2:635\n*S KotlinDebug\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer\n*L\n95#1:422,4\n128#1:426,2\n148#1:428,2\n148#1:430\n148#1:444\n148#1:445\n153#1:446,2\n153#1:448\n153#1:462\n153#1:463\n159#1:464\n159#1:478\n168#1:490\n168#1:504\n174#1:505\n174#1:519\n181#1:520,2\n181#1:522\n181#1:536\n181#1:537\n182#1:538,2\n182#1:540\n182#1:554\n182#1:555\n368#1:582\n368#1:596\n378#1:597\n378#1:611\n386#1:612\n386#1:626\n148#1:431,4\n148#1:435,8\n148#1:443\n153#1:449,4\n153#1:453,8\n153#1:461\n159#1:465,4\n159#1:469,8\n159#1:477\n168#1:491,4\n168#1:495,8\n168#1:503\n174#1:506,4\n174#1:510,8\n174#1:518\n181#1:523,4\n181#1:527,8\n181#1:535\n182#1:541,4\n182#1:545,8\n182#1:553\n368#1:583,4\n368#1:587,8\n368#1:595\n378#1:598,4\n378#1:602,8\n378#1:610\n386#1:613,4\n386#1:617,8\n386#1:625\n163#1:479\n163#1:480,3\n163#1:483,3\n163#1:486,3\n163#1:489\n204#1:556\n204#1:557\n204#1:558,3\n204#1:561,2\n204#1:563\n235#1:564,3\n243#1:567\n243#1:568,3\n245#1:571,3\n246#1:574\n246#1:575,2\n252#1:577,2\n275#1:579\n275#1:580,2\n396#1:627\n416#1:628,7\n417#1:635,2\n*E\n"})
public final class HlsProxyServer {
    private final HttpClient httpClient;
    private Function1<? super String, Unit> onDiagnostic;
    private final LocalResourceCache localCache;
    private final int requestedPort;
    private volatile int boundPort;
    private final MutableStateFlow<String> _quality;
    private final StateFlow<String> quality;
    private volatile Stream stream;
    private volatile EmbeddedServer<?, ?> server;
    private CoroutineScope engineScope;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private HlsProxyServer(int port, HttpClient httpClient, Function1<? super String, Unit> onDiagnostic, LocalResourceCache localCache) {
        void var1_1;
        void var3_3;
        void var2_2;
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.httpClient = var2_2;
        this.onDiagnostic = var3_3;
        this.localCache = localCache;
        this.requestedPort = var1_1;
        this._quality = StateFlowKt.MutableStateFlow(null);
        this.quality = FlowKt.asStateFlow(this._quality);
    }

    public /* synthetic */ HlsProxyServer(int n, HttpClient httpClient, Function1 function1, LocalResourceCache localResourceCache, int n2) {
        this(0, httpClient, null, null);
    }

    public final Function1<String, Unit> getOnDiagnostic() {
        return this.onDiagnostic;
    }

    /*
     * WARNING - void declaration
     */
    private void setOnDiagnostic(Function1<? super String, Unit> function1) {
        void var1_1;
        this.onDiagnostic = var1_1;
    }

    private int getPort() {
        return this.boundPort;
    }

    public final StateFlow<String> getQuality() {
        return this.quality;
    }

    public final long getDurationMs() {
        Stream stream = this.stream;
        if (stream != null) {
            return stream.getDurationMs();
        }
        return 0L;
    }

    public final boolean getHasReceiverRequests() {
        Object object = this.stream;
        return (object != null && (object = ((Stream)object).getReceiverRequests()) != null ? ((AtomicInteger)object).get() : 0) > 0;
    }

    private boolean isAlive() {
        return this.server != null;
    }

    /*
     * WARNING - void declaration
     */
    public final void configureStream(String streamUrl, Map<String, String> headers, String ip, long positionMs, boolean flattenMaster) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        Intrinsics.checkNotNullParameter((Object)ip, (String)"ip");
        Object[] objectArray = new String[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "https";
        objectArray2[1] = "http";
        Iterable iterable = CollectionsKt.listOf((Object[])objectArray2);
        String string3 = new URI(streamUrl).getScheme();
        if (string3 != null) {
            String string4 = string3.toLowerCase(Locale.ROOT);
            string2 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        } else {
            string2 = null;
        }
        if (!CollectionsKt.contains((Iterable)iterable, (Object)string2)) {
            streamUrl = "Failed requirement.";
            throw new IllegalArgumentException(streamUrl.toString());
        }
        if (!(!StringsKt.isBlank((CharSequence)ip) && !Intrinsics.areEqual((Object)ip, (Object)"0.0.0.0"))) {
            streamUrl = "No usable LAN address";
            throw new IllegalArgumentException(streamUrl.toString());
        }
        this.cancelActiveStream();
        this._quality.setValue(null);
        this.stream = new Stream((String)var1_1, MapsKt.toMap((Map)var2_2), (String)(StringsKt.contains$default((CharSequence)ip, (char)':', (boolean)false, (int)2, null) ? "[" + ip + "]" : var3_3), flattenMaster, RangesKt.coerceAtLeast((long)positionMs, (long)0L));
    }

    private static /* synthetic */ void configureStream$default$25c2b2de(HlsProxyServer hlsProxyServer, String string2, Map map2, String string3, long l, boolean bl, int n) {
        if ((n & 8) != 0) {
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            bl = true;
        }
        hlsProxyServer.configureStream(string2, map2, string3, l, bl);
    }

    /*
     * WARNING - void declaration
     */
    public final String playlistUrl() {
        Object object;
        block3: {
            block2: {
                void var1_1;
                object = this.stream;
                if (object == null) break block2;
                Stream it = object;
                void v1 = var1_1;
                object = this.localUrl((Stream)v1, v1.getUrl(), Kind.PLAYLIST);
                if (object != null) break block3;
            }
            throw new IllegalStateException("No active cast stream".toString());
        }
        return object;
    }

    /*
     * Unable to fully structure code
     */
    public final Object prefetchM3u8(Continuation<? super Boolean> $completion) {
        if (!($completion instanceof prefetchM3u8.1)) ** GOTO lbl-1000
        var3_4 = $completion;
        if ((var3_4.label & -2147483648) != 0) {
            var3_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Stream L$0$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ HlsProxyServer this$0;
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
                    return this.this$0.prefetchM3u8((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.stream;
                if (v0 == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                active = v0;
                v1 = $continuation.L$0$5f790d9c = active;
                $continuation.label = 1;
                if (HlsProxyServer.playlist$default$539cc487$87bbb83(this, (Stream)v1, v1.getUrl(), 0, $continuation, 4) == var4_6) {
                    return var4_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                active = var3_4.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)var2_5);
lbl26:
                    // 2 sources

                    active = this.stream == active;
                }
                catch (CancellationException v2) {
                    active = v2;
                    throw v2;
                }
                catch (Exception e) {
                    v3 = this.onDiagnostic;
                    if (v3 != null) {
                        v3.invoke((Object)("Cast playlist unavailable: " + var1_3.getClass().getSimpleName()));
                    }
                    var1_2 = false;
                }
                return Boxing.boxBoolean((boolean)(var1_2 != false));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    public final void cancelActiveStream() {
        void var1_1;
        Stream previous = this.stream;
        this.stream = null;
        CoroutineScope coroutineScope = var1_1;
        if (coroutineScope != null && (coroutineScope = coroutineScope.getScope()) != null) {
            CoroutineScopeKt.cancel$default((CoroutineScope)coroutineScope, null, (int)1, null);
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void start() {
        HlsProxyServer hlsProxyServer = this;
        if (hlsProxyServer.server != null) {
            return;
        }
        CoroutineExceptionHandler.Key key = CoroutineExceptionHandler.Key;
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()).plus((CoroutineContext)new CoroutineExceptionHandler(key, this){
            private /* synthetic */ HlsProxyServer this$0;
            {
                void var1_1;
                this.this$0 = hlsProxyServer;
                super((CoroutineContext.Key)var1_1);
            }

            /*
             * WARNING - void declaration
             */
            public final void handleException(CoroutineContext context, Throwable exception) {
                Throwable cause = exception;
                HlsProxyServer hlsProxyServer = this.this$0;
                try {
                    Unit unit;
                    Function1<String, Unit> function1 = hlsProxyServer.getOnDiagnostic();
                    if (function1 != null) {
                        void var1_1;
                        function1.invoke((Object)("Cast relay engine failed: " + var1_1.getClass().getSimpleName()));
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                    return;
                }
                catch (Throwable throwable) {
                    Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
                    return;
                }
            }
        }));
        Ref.ObjectRef candidate22 = new Ref.ObjectRef();
        try {
            key = CIO.INSTANCE;
            int n = this.requestedPort;
            candidate22.element = EmbeddedServerKt.embeddedServer$default((CoroutineScope)scope, (ApplicationEngineFactory)((ApplicationEngineFactory)key), (int)n, (String)"0.0.0.0", null, null, (Function2)((Function2)new Function2<Application, Continuation<? super Unit>, Object>(this, null){
                private int label;
                private /* synthetic */ Object L$0;
                private /* synthetic */ HlsProxyServer this$0;
                {
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    super(2, (Continuation)var2_2);
                }

                /*
                 * WARNING - void declaration
                 */
                public final Object invokeSuspend(Object $result) {
                    void var1_1;
                    Application application = (Application)this.L$0;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    ResultKt.throwOnFailure((Object)var1_1);
                    RoutingRootKt.routing((Application)application, arg_0 -> start.1.invokeSuspend$lambda$0(this.this$0, arg_0));
                    return Unit.INSTANCE;
                }

                /*
                 * WARNING - void declaration
                 */
                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    void var1_1;
                    start.1 var2_2;
                    var2_2 = new /* invalid duplicate definition of identical inner class */;
                    v0.L$0 = var1_1;
                    return (Continuation)var2_2;
                }

                /*
                 * WARNING - void declaration
                 */
                private Object invoke(Application p1, Continuation<? super Unit> p2) {
                    void var2_2;
                    void var1_1;
                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                }

                /*
                 * WARNING - void declaration
                 */
                private static final Unit invokeSuspend$lambda$0(HlsProxyServer this$0, Routing $this$routing) {
                    HlsProxyServer hlsProxyServer;
                    void var1_1;
                    RoutingBuilderKt.get((Route)((Route)$this$routing), (String)"/playlist.m3u8", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(this$0, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ HlsProxyServer this$0;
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
                            RoutingContext routingContext = (RoutingContext)this.L$0;
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$get;
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)routingContext);
                                    this.label = 1;
                                    if (HlsProxyServer.access$serve(this.this$0, (ApplicationCall)$this$get.getCall(), false, (Continuation)this) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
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
                            void var1_1;
                            start.1.1 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(RoutingContext p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }));
                    RoutingBuilderKt.head((Route)((Route)$this$routing), (String)"/playlist.m3u8", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(this$0, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ HlsProxyServer this$0;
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
                            RoutingContext routingContext = (RoutingContext)this.L$0;
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$head;
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)routingContext);
                                    this.label = 1;
                                    if (HlsProxyServer.access$serve(this.this$0, (ApplicationCall)$this$head.getCall(), true, (Continuation)this) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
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
                            void var1_1;
                            start.1.2 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(RoutingContext p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }));
                    RoutingBuilderKt.get((Route)((Route)$this$routing), (String)"/segment.ts", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(this$0, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ HlsProxyServer this$0;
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
                            RoutingContext routingContext = (RoutingContext)this.L$0;
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$get;
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)routingContext);
                                    this.label = 1;
                                    if (HlsProxyServer.access$serve(this.this$0, (ApplicationCall)$this$get.getCall(), false, (Continuation)this) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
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
                            void var1_1;
                            start.1.3 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(RoutingContext p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }));
                    RoutingBuilderKt.head((Route)((Route)$this$routing), (String)"/segment.ts", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(this$0, null){
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ HlsProxyServer this$0;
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
                            RoutingContext routingContext = (RoutingContext)this.L$0;
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$head;
                                    ResultKt.throwOnFailure((Object)$result);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)routingContext);
                                    this.label = 1;
                                    if (HlsProxyServer.access$serve(this.this$0, (ApplicationCall)$this$head.getCall(), true, (Continuation)this) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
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
                            void var1_1;
                            start.1.4 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(RoutingContext p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }));
                    RoutingBuilderKt.options((Route)((Route)var1_1), (String)"/{path...}", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(hlsProxyServer, null){
                        private Object L$1;
                        private Object L$2;
                        private int label;
                        private /* synthetic */ Object L$0;
                        private /* synthetic */ HlsProxyServer this$0;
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
                            RoutingContext routingContext = (RoutingContext)this.L$0;
                            Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void var3_4;
                                    void var1_1;
                                    KType kType;
                                    void $this$respond$iv;
                                    OutgoingContent.NoContent message$iv;
                                    void $this$options;
                                    ResultKt.throwOnFailure((Object)$result);
                                    $result = (ApplicationCall)$this$options.getCall();
                                    OutgoingContent.NoContent noContent = message$iv = new OutgoingContent.NoContent(this.this$0, (RoutingContext)$this$options){
                                        private final HttpStatusCode status;
                                        private final Headers headers;
                                        {
                                            void var2_2;
                                            void var1_1;
                                            this.status = HttpStatusCode.Companion.getNoContent();
                                            this.headers = HlsProxyServer.relayHeaders$default$57082319((HlsProxyServer)var1_1, null, var2_2.getCall().getRequest().getHeaders().get("Origin"), 1);
                                        }

                                        public final HttpStatusCode getStatus() {
                                            return this.status;
                                        }

                                        public final Headers getHeaders() {
                                            return this.headers;
                                        }
                                    };
                                    void var5_6 = $this$respond$iv;
                                    KClass kClass = Reflection.getOrCreateKotlinClass(start.1.1.class);
                                    try {
                                        kType = Reflection.typeOf(start.1.1.class);
                                    }
                                    catch (Throwable throwable) {
                                        kType = null;
                                    }
                                    KClass kClass2 = kClass;
                                    kClass = kType;
                                    kType = kClass2;
                                    kClass = new TypeInfo((KClass)kType, false, (KType)kClass);
                                    this.L$0 = SpillingKt.nullOutSpilledVariable((Object)routingContext);
                                    this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                    this.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                                    this.label = 1;
                                    if (var5_6.respond((Object)noContent, (TypeInfo)kClass, (Continuation)this) != object) return Unit.INSTANCE;
                                    return object;
                                }
                                case 1: {
                                    void var1_1;
                                    start.1.1 cfr_ignored_0 = (Object)this.L$2;
                                    ApplicationCall cfr_ignored_1 = (ApplicationCall)this.L$1;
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
                            start.1.5 var2_2;
                            var2_2 = new /* invalid duplicate definition of identical inner class */;
                            v0.L$0 = var1_1;
                            return (Continuation)var2_2;
                        }

                        /*
                         * WARNING - void declaration
                         */
                        private Object invoke(RoutingContext p1, Continuation<? super Unit> p2) {
                            void var2_2;
                            void var1_1;
                            return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }));
                    return Unit.INSTANCE;
                }
            }), (int)24, null);
            ((EmbeddedServer)candidate22.element).start(false);
            int actualPort22 = ((Number)BuildersKt.runBlockingK$default(null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Integer>, Object>(candidate22, null){
                private int label;
                private /* synthetic */ Ref.ObjectRef<EmbeddedServer<?, ?>> $candidate;
                {
                    void var2_2;
                    void var1_1;
                    this.$candidate = var1_1;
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
                            Object object2 = ((CIOApplicationEngine)((EmbeddedServer)this.$candidate.element).getEngine()).resolvedConnectors((Continuation)this);
                            if (object2 != object) return Boxing.boxInt((int)((EngineConnectorConfig)CollectionsKt.single((List)((List)object2))).getPort());
                            return object;
                        }
                        case 1: {
                            void var1_1;
                            ResultKt.throwOnFailure((Object)$result);
                            Object object2 = var1_1;
                            return Boxing.boxInt((int)((EngineConnectorConfig)CollectionsKt.single((List)((List)object2))).getPort());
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
                private Object invoke(CoroutineScope p1, Continuation<? super Integer> p2) {
                    void var2_2;
                    void var1_1;
                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null)).intValue();
            if (!(actualPort22 > 0)) {
                String actualPort22 = "Cast relay did not bind a listening port";
                throw new IllegalStateException(actualPort22.toString());
            }
            this.boundPort = actualPort22;
            this.engineScope = scope;
            this.server = (EmbeddedServer)candidate22.element;
            return;
        }
        catch (Exception e) {
            Throwable cause;
            Throwable throwable;
            Object v2;
            block11: {
                try {
                    Unit unit;
                    EmbeddedServer embeddedServer = (EmbeddedServer)candidate22.element;
                    if (embeddedServer != null) {
                        embeddedServer.stop(0L, 500L);
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    Result.constructor-impl(unit);
                }
                catch (Throwable candidate22) {
                    Result.constructor-impl((Object)ResultKt.createFailure((Throwable)candidate22));
                }
                CoroutineScopeKt.cancel$default((CoroutineScope)hlsProxyServer, null, (int)1, null);
                this.boundPort = 0;
                candidate22 = SequencesKt.generateSequence((Object)e, HlsProxyServer::start$lambda$3);
                for (Object element$iv : candidate22) {
                    void var2_6;
                    Throwable throwable2 = (Throwable)element$iv;
                    if (!(!(throwable2 instanceof CancellationException))) continue;
                    v2 = var2_6;
                    break block11;
                }
                v2 = null;
            }
            if ((throwable = (Throwable)v2) == null) {
                void var3_5;
                throwable = cause = (Throwable)var3_5;
            }
            if (throwable instanceof CancellationException) {
                throw cause;
            }
            throw new IOException("Unable to start Cast relay", cause);
        }
    }

    public final synchronized void stop() {
        this.cancelActiveStream();
        try {
            EmbeddedServer<?, ?> embeddedServer = this.server;
            if (embeddedServer != null) {
                embeddedServer.stop(100L, 500L);
            }
            return;
        }
        finally {
            this.server = null;
            this.boundPort = 0;
            CoroutineScope coroutineScope = this.engineScope;
            if (coroutineScope != null) {
                CoroutineScopeKt.cancel$default((CoroutineScope)coroutineScope, null, (int)1, null);
            }
            this.engineScope = null;
        }
    }

    /*
     * Exception decompiling
     */
    private final Object serve(ApplicationCall call, boolean head, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [23[CASE], 19[SWITCH]], but top level block is 4[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object fetch(Stream active, String url, Kind kind, Continuation<? super byte[]> $completion) {
        if (!($completion instanceof fetch.1)) ** GOTO lbl-1000
        var7_6 = $completion;
        if ((var7_6.label & -2147483648) != 0) {
            var7_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Deferred L$5$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ HlsProxyServer this$0;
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
                    return HlsProxyServer.access$fetch(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var8_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (kind == Kind.PLAYLIST) {
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)active);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)url);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)kind);
                    $continuation.label = 1;
                    v0 = this.fetchUpstream(active, url, kind, (Continuation<? super byte[]>)$continuation);
                    v1 = v0;
                    if (v0 != var8_7) return v1;
                    return var8_7;
                }
                ** GOTO lbl32
            }
            case 1: {
                (Kind)$continuation.L$2;
                (String)$continuation.L$1;
                (Stream)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                return v1;
            }
lbl32:
            // 1 sources

            v2 = active.cached(url);
            if (v2 != null) {
                var6_8 = v2;
                return v2;
            }
            candidate = BuildersKt.async$default((CoroutineScope)active.getScope(), null, (CoroutineStart)CoroutineStart.LAZY, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super byte[]>, Object>(this, active, url, kind, null){
                private int label;
                private /* synthetic */ HlsProxyServer this$0;
                private /* synthetic */ Stream $active;
                private /* synthetic */ String $url;
                private /* synthetic */ Kind $kind;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    this.$active = var2_2;
                    this.$url = var3_3;
                    this.$kind = $kind;
                    super(2, $completion);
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
                            v0 = HlsProxyServer.access$fetchUpstream(this.this$0, this.$active, this.$url, this.$kind, (Continuation)this);
                            if (v0 == var2_2) {
                                return var2_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = var1_1;
lbl13:
                            // 2 sources

                            var1_1 = v0;
                            var2_2 = this.$active;
                            var3_3 = this.$url;
                            it = (byte[])var1_1;
                            var2_2.retain(var3_3, it);
                            return var1_1;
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
                private Object invoke(CoroutineScope p1, Continuation<? super byte[]> p2) {
                    void var2_2;
                    void var1_1;
                    return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)1, null);
            running = active.getInFlight().putIfAbsent(url, (Deferred<byte[]>)candidate);
            if (running != null) {
                Job.cancel$default((Job)((Job)candidate), null, (int)1, null);
            }
            if ((v3 = running) == null) {
                v3 = candidate;
            }
            selected = v3;
            try {
                $continuation.L$0 = active;
                $continuation.L$1 = url;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)candidate);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)running);
                $continuation.L$5$5f790d9c = selected;
                $continuation.label = 2;
                v4 = selected.await((Continuation)$continuation);
            }
            catch (Throwable var3_4) {
                if (selected.isCompleted() == false) throw var3_4;
                var1_1.getInFlight().remove(var2_2, selected);
                throw var3_4;
            }
            v5 = v4;
            if (v4 == var8_7) {
                return var8_7;
            }
            ** GOTO lbl74
            case 2: {
                selected = $continuation.L$5$5f790d9c;
                (Deferred)$continuation.L$4;
                (Deferred)$continuation.L$3;
                (Kind)$continuation.L$2;
                url = (String)$continuation.L$1;
                active = (Stream)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)var4_5);
                    v5 = var4_5;
lbl74:
                    // 2 sources

                    var3_3 = (byte[])v5;
                }
                if (selected.isCompleted() == false) return var3_3;
                active.getInFlight().remove(url, selected);
                return var3_3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchUpstream(Stream active, String url, Kind kind, Continuation<? super byte[]> $completion) {
        if (!($completion instanceof fetchUpstream.1)) ** GOTO lbl-1000
        var16_5 = $completion;
        if ((var16_5.label & -2147483648) != 0) {
            var16_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Stream L$0$5f790d9c;
                Object L$1;
                Kind L$2$5f790d9c;
                Ref.ObjectRef L$3$5f790d9c;
                Object L$4;
                Object L$5;
                Object L$6;
                Object L$7;
                Object L$8;
                Object L$9;
                Object L$10;
                Object L$11;
                int I$0;
                int I$1;
                int I$2;
                /* synthetic */ Object result;
                private /* synthetic */ HlsProxyServer this$0;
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
                    return HlsProxyServer.access$fetchUpstream(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = this.readLocalResource(url, kind);
                if (v0 != null) {
                    var6_8 = v0;
                    return v0;
                }
                failure = new Ref.ObjectRef();
                var5_10 = 3;
                var6_9 = 0;
lbl19:
                // 2 sources

                while (var6_9 < var5_10) {
                    attempt = var6_9;
                    if (!(this.stream == active)) {
                        $result = "Cast source changed";
                        throw new IllegalStateException($result.toString());
                    }
                    $result = this.httpClient;
                    var8_13 = url;
                    $completion$iv = $continuation;
                    var12_16 = $this$get$iv$iv = $this$get$iv;
                    $this$get_u24lambda_u240$iv = var13_17 = new HttpRequestBuilder();
                    HttpRequestKt.url((HttpRequestBuilder)var13_17, (String)urlString$iv);
                    HlsProxyServer.resourceHeaders($this$get_u24lambda_u240$iv, active, url, kind);
                    builder$iv$iv$iv.setMethod(HttpMethod.Get);
                    $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                    builder$iv$iv$iv$iv = builder$iv$iv$iv;
                    $continuation.L$0$5f790d9c = active;
                    $continuation.L$1 = url;
                    $continuation.L$2$5f790d9c = kind;
                    $continuation.L$3$5f790d9c = failure;
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                    $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                    $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$completion$iv);
                    $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                    $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                    $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                    $continuation.L$10 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                    $continuation.L$11 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                    $continuation.I$0 = var5_10;
                    $continuation.I$1 = var6_9;
                    $continuation.I$2 = attempt;
                    $continuation.label = 1;
                    v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$completion$iv);
                    ** if (v1 != var17_7) goto lbl54
lbl53:
                    // 1 sources

                    return var17_7;
lbl54:
                    // 1 sources

                    ** GOTO lbl83
                }
                break;
            }
            case 1: {
                attempt = $continuation.I$2;
                var6_9 = $continuation.I$1;
                var5_10 = $continuation.I$0;
                (HttpRequestBuilder)$continuation.L$11;
                (HttpClient)$continuation.L$10;
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                $continuation.L$6;
                (String)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                failure = $continuation.L$3$5f790d9c;
                kind = $continuation.L$2$5f790d9c;
                url = (String)$continuation.L$1;
                active = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v1 = $this$get$iv;
lbl83:
                // 2 sources

                if (!Intrinsics.areEqual((Object)(response = (HttpResponse)v1).getStatus(), (Object)HttpStatusCode.Companion.getOK())) {
                    response = "Upstream status " + response.getStatus().getValue();
                    throw new IllegalStateException(response.toString());
                }
                $continuation.L$0$5f790d9c = active;
                $continuation.L$1 = url;
                $continuation.L$2$5f790d9c = kind;
                $continuation.L$3$5f790d9c = failure;
                $continuation.L$4 = response;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10 = null;
                $continuation.L$11 = null;
                $continuation.I$0 = var5_10;
                $continuation.I$1 = var6_9;
                $continuation.I$2 = attempt;
                $continuation.label = 2;
                v2 = ReadersKt.readRawBytes((HttpResponse)response, (Continuation)$continuation);
                ** if (v2 != var17_7) goto lbl105
lbl104:
                // 1 sources

                return var17_7;
lbl105:
                // 1 sources

                ** GOTO lbl118
            }
            case 2: {
                attempt = $continuation.I$2;
                var6_9 = $continuation.I$1;
                var5_10 = $continuation.I$0;
                response = (HttpResponse)$continuation.L$4;
                failure = $continuation.L$3$5f790d9c;
                kind = $continuation.L$2$5f790d9c;
                url = (String)$continuation.L$1;
                active = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$this$get$iv);
                    v2 = $this$get$iv;
lbl118:
                    // 2 sources

                    bytes = (byte[])v2;
                    length = HttpMessagePropertiesKt.contentLength((HttpMessage)((HttpMessage)response));
                    if (!(bytes.length == 0 == false)) ** GOTO lbl-1000
                    if (length == null) ** GOTO lbl-1000
                    var21_20 = bytes.length;
                    if (length.longValue() == var21_20) lbl-1000:
                    // 2 sources

                    {
                        v3 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v3 = false;
                    }
                    if (!v3) {
                        length = "Incomplete resource";
                        throw new IllegalStateException(length.toString());
                    }
                    HlsProxyServer.validateResource(bytes, url, kind);
                    return bytes;
                }
                catch (CancellationException v4) {
                    length = v4;
                    throw v4;
                }
                catch (Exception e) {
                    failure.element = e;
                    if (attempt < 2) {
                        $continuation.L$0$5f790d9c = active;
                        $continuation.L$1 = url;
                        $continuation.L$2$5f790d9c = kind;
                        $continuation.L$3$5f790d9c = failure;
                        $continuation.L$4 = null;
                        $continuation.L$5 = null;
                        $continuation.L$6 = null;
                        $continuation.L$7 = null;
                        $continuation.L$8 = null;
                        $continuation.L$9 = null;
                        $continuation.L$10 = null;
                        $continuation.L$11 = null;
                        $continuation.I$0 = var5_10;
                        $continuation.I$1 = var6_9;
                        $continuation.I$2 = attempt;
                        $continuation.label = 3;
                        if (DelayKt.delay((long)(250L * (long)(attempt + 1)), (Continuation)$continuation) == var17_7) {
                            return var17_7;
                        }
                    }
                    ** GOTO lbl167
                }
            }
            case 3: {
                $continuation.I$2;
                var6_9 = $continuation.I$1;
                var5_10 = $continuation.I$0;
                failure = $continuation.L$3$5f790d9c;
                kind = $continuation.L$2$5f790d9c;
                url = (String)$continuation.L$1;
                active = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)var9_6);
lbl167:
                // 2 sources

                ++var6_9;
                ** GOTO lbl19
            }
        }
        v5 = (Exception)failure.element;
        throw v5 != null ? (Throwable)v5 : (Throwable)new IllegalStateException("Upstream failed");
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final byte[] readLocalResource(String url, Kind kind) {
        v0 = new Kind[3];
        var3_3 /* !! */  = v0;
        v0[0] = Kind.MEDIA;
        var3_3 /* !! */ [1] = Kind.ENCRYPTED_MEDIA;
        var3_3 /* !! */ [2] = Kind.INIT;
        if (!SetsKt.setOf((Object[])var3_3 /* !! */ ).contains((Object)kind)) {
            return null;
        }
        try {
            v1 = this.localCache;
            if (v1 == null) ** GOTO lbl-1000
            v2 = v1.read$505d7142();
            v1 = v2;
            if (v2 != null) {
                var3_3 /* !! */  = v1;
                var4_4 = v1;
                HlsProxyServer.validateResource((byte[])v1, (String)var1_1, (Kind)var2_2);
                v3 /* !! */  = var3_3 /* !! */ ;
            } else lbl-1000:
            // 2 sources

            {
                v3 /* !! */  = null;
            }
            var3_3 /* !! */  = v3 /* !! */ ;
        }
        catch (CancellationException v4) {
            var1_1 = v4;
            throw v4;
        }
        catch (Exception v5) {
            var3_3 /* !! */  = null;
        }
        return var3_3 /* !! */ ;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void validateResource(byte[] bytes, String url, Kind kind) {
        void var3_4;
        if (!(!(((Object)bytes).length == 0))) {
            url = "Empty resource";
            throw new IllegalStateException(url.toString());
        }
        String prefix = ((Object)StringsKt.trimStart((CharSequence)new String(CollectionsKt.toByteArray((Collection)ArraysKt.take((byte[])bytes, (int)128)), Charsets.UTF_8))).toString();
        if (!(!StringsKt.startsWith((String)prefix, (String)"<html", (boolean)true) && !StringsKt.startsWith((String)prefix, (String)"<!doctype", (boolean)true) && !StringsKt.startsWith((String)prefix, (String)"{\"error", (boolean)true))) {
            bytes = "Upstream error document";
            throw new IllegalStateException(bytes.toString());
        }
        if (kind == Kind.PLAYLIST && !StringsKt.startsWith$default((String)var3_4, (String)"#EXTM3U", (boolean)false, (int)2, null)) {
            bytes = "Invalid playlist";
            throw new IllegalStateException(bytes.toString());
        }
        if (kind == Kind.KEY && !(((Object)bytes).length == 16)) {
            bytes = "Invalid AES-128 key";
            throw new IllegalStateException(bytes.toString());
        }
        if (kind != Kind.MEDIA) return;
        String string2 = new URI(url).getPath();
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getPath(...)");
        if (!StringsKt.endsWith((String)string2, (String)".ts", (boolean)true)) return;
        if (bytes[0] != 71) return;
        if (((Object)bytes).length % 188 == 0) {
            void var2_3;
            Iterator iterator;
            Iterable $this$all$iv = (Iterable)RangesKt.step((IntProgression)((IntProgression)RangesKt.until((int)0, (int)((Object)bytes).length)), (int)188);
            if ($this$all$iv instanceof Collection) {
                if (((Collection)$this$all$iv).isEmpty()) return;
            }
            iterator = iterator.iterator();
            do {
                if (!iterator.hasNext()) return;
                int it = ((IntIterator)iterator).nextInt();
            } while (bytes[var2_3] == 71);
            boolean bl = false;
            if (bl) {
                return;
            }
        }
        boolean bl = false;
        if (bl) return;
        Object object = "Truncated TS";
        throw new IllegalStateException(object.toString());
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object playlist(Stream active, String url, int depth, Continuation<? super byte[]> $completion) {
        if (!($completion instanceof playlist.1)) ** GOTO lbl-1000
        var14_6 = $completion;
        if ((var14_6.label & -2147483648) != 0) {
            var14_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ HlsProxyServer this$0;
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
                    return HlsProxyServer.access$playlist(this.this$0, null, null, 0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (!(depth < 5)) {
                    var5_8 = "Cyclic/nested playlist";
                    throw new IllegalStateException(var5_8.toString());
                }
                v0 = active.getPlaylists().get(url);
                if (v0 != null) {
                    var6_10 = v0;
                    return v0;
                }
                $continuation.L$0 = active;
                $continuation.L$1 = url;
                $continuation.I$0 = depth;
                $continuation.label = 1;
                v1 = this.fetch(active, url, Kind.PLAYLIST, (Continuation<? super byte[]>)$continuation);
                if (v1 == var17_7) {
                    return var17_7;
                }
                ** GOTO lbl33
            }
            case 1: {
                depth = $continuation.I$0;
                url = (String)$continuation.L$1;
                active = (Stream)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl33:
                // 2 sources

                $result = Charsets.UTF_8;
                var5_9 = (byte[])v1;
                content = new String(var5_9, (Charset)$result);
                var9_12 = $this$map$iv = (Iterable)StringsKt.lines((CharSequence)content);
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    var7_18 = (String)item$iv$iv;
                    var8_19 = destination$iv$iv;
                    var8_19.add(StringsKt.trim((CharSequence)it).toString());
                }
                lines = (List)destination$iv$iv;
                variants = CastHlsVariants.parse(lines);
                if (variants.isEmpty()) {
                    $this$any$iv = lines;
                    if (!((Collection)$this$any$iv).isEmpty()) {
                        for (E var11_21 : $this$any$iv) {
                            var12_16 = (String)var11_21 /* !! */ ;
                            if (!Intrinsics.areEqual((Object)var12_16, (Object)"#EXT-X-ENDLIST")) continue;
                            v2 = true;
                            break;
                        }
                    } else {
                        v2 = false;
                    }
                    if (v2) {
                        $this$any$iv = lines;
                        var8_19 = active;
                        destination$iv$iv = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        item$iv$iv = $this$filterTo$iv$iv.iterator();
                        while (item$iv$iv.hasNext()) {
                            element$iv$iv /* !! */  = item$iv$iv.next();
                            var15_22 = (String)element$iv$iv /* !! */ ;
                            if (!StringsKt.startsWith$default((String)var15_22, (String)"#EXTINF:", (boolean)false, (int)2, null)) continue;
                            destination$iv$iv.add(element$iv$iv /* !! */ );
                        }
                        element$iv$iv /* !! */  = (List)destination$iv$iv;
                        $this$mapTo$iv$iv = 0L;
                        for (Object var12_16 : element$iv$iv /* !! */ ) {
                            item$iv$iv = (String)var12_16;
                            var19_25 = $this$mapTo$iv$iv;
                            v3 = StringsKt.toDoubleOrNull((String)StringsKt.substringBefore$default((String)StringsKt.substringAfter$default((String)line, (char)':', null, (int)2, null), (char)',', null, (int)2, null));
                            seconds = v3 != null ? v3 : 0.0;
                            var21_26 = Math.abs(seconds) <= 1.7976931348623157E308 != false && seconds > 0.0 ? (long)(seconds * 1000.0) : 0L;
                            $this$mapTo$iv$iv = var19_25 + var21_26;
                        }
                        var19_25 = $this$mapTo$iv$iv;
                        var8_19.setDurationMs(var19_25);
                    }
                }
                if (!(((Collection)variants).isEmpty() == false)) break;
                element$iv$iv /* !! */  = variants;
                $this$filterTo$iv$iv = element$iv$iv /* !! */ .iterator();
                while ($this$filterTo$iv$iv.hasNext()) {
                    var11_21 /* !! */  = $this$filterTo$iv$iv.next();
                    variant = (CastHlsVariants.Variant)var11_21 /* !! */ ;
                    if (variant.getLabel() == null) continue;
                    ((Map)active.getQuality()).put(HlsProxyServer.resolve(url, variant.getUri()), it);
                }
                if (!active.getFlatten() || (selected = CastHlsVariants.select$default$249f0c74(CastHlsVariants.INSTANCE, variants, 0L, 2)).getExternalAudio()) break;
                variant = HlsProxyServer.resolve(url, selected.getUri());
                ((Map)active.getAllowed()).put(variant, Kind.PLAYLIST);
                v4 = selected.getLabel();
                if (v4 != null) {
                    it = v4;
                    ((Map)active.getQuality()).put(variant, it);
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)active);
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)url);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)content);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)lines);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable(variants);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)selected);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)variant);
                $continuation.I$0 = depth;
                $continuation.label = 2;
                v5 = this.playlist(active, variant, depth + 1, (Continuation<? super byte[]>)$continuation);
                if (v5 == var17_7) {
                    return var17_7;
                }
                ** GOTO lbl132
            }
            case 2: {
                $continuation.I$0;
                (String)$continuation.L$6;
                (CastHlsVariants.Variant)$continuation.L$5;
                (List)$continuation.L$4;
                (List)$continuation.L$3;
                (String)$continuation.L$2;
                (String)$continuation.L$1;
                (Stream)$continuation.L$0;
                ResultKt.throwOnFailure((Object)content);
                v5 = content;
lbl132:
                // 2 sources

                return v5;
            }
        }
        if (((Collection)variants).isEmpty() == false && !active.getFlatten() && active.getWarmed().add(url)) {
            selected = CastHlsVariants.select$default$249f0c74(CastHlsVariants.INSTANCE, variants, 0L, 2);
            variant = HlsProxyServer.resolve(url, selected.getUri());
            ((Map)active.getAllowed()).put(variant, Kind.PLAYLIST);
            BuildersKt.launch$default((CoroutineScope)active.getScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, active, variant, (int)var3_3, null){
                private int label;
                private /* synthetic */ HlsProxyServer this$0;
                private /* synthetic */ Stream $active;
                private /* synthetic */ String $variant;
                private /* synthetic */ int $depth;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.this$0 = var1_1;
                    this.$active = var2_2;
                    this.$variant = var3_3;
                    this.$depth = $depth;
                    super(2, $completion);
                }

                /*
                 * Enabled force condition propagation
                 * Lifted jumps to return sites
                 */
                public final Object invokeSuspend(Object $result) {
                    Object object = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            this.label = 1;
                            if (HlsProxyServer.access$playlist(this.this$0, this.$active, this.$variant, this.$depth + 1, (Continuation)this) != object) return Unit.INSTANCE;
                            return object;
                        }
                        case 1: {
                            CancellationException cancellationException;
                            try {
                                ResultKt.throwOnFailure((Object)cancellationException);
                                return Unit.INSTANCE;
                            }
                            catch (CancellationException cancellationException2) {
                                cancellationException = cancellationException2;
                                throw cancellationException2;
                            }
                            catch (Exception exception) {}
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
        }
        encrypted = new Ref.BooleanRef();
        it = $this$filterTo$iv$iv = (Iterable)lines;
        destination$iv$iv = new ArrayList<E>();
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            var3_4 = (String)element$iv$iv;
            if (!(((CharSequence)var3_4).length() > 0)) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filterTo$iv$iv = CollectionsKt.joinToString$default((Iterable)((List)destination$iv$iv), (CharSequence)"\n", null, (CharSequence)"\n", (int)0, null, (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, playlist$lambda$9(kotlin.jvm.internal.Ref$BooleanRef com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer java.lang.String com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Stream java.lang.String ), (Ljava/lang/String;)Ljava/lang/CharSequence;)((Ref.BooleanRef)encrypted, (HlsProxyServer)this, (String)url, (Stream)active), (int)26, null);
        v6 = $this$filterTo$iv$iv.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getBytes(...)");
        rewritten = v6;
        if (StringsKt.contains$default((CharSequence)content, (CharSequence)"#EXT-X-ENDLIST", (boolean)false, (int)2, null)) {
            ((Map)active.getPlaylists()).put(url, rewritten);
        }
        if (variants.isEmpty() && StringsKt.contains$default((CharSequence)content, (CharSequence)"#EXT-X-ENDLIST", (boolean)false, (int)2, null) && active.getWarmed().add(url)) {
            elapsed = 0L;
            segmentDuration = 0L;
            targets = new ArrayList<E>();
            for (String line : lines) {
                if (StringsKt.startsWith$default((String)line, (String)"#EXTINF:", (boolean)false, (int)2, null)) {
                    v7 = StringsKt.toDoubleOrNull((String)StringsKt.substringBefore$default((String)StringsKt.substringAfter$default((String)line, (char)':', null, (int)2, null), (char)',', null, (int)2, null));
                    segmentDuration = (long)((v7 != null ? v7 : 0.0) * 1000.0);
                    continue;
                }
                if (!(StringsKt.isBlank((CharSequence)line) == false) || StringsKt.startsWith$default((CharSequence)line, (char)'#', (boolean)false, (int)2, null)) continue;
                if (elapsed + segmentDuration > active.getStartAt() && targets.size() < 2) {
                    ((Collection)targets).add(HlsProxyServer.resolve(url, line));
                }
                elapsed += segmentDuration;
            }
            BuildersKt.launch$default((CoroutineScope)active.getScope(), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>((List<String>)targets, this, (Stream)var1_1, null){
                private Object L$0;
                private Object L$1;
                private int label;
                private /* synthetic */ List<String> $targets;
                private /* synthetic */ HlsProxyServer this$0;
                private /* synthetic */ Stream $active;
                {
                    void var3_3;
                    void var2_2;
                    void var1_1;
                    this.$targets = var1_1;
                    this.this$0 = var2_2;
                    this.$active = var3_3;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object $result) {
                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)$result);
                            var2_3 = this.$targets.iterator();
lbl6:
                            // 3 sources

                            while (var2_3.hasNext()) {
                                target = (String)var2_3.next();
                                if (HlsProxyServer.access$getStream$p(this.this$0) != this.$active) ** GOTO lbl34
                                v0 = this.$active.getAllowed().get(target);
                                if (v0 == null) continue;
                                this.L$0 = var2_3;
                                this.L$1 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
                                this.label = 1;
                                v1 = HlsProxyServer.access$fetch(this.this$0, this.$active, target, v0, (Continuation)this);
                                ** if (v1 != var3_2) goto lbl18
lbl17:
                                // 1 sources

                                return var3_2;
lbl18:
                                // 1 sources

                                ** GOTO lbl27
                            }
                            ** GOTO lbl34
                        }
                        case 1: {
                            (String)this.L$1;
                            var2_3 = (Iterator)this.L$0;
                            try {
                                ResultKt.throwOnFailure((Object)var1_1);
                                v1 = var1_1;
lbl27:
                                // 2 sources

                                (byte[])v1;
                                ** GOTO lbl6
                            }
                            catch (CancellationException v2) {
                                var1_1 = v2;
                                throw v2;
                            }
                            catch (Exception v3) {}
lbl34:
                            // 3 sources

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
        }
        return rewritten;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object playlist$default$539cc487$87bbb83(HlsProxyServer hlsProxyServer, Stream stream, String string2, int n, ContinuationImpl continuationImpl, int n2) {
        return hlsProxyServer.playlist(stream, string2, 0, (Continuation<? super byte[]>)continuationImpl);
    }

    private static Kind classify(String url) {
        String string2;
        String string3 = new URI(string2).getPath();
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"getPath(...)");
        if (StringsKt.endsWith((String)string3, (String)".m3u8", (boolean)true)) {
            return Kind.PLAYLIST;
        }
        return Kind.MEDIA;
    }

    /*
     * WARNING - void declaration
     */
    private static String resolve(String parent, String relative) {
        void var1_1;
        block6: {
            Object object;
            Object object2;
            Object object3;
            block8: {
                block7: {
                    String string2;
                    String string3;
                    Object child = new URI(parent).resolve(relative);
                    Object[] objectArray = new String[2];
                    Object object4 = objectArray;
                    objectArray[0] = "http";
                    object4[1] = "https";
                    Iterable iterable = CollectionsKt.listOf((Object[])object4);
                    String string4 = ((URI)child).getScheme();
                    if (string4 != null) {
                        String string5 = string4.toLowerCase(Locale.ROOT);
                        string3 = string5;
                        Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"toLowerCase(...)");
                    } else {
                        string3 = null;
                    }
                    if (!CollectionsKt.contains((Iterable)iterable, (Object)string3)) {
                        parent = "Failed requirement.";
                        throw new IllegalArgumentException(parent.toString());
                    }
                    if (((URI)child).getRawQuery() != null || new URI(parent).getRawQuery() == null) break block6;
                    String string6 = ((URI)child).toASCIIString();
                    Intrinsics.checkNotNullExpressionValue((Object)string6, (String)"toASCIIString(...)");
                    object3 = StringsKt.substringBefore$default((String)string6, (char)'#', null, (int)2, null);
                    object2 = new URI(parent).getRawQuery();
                    object = ((URI)child).getRawFragment();
                    if (object == null) break block7;
                    parent = object;
                    object4 = object2;
                    child = object3;
                    string2 = "#" + (String)string2;
                    object3 = child;
                    object2 = object4;
                    object = string2;
                    if (object != null) break block8;
                }
                object = "";
            }
            return (String)object3 + "?" + (String)object2 + (String)object;
        }
        String string7 = var1_1.toASCIIString();
        Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toASCIIString(...)");
        return string7;
    }

    /*
     * WARNING - void declaration
     */
    private final String localUrl(Stream active, String url, Kind kind) {
        void var2_2;
        void var1_1;
        void var3_3;
        int n;
        int n2 = n = this.boundPort;
        if (!(n > 0)) {
            active = "Cast relay is not listening";
            throw new IllegalStateException(active.toString());
        }
        int port = n;
        String endpoint = var3_3 == Kind.PLAYLIST ? "playlist.m3u8" : "segment.ts";
        return "http://" + ((Stream)active).getHost() + ":" + port + "/" + endpoint + "?stream=" + var1_1.getToken() + "&url=" + URLEncoder.encode((String)var2_2, "UTF-8");
    }

    /*
     * Unable to fully structure code
     */
    private static ContentType mime(String url, Kind kind) {
        block0 : switch (WhenMappings.$EnumSwitchMapping$0[var1_1.ordinal()]) {
            case 1: {
                v0 = "application/vnd.apple.mpegurl";
                break;
            }
            case 2: {
                v0 = "application/octet-stream";
                break;
            }
            case 3: {
                v0 = "video/mp4";
                break;
            }
            case 4: 
            case 5: {
                v1 = new URI(var0).getPath();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getPath(...)");
                v2 = StringsKt.substringAfterLast$default((String)v1, (char)'.', null, (int)2, null).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"toLowerCase(...)");
                var0 = v2;
                switch (v2.hashCode()) {
                    case 108273: {
                        if (var0.equals("mp4")) break;
                        ** break;
                    }
                    case 108272: {
                        if (!var0.equals("mp3")) {
                            ** break;
                        }
                        ** GOTO lbl41
                    }
                    case 96323: {
                        if (!var0.equals("aac")) {
                            ** break;
                        }
                        ** GOTO lbl39
                    }
                    case 117110: {
                        if (!var0.equals("vtt")) {
                            ** break;
                        }
                        ** GOTO lbl43
                    }
                    case 106476: {
                        if (!var0.equals("m4s")) ** break;
                        v0 = "video/iso.segment";
                        break block0;
                    }
                }
                v0 = "video/mp4";
                break;
lbl39:
                // 1 sources

                v0 = "audio/aac";
                break;
lbl41:
                // 1 sources

                v0 = "audio/mpeg";
                break;
lbl43:
                // 1 sources

                v0 = "text/vtt";
                break;
lbl45:
                // 6 sources

                v0 = "video/MP2T";
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return ContentType.Companion.parse(v0);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object respondBytes(ApplicationCall call, byte[] bytes, ContentType type, boolean head, long length, Continuation<? super Unit> $completion) {
        block27: {
            if (!($completion instanceof respondBytes.1)) ** GOTO lbl-1000
            var22_7 = $completion;
            if ((var22_7.label & -2147483648) != 0) {
                var22_7.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    boolean Z$0;
                    long J$0;
                    long J$1;
                    long J$2;
                    /* synthetic */ Object result;
                    private /* synthetic */ HlsProxyServer this$0;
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
                        return HlsProxyServer.access$respondBytes(this.this$0, null, null, null, false, 0L, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var23_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = raw = head != false ? null : call.getRequest().getHeaders().get("Range");
                    if (v0 != null) {
                        it = v0;
                        v1 = new Regex("bytes=(\\d*)-(\\d*)").matchEntire((CharSequence)StringsKt.trim((CharSequence)it).toString());
                    } else {
                        v1 = null;
                    }
                    range = v1;
                    start = 0L;
                    end = length - 1L;
                    if (raw == null) break;
                    v2 = range;
                    if ((v2 != null && (v2 = v2.getGroupValues()) != null ? (String)v2.get(1) : (v3 = null)) == null) {
                        v3 = first = "";
                    }
                    if (((v4 = range) != null && (v4 = v4.getGroupValues()) != null ? (String)v4.get(2) : (v5 = null)) == null) {
                        v5 = last = "";
                    }
                    if (((CharSequence)first).length() == 0) {
                        v6 = StringsKt.toLongOrNull((String)last);
                        suffix = v6 != null ? v6 : 0L;
                        start = suffix > 0L ? RangesKt.coerceAtLeast((long)(length - suffix), (long)0L) : length;
                    } else {
                        v7 = StringsKt.toLongOrNull((String)first);
                        start = v7 != null ? v7 : length;
                        if (((CharSequence)last).length() == 0) {
                            v8 = end;
                        } else {
                            v9 = StringsKt.toLongOrNull((String)last);
                            v8 = end = v9 != null ? RangesKt.coerceAtMost((long)v9, (long)end) : -1L;
                        }
                    }
                    if (range != null && start < length && end >= start) break;
                    suffix = call;
                    var18_22 = message$iv = new OutgoingContent.NoContent(this, length, call){
                        private final HttpStatusCode status;
                        private final Headers headers;
                        {
                            void var2_2;
                            void var1_1;
                            this.status = HttpStatusCode.Companion.getRequestedRangeNotSatisfiable();
                            this.headers = HlsProxyServer.access$relayHeaders((HlsProxyServer)var1_1, "bytes */" + (long)var2_2, $call.getRequest().getHeaders().get("Origin"));
                        }

                        public final HttpStatusCode getStatus() {
                            return this.status;
                        }

                        public final Headers getHeaders() {
                            return this.headers;
                        }
                    };
                    var19_26 = $this$respond$iv;
                    var15_29 = Reflection.getOrCreateKotlinClass(respondBytes.2.class);
                    try {
                        var20_33 = Reflection.typeOf(respondBytes.2.class);
                    }
                    catch (Throwable v10) {
                        var20_33 = null;
                    }
                    var21_36 = var20_33;
                    var21_36 = new TypeInfo(var15_29, false, var21_36);
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)call);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)bytes);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)type);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)raw);
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)range);
                    $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)first);
                    $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)last);
                    $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$respond$iv);
                    $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)message$iv);
                    $continuation.Z$0 = head;
                    $continuation.J$0 = length;
                    $continuation.J$1 = start;
                    $continuation.J$2 = end;
                    $continuation.label = 1;
                    if (var19_26.respond((Object)var18_22, (TypeInfo)var21_36, (Continuation)$continuation) == var23_8) {
                        return var23_8;
                    }
                    ** GOTO lbl96
                }
                case 1: {
                    $continuation.J$2;
                    $continuation.J$1;
                    $continuation.J$0;
                    $continuation.Z$0;
                    $continuation.L$8;
                    (ApplicationCall)$continuation.L$7;
                    (String)$continuation.L$6;
                    (String)$continuation.L$5;
                    (MatchResult)$continuation.L$4;
                    (String)$continuation.L$3;
                    (ContentType)$continuation.L$2;
                    (byte[])$continuation.L$1;
                    (ApplicationCall)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)raw);
lbl96:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            responseStatus = raw == null ? HttpStatusCode.Companion.getOK() : HttpStatusCode.Companion.getPartialContent();
            v11 = rangeHeader = raw == null ? null : "bytes " + start + "-" + end + "/" + length;
            if (!head) break block27;
            $this$respond$iv = call;
            var18_23 = message$iv = new OutgoingContent.NoContent(length, type, this, call){
                private final long contentLength;
                private final ContentType contentType;
                private final HttpStatusCode status;
                private final Headers headers;
                {
                    void var3_2;
                    void var1_1;
                    this.contentLength = var1_1;
                    this.contentType = var3_2;
                    this.status = HttpStatusCode.Companion.getOK();
                    this.headers = HlsProxyServer.relayHeaders$default$57082319($receiver, null, $call.getRequest().getHeaders().get("Origin"), 1);
                }

                public final Long getContentLength() {
                    return this.contentLength;
                }

                public final ContentType getContentType() {
                    return this.contentType;
                }

                public final HttpStatusCode getStatus() {
                    return this.status;
                }

                public final Headers getHeaders() {
                    return this.headers;
                }
            };
            var19_27 = $this$respond$iv;
            var15_30 = Reflection.getOrCreateKotlinClass(respondBytes.3.class);
            try {
                var20_34 = Reflection.typeOf(respondBytes.3.class);
            }
            catch (Throwable v12) {
                var20_34 = null;
            }
            var21_37 = var20_34;
            var21_37 = new TypeInfo(var15_30, false, var21_37);
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)call);
            $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)bytes);
            $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)type);
            $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)raw);
            $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)range);
            $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)responseStatus);
            $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)rangeHeader);
            $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$respond$iv);
            $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)message$iv);
            $continuation.Z$0 = head;
            $continuation.J$0 = length;
            $continuation.J$1 = start;
            $continuation.J$2 = end;
            $continuation.label = 2;
            if (var19_27.respond((Object)var18_23, (TypeInfo)var21_37, (Continuation)$continuation) == var23_8) {
                return var23_8;
            }
            ** GOTO lbl156
            {
                case 2: {
                    $continuation.J$2;
                    $continuation.J$1;
                    $continuation.J$0;
                    $continuation.Z$0;
                    $continuation.L$8;
                    (ApplicationCall)$continuation.L$7;
                    (String)$continuation.L$6;
                    (HttpStatusCode)$continuation.L$5;
                    (MatchResult)$continuation.L$4;
                    (String)$continuation.L$3;
                    (ContentType)$continuation.L$2;
                    (byte[])$continuation.L$1;
                    (ApplicationCall)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)raw);
lbl156:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
        }
        if (raw == null) {
            v13 = bytes;
        } else {
            message$iv /* !! */  = bytes;
            var15_31 = (int)start;
            var18_24 = (int)end + 1;
            v13 = ArraysKt.copyOfRange((byte[])message$iv /* !! */ , (int)var15_31, (int)var18_24);
        }
        result = v13;
        message$iv /* !! */  = (byte[])call;
        var19_28 = message$iv = new OutgoingContent.ByteArrayContent(result, type, responseStatus, this, rangeHeader, call){
            private final long contentLength;
            private final ContentType contentType;
            private final HttpStatusCode status;
            private final Headers headers;
            private /* synthetic */ byte[] $result;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$result = $result;
                this.contentLength = ((void)var1_1).length;
                this.contentType = var2_2;
                this.status = var3_3;
                this.headers = HlsProxyServer.access$relayHeaders($receiver, $rangeHeader, $call.getRequest().getHeaders().get("Origin"));
            }

            public final Long getContentLength() {
                return this.contentLength;
            }

            public final ContentType getContentType() {
                return this.contentType;
            }

            public final HttpStatusCode getStatus() {
                return this.status;
            }

            public final Headers getHeaders() {
                return this.headers;
            }

            public final byte[] bytes() {
                return this.$result;
            }
        };
        var18_25 = $this$respond$iv;
        var20_35 = Reflection.getOrCreateKotlinClass(respondBytes.4.class);
        try {
            var21_38 = Reflection.typeOf(respondBytes.4.class);
        }
        catch (Throwable v14) {
            var21_38 = null;
        }
        v15 = var20_35;
        var20_35 = var21_38;
        var21_38 = v15;
        var20_35 = new TypeInfo((KClass)var21_38, false, (KType)var20_35);
        $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)var1_1);
        $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
        $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
        $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)raw);
        $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)range);
        $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)responseStatus);
        $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)rangeHeader);
        $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)result);
        $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$respond$iv);
        $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)message$iv);
        $continuation.Z$0 = head;
        $continuation.J$0 = length;
        $continuation.J$1 = start;
        $continuation.J$2 = end;
        $continuation.label = 3;
        if (var18_25.respond((Object)var19_28, (TypeInfo)var20_35, (Continuation)$continuation) == var23_8) {
            return var23_8;
        }
        ** GOTO lbl227
        {
            case 3: {
                $continuation.J$2;
                $continuation.J$1;
                $continuation.J$0;
                $continuation.Z$0;
                $continuation.L$9;
                (ApplicationCall)$continuation.L$8;
                (byte[])$continuation.L$7;
                (String)$continuation.L$6;
                (HttpStatusCode)$continuation.L$5;
                (MatchResult)$continuation.L$4;
                (String)$continuation.L$3;
                (ContentType)$continuation.L$2;
                (byte[])$continuation.L$1;
                (ApplicationCall)$continuation.L$0;
                ResultKt.throwOnFailure((Object)var7_6);
lbl227:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object respondBytes$default$14ba4251$1fa5b5de(HlsProxyServer hlsProxyServer, ApplicationCall applicationCall, byte[] byArray, ContentType contentType, boolean bl, long l, serve.1 var7_6, int n) {
        l = byArray.length;
        return hlsProxyServer.respondBytes(applicationCall, byArray, contentType, bl, l, (Continuation<? super Unit>)var7_6);
    }

    /*
     * WARNING - void declaration
     */
    private static Headers relayHeaders(String range, String origin) {
        Object object;
        String string2;
        HeadersBuilder headersBuilder;
        HeadersBuilder $this$relayHeaders_u24lambda_u240;
        HeadersBuilder headersBuilder2;
        block5: {
            block4: {
                void it;
                void var1_1;
                $this$relayHeaders_u24lambda_u240 = headersBuilder2 = new HeadersBuilder(0, 1, null);
                headersBuilder2.append("Accept-Ranges", "bytes");
                headersBuilder = $this$relayHeaders_u24lambda_u240;
                string2 = "Access-Control-Allow-Origin";
                object = var1_1;
                if (object == null) break block4;
                var1_1 = object;
                void var4_4 = object;
                String string3 = string2;
                HeadersBuilder headersBuilder3 = headersBuilder;
                boolean bl = it.length() <= 512 && (StringsKt.startsWith$default((String)it, (String)"https://", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)it, (String)"http://", (boolean)false, (int)2, null)) && !StringsKt.contains$default((CharSequence)((CharSequence)it), (char)'\r', (boolean)false, (int)2, null) && !StringsKt.contains$default((CharSequence)((CharSequence)it), (char)'\n', (boolean)false, (int)2, null);
                headersBuilder = headersBuilder3;
                string2 = string3;
                object = bl ? var1_1 : null;
                if (object != null) break block5;
            }
            object = "*";
        }
        headersBuilder.append(string2, object);
        $this$relayHeaders_u24lambda_u240.append("Vary", "Origin");
        $this$relayHeaders_u24lambda_u240.append("Access-Control-Allow-Methods", "GET, HEAD, OPTIONS");
        $this$relayHeaders_u24lambda_u240.append("Access-Control-Allow-Headers", "Range, Content-Type, Accept, Accept-Encoding");
        $this$relayHeaders_u24lambda_u240.append("Access-Control-Expose-Headers", "Content-Length, Content-Range, Accept-Ranges");
        $this$relayHeaders_u24lambda_u240.append("transferMode.dlna.org", "Streaming");
        $this$relayHeaders_u24lambda_u240.append("contentFeatures.dlna.org", "DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000");
        if (range != null) {
            String string4;
            void var3_3;
            var3_3.append("Content-Range", string4);
        }
        return headersBuilder2.build();
    }

    static /* synthetic */ Headers relayHeaders$default$57082319(HlsProxyServer hlsProxyServer, String string2, String string3, int n) {
        return HlsProxyServer.relayHeaders(null, string3);
    }

    /*
     * WARNING - void declaration
     */
    private static void resourceHeaders(HttpRequestBuilder $this$resourceHeaders, Stream active, String url, Kind kind) {
        void var1_1;
        HttpRequestBuilder httpRequestBuilder;
        void var3_3;
        void var2_2;
        Map<String, String> policy = StreamingRequestPolicy.INSTANCE.playbackResourceHeaders((String)var2_2, kind == Kind.KEY ? StreamingResourceKind.ENCRYPTION_KEY : (var3_3 == Kind.PLAYLIST ? StreamingResourceKind.QUALITY_PLAYLIST : StreamingResourceKind.SEGMENT), active.getHeaders(), StreamingClientProfile.MOBILE);
        HttpRequestKt.headers((HttpMessageBuilder)((HttpMessageBuilder)httpRequestBuilder), arg_0 -> HlsProxyServer.resourceHeaders$lambda$0((Map)var1_1, arg_0));
    }

    private static final Throwable start$lambda$3(Throwable it) {
        Throwable throwable;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return throwable.getCause();
    }

    /*
     * WARNING - void declaration
     */
    private static final CharSequence playlist$lambda$9$0(HlsProxyServer this$0, String $url, String $line, Stream $active, MatchResult match) {
        void var2_2;
        void var1_1;
        void var3_3;
        HlsProxyServer hlsProxyServer;
        Intrinsics.checkNotNullParameter((Object)match, (String)"match");
        String target = HlsProxyServer.resolve($url, (String)match.getGroupValues().get(1));
        Kind kind = StringsKt.startsWith$default((String)$line, (String)"#EXT-X-KEY", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)$line, (String)"#EXT-X-SESSION-KEY", (boolean)false, (int)2, null) ? Kind.KEY : (StringsKt.startsWith$default((String)$line, (String)"#EXT-X-MAP", (boolean)false, (int)2, null) ? Kind.INIT : HlsProxyServer.classify(target));
        ((Map)$active.getAllowed()).put(target, kind);
        return "URI=\"" + hlsProxyServer.localUrl((Stream)var3_3, (String)var1_1, (Kind)var2_2) + "\"";
    }

    /*
     * WARNING - void declaration
     */
    private static final CharSequence playlist$lambda$9(Ref.BooleanRef $encrypted, HlsProxyServer this$0, String $url, Stream $active, String line) {
        Object object;
        void var3_3;
        void var1_1;
        String target;
        block2: {
            void var2_2;
            Intrinsics.checkNotNullParameter((Object)line, (String)"line");
            if (StringsKt.startsWith$default((CharSequence)line, (char)'#', (boolean)false, (int)2, null)) {
                if (StringsKt.startsWith$default((String)line, (String)"#EXT-X-KEY", (boolean)false, (int)2, null)) {
                    $encrypted.element = !StringsKt.contains$default((CharSequence)line, (CharSequence)"METHOD=NONE", (boolean)false, (int)2, null);
                }
                return new Regex("URI=\"([^\"]+)\"").replace((CharSequence)line, arg_0 -> HlsProxyServer.playlist$lambda$9$0(this$0, $url, line, $active, arg_0));
            }
            target = HlsProxyServer.resolve($url, line);
            Object kind = HlsProxyServer.classify(target) == Kind.MEDIA && $encrypted.element ? Kind.ENCRYPTED_MEDIA : HlsProxyServer.classify(target);
            ((Map)$active.getAllowed()).put(target, kind);
            String string2 = $active.getQuality().get($url);
            if (string2 == null) break block2;
            String it = string2;
            ((Map)$active.getQuality()).put(target, var2_2);
        }
        return super.localUrl((Stream)var3_3, target, (Kind)((Object)object));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit resourceHeaders$lambda$0(Map $policy, HeadersBuilder $this$headers) {
        Iterator iterator;
        Map $this$filterKeys$iv2;
        Intrinsics.checkNotNullParameter((Object)$this$headers, (String)"$this$headers");
        $this$filterKeys$iv2 = $this$filterKeys$iv2;
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry : $this$filterKeys$iv2.entrySet()) {
            String it = (String)entry.getKey();
            Object[] objectArray = new String[5];
            Object[] objectArray2 = objectArray;
            objectArray[0] = "host";
            objectArray2[1] = "connection";
            objectArray2[2] = "accept-encoding";
            objectArray2[3] = "content-length";
            objectArray2[4] = "range";
            Set set = SetsKt.setOf((Object[])objectArray2);
            String string2 = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
            if (!(!set.contains(string2))) continue;
            result$iv.put(entry.getKey(), entry.getValue());
        }
        $this$filterKeys$iv2 = (Map)((Object)iterator);
        iterator = $this$filterKeys$iv2.entrySet().iterator();
        while (iterator.hasNext()) {
            void var0_6;
            Map.Entry entry = $this$filterKeys$iv2 = iterator.next();
            String k = (String)$this$filterKeys$iv2.getKey();
            String v = (String)entry.getValue();
            $this$headers.append((String)var0_6, v);
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$serve(HlsProxyServer $this, ApplicationCall call, boolean head, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.serve((ApplicationCall)var1_1, (boolean)var2_2, (Continuation<? super Unit>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$fetch(HlsProxyServer $this, Stream active, String url, Kind kind, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.fetch((Stream)var1_1, (String)var2_2, (Kind)var3_3, (Continuation<? super byte[]>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$fetchUpstream(HlsProxyServer $this, Stream active, String url, Kind kind, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.fetchUpstream((Stream)var1_1, (String)var2_2, (Kind)var3_3, (Continuation<? super byte[]>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$playlist(HlsProxyServer $this, Stream active, String url, int depth, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.playlist((Stream)var1_1, (String)var2_2, (int)var3_3, (Continuation<? super byte[]>)$completion);
    }

    public static final /* synthetic */ Stream access$getStream$p(HlsProxyServer $this) {
        return $this.stream;
    }

    public static final /* synthetic */ Object access$respondBytes(HlsProxyServer $this, ApplicationCall call, byte[] bytes, ContentType type, boolean head, long length, Continuation $completion) {
        return $this.respondBytes(null, null, null, false, 0L, (Continuation<? super Unit>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Headers access$relayHeaders(HlsProxyServer $this, String range, String origin) {
        void var2_2;
        return HlsProxyServer.relayHeaders(range, (String)var2_2);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "PLAYLIST", "MEDIA", "ENCRYPTED_MEDIA", "KEY", "INIT", "KawaiiAnimesKMP:composeApp"})
    private static final class Kind
    extends Enum<Kind> {
        public static final /* enum */ Kind PLAYLIST = new Kind();
        public static final /* enum */ Kind MEDIA = new Kind();
        public static final /* enum */ Kind ENCRYPTED_MEDIA = new Kind();
        public static final /* enum */ Kind KEY = new Kind();
        public static final /* enum */ Kind INIT = new Kind();
        private static final /* synthetic */ Kind[] $VALUES;
        private static final /* synthetic */ EnumEntries $ENTRIES;

        /*
         * WARNING - void declaration
         */
        private Kind() {
            void var2_2;
            void var1_1;
        }

        public static Kind[] values() {
            return (Kind[])$VALUES.clone();
        }

        public static Kind valueOf(String value) {
            String string2;
            return Enum.valueOf(Kind.class, string2);
        }

        private static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Kind[] $values() {
            Kind[] kindArray = new Kind[5];
            Kind[] kindArray2 = kindArray;
            kindArray[0] = PLAYLIST;
            kindArray2[1] = MEDIA;
            kindArray2[2] = ENCRYPTED_MEDIA;
            kindArray2[3] = KEY;
            kindArray2[4] = INIT;
            return kindArray2;
        }

        static {
            Kind[] kindArray = new Kind[5];
            Kind[] kindArray2 = kindArray;
            kindArray[0] = PLAYLIST;
            kindArray2[1] = MEDIA;
            kindArray2[2] = ENCRYPTED_MEDIA;
            kindArray2[3] = KEY;
            kindArray2[4] = INIT;
            $VALUES = kindArray2;
            $ENTRIES = EnumEntriesKt.enumEntries((Enum[])kindArray2);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0004\b\u000b\u0010\fJ\u0010\u00104\u001a\u0004\u0018\u00010%2\u0006\u0010\u0002\u001a\u00020\u0003J\u0016\u00105\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00107\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\nX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R#\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030#\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010'RQ\u0010*\u001aB\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n ,*\u0004\u0018\u00010\b0\b ,* \u0012\f\u0012\n ,*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n ,*\u0004\u0018\u00010\b0\b\u0018\u00010+0+\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R*\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%00j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%`1X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0011\u00108\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\u000eR\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0#\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u001d\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%0#\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010'\u00a8\u0006?"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;", "", "url", "", "headers", "", "host", "flatten", "", "startAt", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZJ)V", "getUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getHost", "getFlatten", "()Z", "getStartAt", "()J", "durationMs", "getDurationMs", "setDurationMs", "(J)V", "receiverRequests", "Ljava/util/concurrent/atomic/AtomicInteger;", "getReceiverRequests", "()Ljava/util/concurrent/atomic/AtomicInteger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "inFlight", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/Deferred;", "", "getInFlight", "()Ljava/util/concurrent/ConcurrentHashMap;", "quality", "getQuality", "warmed", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "getWarmed", "()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "cache", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "cachedBytes", "", "cached", "retain", "", "bytes", "token", "getToken", "allowed", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "getAllowed", "playlists", "getPlaylists", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension(value={"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
    private static final class Stream {
        private final String url;
        private final Map<String, String> headers;
        private final String host;
        private final boolean flatten;
        private final long startAt;
        private volatile long durationMs;
        private final AtomicInteger receiverRequests;
        private final CoroutineScope scope;
        private final ConcurrentHashMap<String, Deferred<byte[]>> inFlight;
        private final ConcurrentHashMap<String, String> quality;
        private final ConcurrentHashMap.KeySetView<String, Boolean> warmed;
        private final LinkedHashMap<String, byte[]> cache;
        private int cachedBytes;
        private final String token;
        private final ConcurrentHashMap<String, Kind> allowed;
        private final ConcurrentHashMap<String, byte[]> playlists;

        /*
         * WARNING - void declaration
         */
        public Stream(String url, Map<String, String> headers, String host, boolean flatten, long startAt) {
            void var2_2;
            Stream stream;
            ConcurrentHashMap concurrentHashMap;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            Intrinsics.checkNotNullParameter((Object)host, (String)"host");
            this.url = concurrentHashMap;
            this.headers = headers;
            this.host = stream;
            this.flatten = flatten;
            this.startAt = startAt;
            this.receiverRequests = new AtomicInteger();
            this.scope = CoroutineScopeKt.CoroutineScope((CoroutineContext)SupervisorKt.SupervisorJob$default(null, (int)1, null).plus((CoroutineContext)Dispatchers.getIO()));
            this.inFlight = new ConcurrentHashMap();
            this.quality = new ConcurrentHashMap();
            this.warmed = ConcurrentHashMap.newKeySet();
            this.cache = new LinkedHashMap(16, 0.75f, true);
            String string2 = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toString(...)");
            this.token = string2;
            ConcurrentHashMap $this$allowed_u24lambda_u240 = concurrentHashMap = new ConcurrentHashMap();
            stream = this;
            var2_2.put(this.url, Kind.PLAYLIST);
            stream.allowed = concurrentHashMap;
            this.playlists = new ConcurrentHashMap();
        }

        public final String getUrl() {
            return this.url;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final String getHost() {
            return this.host;
        }

        public final boolean getFlatten() {
            return this.flatten;
        }

        public final long getStartAt() {
            return this.startAt;
        }

        public final long getDurationMs() {
            return this.durationMs;
        }

        /*
         * WARNING - void declaration
         */
        public final void setDurationMs(long l) {
            void var1_1;
            this.durationMs = var1_1;
        }

        public final AtomicInteger getReceiverRequests() {
            return this.receiverRequests;
        }

        public final CoroutineScope getScope() {
            return this.scope;
        }

        public final ConcurrentHashMap<String, Deferred<byte[]>> getInFlight() {
            return this.inFlight;
        }

        public final ConcurrentHashMap<String, String> getQuality() {
            return this.quality;
        }

        public final ConcurrentHashMap.KeySetView<String, Boolean> getWarmed() {
            return this.warmed;
        }

        /*
         * WARNING - void declaration
         */
        public final synchronized byte[] cached(String url) {
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            return this.cache.get(var1_1);
        }

        /*
         * WARNING - void declaration
         */
        public final synchronized void retain(String url, byte[] bytes) {
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            Intrinsics.checkNotNullParameter((Object)bytes, (String)"bytes");
            if (bytes.length > 0x400000) {
                return;
            }
            byte[] byArray = this.cache.put(url, bytes);
            if (byArray != null) {
                byte[] it = byArray;
                this.cachedBytes -= it.length;
            }
            this.cachedBytes += bytes.length;
            while (this.cachedBytes > 0xC00000 || this.cache.size() > 16) {
                void var1_1;
                void var2_2;
                Iterator<Map.Entry<String, byte[]>> first = this.cache.entrySet().iterator();
                Intrinsics.checkNotNullExpressionValue(first.next(), (String)"next(...)");
                this.cachedBytes -= ((byte[])var2_2.getValue()).length;
                var1_1.remove();
            }
        }

        public final String getToken() {
            return this.token;
        }

        public final ConcurrentHashMap<String, Kind> getAllowed() {
            return this.allowed;
        }

        public final ConcurrentHashMap<String, byte[]> getPlaylists() {
            return this.playlists;
        }
    }

    @Metadata(mv={2, 4, 0}, k=3, xi=1328)
    public static final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[Kind.values().length];
            try {
                nArray[Kind.PLAYLIST.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Kind.KEY.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Kind.INIT.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Kind.MEDIA.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            try {
                nArray[Kind.ENCRYPTED_MEDIA.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {}
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

