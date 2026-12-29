package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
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
import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.Routing;
import io.ktor.server.routing.RoutingBuilderKt;
import io.ktor.server.routing.RoutingRootKt;
import io.ktor.util.StringValuesBuilderImpl;
import io.ktor.util.reflect.TypeInfo;
import java.io.IOException;
import java.net.URI;
import java.net.URLEncoder;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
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

/* JADX INFO: compiled from: HlsProxyServer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0002\\]B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ>\u0010+\u001a\u00020\t2\u0006\u0010,\u001a\u00020\b2\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0.2\u0006\u0010/\u001a\u00020\b2\b\b\u0002\u00100\u001a\u00020\u001f2\b\b\u0002\u00101\u001a\u00020#J\u0006\u00102\u001a\u00020\bJ\u000e\u00103\u001a\u00020#H\u0086@¢\u0006\u0002\u00104J\u0006\u00105\u001a\u00020\tJ\u0006\u00106\u001a\u00020\tJ\u0006\u00107\u001a\u00020\tJ\u001e\u00108\u001a\u00020\t2\u0006\u00109\u001a\u00020:2\u0006\u0010;\u001a\u00020#H\u0082@¢\u0006\u0002\u0010<J&\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0082@¢\u0006\u0002\u0010CJ&\u0010D\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0082@¢\u0006\u0002\u0010CJ\u001a\u0010E\u001a\u0004\u0018\u00010>2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J \u0010F\u001a\u00020\t2\u0006\u0010G\u001a\u00020>2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J(\u0010H\u001a\u00020>2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\b\b\u0002\u0010I\u001a\u00020\u0003H\u0082@¢\u0006\u0002\u0010JJ\u0010\u0010K\u001a\u00020B2\u0006\u0010@\u001a\u00020\bH\u0002J\u0018\u0010L\u001a\u00020\b2\u0006\u0010M\u001a\u00020\b2\u0006\u0010N\u001a\u00020\bH\u0002J \u0010O\u001a\u00020\b2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J\u0018\u0010P\u001a\u00020Q2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002J8\u0010R\u001a\u00020\t2\u0006\u00109\u001a\u00020:2\u0006\u0010G\u001a\u00020>2\u0006\u0010S\u001a\u00020Q2\u0006\u0010;\u001a\u00020#2\b\b\u0002\u0010T\u001a\u00020\u001fH\u0082@¢\u0006\u0002\u0010UJ \u0010V\u001a\u00020W2\n\b\u0002\u0010X\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010Y\u001a\u0004\u0018\u00010\bH\u0002J$\u0010Z\u001a\u00020\t*\u00020[2\u0006\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020\b2\u0006\u0010A\u001a\u00020BH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R(\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b$\u0010%R\u0018\u0010&\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010*\u001a\u00020#8F¢\u0006\u0006\u001a\u0004\b*\u0010%Ê\u0001\f\b_\u0012\b\b`\u0012\u0004\b\u0003\u0010\u0000¨\u0006^"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer;", "", "port", "", "httpClient", "Lio/ktor/client/HttpClient;", "onDiagnostic", "Lkotlin/Function1;", "", "", "localCache", "Lcom/darkdeveloper/kawaiianimes/data/cast/LocalResourceCache;", "<init>", "(ILio/ktor/client/HttpClient;Lkotlin/jvm/functions/Function1;Lcom/darkdeveloper/kawaiianimes/data/cast/LocalResourceCache;)V", "getOnDiagnostic", "()Lkotlin/jvm/functions/Function1;", "setOnDiagnostic", "(Lkotlin/jvm/functions/Function1;)V", "requestedPort", "boundPort", "getPort", "()I", "_quality", "Lkotlinx/coroutines/flow/MutableStateFlow;", "quality", "Lkotlinx/coroutines/flow/StateFlow;", "getQuality", "()Lkotlinx/coroutines/flow/StateFlow;", "stream", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;", "durationMs", "", "getDurationMs", "()J", "hasReceiverRequests", "", "getHasReceiverRequests", "()Z", "server", "Lio/ktor/server/engine/EmbeddedServer;", "engineScope", "Lkotlinx/coroutines/CoroutineScope;", "isAlive", "configureStream", "streamUrl", "headers", "", "ip", "positionMs", "flattenMaster", "playlistUrl", "prefetchM3u8", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelActiveStream", "start", "stop", "serve", "call", "Lio/ktor/server/application/ApplicationCall;", "head", "(Lio/ktor/server/application/ApplicationCall;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetch", "", "active", "url", "kind", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUpstream", "readLocalResource", "validateResource", "bytes", "playlist", "depth", "(Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "classify", "resolve", "parent", "relative", "localUrl", "mime", "Lio/ktor/http/ContentType;", "respondBytes", "type", "length", "(Lio/ktor/server/application/ApplicationCall;[BLio/ktor/http/ContentType;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "relayHeaders", "Lio/ktor/http/Headers;", "range", "origin", "resourceHeaders", "Lio/ktor/client/request/HttpRequestBuilder;", "Kind", "Stream", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n+ 4 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 5 ApplicationResponseFunctions.kt\nio/ktor/server/response/ApplicationResponseFunctionsKt\n+ 6 Type.kt\nio/ktor/util/reflect/TypeKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 Headers.kt\nio/ktor/http/Headers$Companion\n+ 10 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 11 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,420:1\n1#2:421\n56#3,4:422\n184#4,2:426\n48#5,2:428\n25#5:430\n26#5:444\n50#5:445\n48#5,2:446\n25#5:448\n26#5:462\n50#5:463\n25#5:464\n26#5:478\n25#5:490\n26#5:504\n25#5:505\n26#5:519\n48#5,2:520\n25#5:522\n26#5:536\n50#5:537\n48#5,2:538\n25#5:540\n26#5:554\n50#5:555\n25#5:582\n26#5:596\n25#5:597\n26#5:611\n25#5:612\n26#5:626\n97#6,4:431\n119#6,8:435\n101#6:443\n97#6,4:449\n119#6,8:453\n101#6:461\n97#6,4:465\n119#6,8:469\n101#6:477\n97#6,4:491\n119#6,8:495\n101#6:503\n97#6,4:506\n119#6,8:510\n101#6:518\n97#6,4:523\n119#6,8:527\n101#6:535\n97#6,4:541\n119#6,8:545\n101#6:553\n97#6,4:583\n119#6,8:587\n101#6:595\n97#6,4:598\n119#6,8:602\n101#6:610\n97#6,4:613\n119#6,8:617\n101#6:625\n691#7:479\n467#7,3:480\n692#7,3:483\n470#7,3:486\n42#7:489\n595#7:556\n377#7:557\n596#7,3:558\n201#7,2:561\n42#7:563\n1945#8,3:564\n1745#8:567\n1820#8,3:568\n2091#8,3:571\n777#8:574\n873#8,2:575\n2199#8,2:577\n777#8:579\n873#8,2:580\n31#9:627\n635#10,7:628\n221#11,2:635\n*S KotlinDebug\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer\n*L\n95#1:422,4\n128#1:426,2\n148#1:428,2\n148#1:430\n148#1:444\n148#1:445\n153#1:446,2\n153#1:448\n153#1:462\n153#1:463\n159#1:464\n159#1:478\n168#1:490\n168#1:504\n174#1:505\n174#1:519\n181#1:520,2\n181#1:522\n181#1:536\n181#1:537\n182#1:538,2\n182#1:540\n182#1:554\n182#1:555\n368#1:582\n368#1:596\n378#1:597\n378#1:611\n386#1:612\n386#1:626\n148#1:431,4\n148#1:435,8\n148#1:443\n153#1:449,4\n153#1:453,8\n153#1:461\n159#1:465,4\n159#1:469,8\n159#1:477\n168#1:491,4\n168#1:495,8\n168#1:503\n174#1:506,4\n174#1:510,8\n174#1:518\n181#1:523,4\n181#1:527,8\n181#1:535\n182#1:541,4\n182#1:545,8\n182#1:553\n368#1:583,4\n368#1:587,8\n368#1:595\n378#1:598,4\n378#1:602,8\n378#1:610\n386#1:613,4\n386#1:617,8\n386#1:625\n163#1:479\n163#1:480,3\n163#1:483,3\n163#1:486,3\n163#1:489\n204#1:556\n204#1:557\n204#1:558,3\n204#1:561,2\n204#1:563\n235#1:564,3\n243#1:567\n243#1:568,3\n245#1:571,3\n246#1:574\n246#1:575,2\n252#1:577,2\n275#1:579\n275#1:580,2\n396#1:627\n416#1:628,7\n417#1:635,2\n*E\n"})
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

    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$WhenMappings.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[Kind.values().length];
            try {
                iArr[Kind.PLAYLIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Kind.KEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Kind.INIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Kind.MEDIA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Kind.ENCRYPTED_MEDIA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$fetch$1, reason: invalid class name */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$fetch$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {187, 195}, nl = {188, -1}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"active", "url", "kind", "active", "url", "kind", "candidate", "running", "selected"}, m = "fetch", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Deferred L$5$5f790d9c;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.this.fetch(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$fetchUpstream$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$fetchUpstream$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {429, 206, 213}, nl = {428, 207, 214}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "I$2", "L$0", "L$1", "L$2", "L$3", "I$2"}, n = {"active", "url", "kind", "failure", "$this$get$iv", "urlString$iv", "$completion$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "attempt", "active", "url", "kind", "failure", "response", "attempt", "active", "url", "kind", "failure", "attempt"}, m = "fetchUpstream", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class C00861 extends ContinuationImpl {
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
        int label;

        C00861(Continuation<? super C00861> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.this.fetchUpstream(null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$playlist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$playlist$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {242, 260}, nl = {242, 264}, i = {0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0"}, n = {"active", "url", "depth", "active", "url", "content", "lines", "variants", "selected", "variant", "depth"}, m = "playlist", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class C00871 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int I$0;
        /* synthetic */ Object result;
        int label;

        C00871(Continuation<? super C00871> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.this.playlist(null, null, 0, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$prefetchM3u8$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$prefetchM3u8$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {86}, nl = {87}, i = {0}, s = {"L$0"}, n = {"active"}, m = "prefetchM3u8", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class C00881 extends ContinuationImpl {
        Stream L$0$5f790d9c;
        /* synthetic */ Object result;
        int label;

        C00881(Continuation<? super C00881> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.this.prefetchM3u8((Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$respondBytes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$respondBytes$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {422, 437, 452}, nl = {436, 451, 466}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "J$0", "J$1", "J$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "J$0", "J$1", "J$2"}, n = {"call", "bytes", "type", "raw", "range", "first", "last", "$this$respond$iv", "message$iv", "head", "length", "start", "end", "call", "bytes", "type", "raw", "range", "responseStatus", "rangeHeader", "$this$respond$iv", "message$iv", "head", "length", "start", "end", "call", "bytes", "type", "raw", "range", "responseStatus", "rangeHeader", "result", "$this$respond$iv", "message$iv", "head", "length", "start", "end"}, m = "respondBytes", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class C00891 extends ContinuationImpl {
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
        int label;

        C00891(Continuation<? super C00891> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.access$respondBytes(HlsProxyServer.this, null, null, null, false, 0L, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$serve$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$serve$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsProxyServer.kt", l = {423, 441, 458, 160, 483, 484, 169, 173, 173, 499, 176, 516, 534}, nl = {437, 455, 472, 161, 482, 498, 170, 173, 174, 513, 177, 530, 548}, i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 9, 9, 9, 9, 9, 9, 9, 9, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12, 12}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "Z$0"}, n = {"call", "active", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "head", "call", "active", "url", "kind", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "head", "call", "active", "url", "kind", "cached", "$this$respond$iv", "message$iv", "head", "call", "active", "url", "kind", "cached", "head", "call", "active", "url", "kind", "cached", "$this$head$iv", "urlString$iv", "$this$head$iv$iv", "builder$iv$iv", "$this$request$iv$iv$iv", "builder$iv$iv$iv", "head", "call", "active", "url", "kind", "cached", "response", "length", "$this$respond$iv", "message$iv", "head", "call", "active", "url", "kind", "cached", "response", "length", "head", "call", "active", "url", "kind", "head", "call", "active", "url", "kind", "head", "call", "active", "url", "kind", "bytes", "$this$respond$iv", "message$iv", "head", "call", "active", "url", "kind", "bytes", "head", "call", "active", "url", "kind", "e", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "head", "call", "active", "url", "kind", "e", "$this$respond$iv", "status$iv", "message$iv", "$this$respond$iv$iv", "message$iv$iv", "head"}, m = "serve", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer", v = 2)
    static final class C00901 extends ContinuationImpl {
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
        Object L$10;
        boolean Z$0;
        /* synthetic */ Object result;
        int label;

        C00901(Continuation<? super C00901> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsProxyServer.this.serve(null, false, (Continuation) this);
        }
    }

    private HlsProxyServer(int port, HttpClient httpClient, Function1<? super String, Unit> function1, LocalResourceCache localCache) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.httpClient = httpClient;
        this.onDiagnostic = function1;
        this.localCache = localCache;
        this.requestedPort = port;
        this._quality = StateFlowKt.MutableStateFlow((Object) null);
        this.quality = FlowKt.asStateFlow(this._quality);
    }

    public /* synthetic */ HlsProxyServer(int i, HttpClient httpClient, Function1 function1, LocalResourceCache localResourceCache, int i2) {
        this(0, httpClient, null, null);
    }

    public static final /* synthetic */ Object access$respondBytes(HlsProxyServer $this, ApplicationCall call, byte[] bytes, ContentType type, boolean head, long length, Continuation $completion) {
        return $this.respondBytes(null, null, null, false, 0L, $completion);
    }

    public static final /* synthetic */ Headers access$relayHeaders(HlsProxyServer $this, String range, String origin) {
        return relayHeaders(range, origin);
    }

    public final Function1<String, Unit> getOnDiagnostic() {
        return this.onDiagnostic;
    }

    private void setOnDiagnostic(Function1<? super String, Unit> function1) {
        this.onDiagnostic = function1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v6 com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind[], still in use, count: 1, list:
  (r0v6 com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind[]) from 0x006c: INVOKE (r0v6 com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind[]) STATIC call: kotlin.enums.EnumEntriesKt.enumEntries(java.lang.Enum[]):kotlin.enums.EnumEntries A[WRAPPED]
    	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
    	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
    	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
    	at java.base/java.util.ArrayList.forEach(Unknown Source)
    	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
    	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\b\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "", "<init>", "(Ljava/lang/String;I)V", "PLAYLIST", "MEDIA", "ENCRYPTED_MEDIA", "KEY", "INIT", "KawaiiAnimesKMP:composeApp"})
    static final class Kind {
        PLAYLIST,
        MEDIA,
        ENCRYPTED_MEDIA,
        KEY,
        INIT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(new Kind[]{PLAYLIST, MEDIA, ENCRYPTED_MEDIA, KEY, INIT});

        public static Kind[] values() {
            return (Kind[]) $VALUES.clone();
        }

        public static Kind valueOf(String value) {
            return (Kind) Enum.valueOf(Kind.class, value);
        }

        private static EnumEntries<Kind> getEntries() {
            return $ENTRIES;
        }

        private static final /* synthetic */ Kind[] $values() {
            return new Kind[]{PLAYLIST, MEDIA, ENCRYPTED_MEDIA, KEY, INIT};
        }

        private Kind() {
            super($enum$name, $enum$ordinal);
        }

        static {
        }
    }

    private int getPort() {
        return this.boundPort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u00104\u001a\u0004\u0018\u00010%2\u0006\u0010\u0002\u001a\u00020\u0003J\u0016\u00105\u001a\u0002062\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u00107\u001a\u00020%R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0015\"\u0004\b\u0018\u0010\u0019R\u0011\u0010\u001a\u001a\u00020\u001b¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R#\u0010\"\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0$0#¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u001d\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030#¢\u0006\b\n\u0000\u001a\u0004\b)\u0010'RQ\u0010*\u001aB\u0012\f\u0012\n ,*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n ,*\u0004\u0018\u00010\b0\b ,* \u0012\f\u0012\n ,*\u0004\u0018\u00010\u00030\u0003\u0012\f\u0012\n ,*\u0004\u0018\u00010\b0\b\u0018\u00010+0+¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R*\u0010/\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%00j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%`1X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u00108\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\u000eR\u001d\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020;0#¢\u0006\b\n\u0000\u001a\u0004\b<\u0010'R\u001d\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020%0#¢\u0006\b\n\u0000\u001a\u0004\b>\u0010'¨\u0006?"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream;", "", "url", "", "headers", "", "host", "flatten", "", "startAt", "", "<init>", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZJ)V", "getUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "getHost", "getFlatten", "()Z", "getStartAt", "()J", "durationMs", "getDurationMs", "setDurationMs", "(J)V", "receiverRequests", "Ljava/util/concurrent/atomic/AtomicInteger;", "getReceiverRequests", "()Ljava/util/concurrent/atomic/AtomicInteger;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getScope", "()Lkotlinx/coroutines/CoroutineScope;", "inFlight", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlinx/coroutines/Deferred;", "", "getInFlight", "()Ljava/util/concurrent/ConcurrentHashMap;", "quality", "getQuality", "warmed", "Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "kotlin.jvm.PlatformType", "getWarmed", "()Ljava/util/concurrent/ConcurrentHashMap$KeySetView;", "cache", "Ljava/util/LinkedHashMap;", "Lkotlin/collections/LinkedHashMap;", "cachedBytes", "", "cached", "retain", "", "bytes", "token", "getToken", "allowed", "Lcom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Kind;", "getAllowed", "playlists", "getPlaylists", "KawaiiAnimesKMP:composeApp"})
    @SourceDebugExtension({"SMAP\nHlsProxyServer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsProxyServer.kt\ncom/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$Stream\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,420:1\n1#2:421\n*E\n"})
    static final class Stream {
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

        public Stream(String url, Map<String, String> map, String host, boolean flatten, long startAt) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(map, "headers");
            Intrinsics.checkNotNullParameter(host, "host");
            this.url = url;
            this.headers = map;
            this.host = host;
            this.flatten = flatten;
            this.startAt = startAt;
            this.receiverRequests = new AtomicInteger();
            this.scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
            this.inFlight = new ConcurrentHashMap<>();
            this.quality = new ConcurrentHashMap<>();
            this.warmed = ConcurrentHashMap.newKeySet();
            this.cache = new LinkedHashMap<>(16, 0.75f, true);
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.token = string;
            ConcurrentHashMap<String, Kind> concurrentHashMap = new ConcurrentHashMap<>();
            concurrentHashMap.put(this.url, Kind.PLAYLIST);
            this.allowed = concurrentHashMap;
            this.playlists = new ConcurrentHashMap<>();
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

        public final void setDurationMs(long j) {
            this.durationMs = j;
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

        public final synchronized byte[] cached(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return this.cache.get(url);
        }

        public final synchronized void retain(String url, byte[] bytes) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            if (bytes.length > 4194304) {
                return;
            }
            byte[] it = this.cache.put(url, bytes);
            if (it != null) {
                this.cachedBytes -= it.length;
            }
            this.cachedBytes += bytes.length;
            while (true) {
                if (this.cachedBytes > 12582912 || this.cache.size() > 16) {
                    Iterator<Map.Entry<String, byte[]>> it2 = this.cache.entrySet().iterator();
                    Map.Entry<String, byte[]> next = it2.next();
                    Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                    this.cachedBytes -= next.getValue().length;
                    it2.remove();
                } else {
                    return;
                }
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

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final boolean getHasReceiverRequests() {
        int i;
        Stream stream = this.stream;
        if (stream != null) {
            AtomicInteger receiverRequests = stream.getReceiverRequests();
            if (receiverRequests != null) {
                i = receiverRequests.get();
            } else {
                i = 0;
            }
        } else {
            i = 0;
        }
        return i > 0;
    }

    private boolean isAlive() {
        return this.server != null;
    }

    private static /* synthetic */ void configureStream$default$25c2b2de(HlsProxyServer hlsProxyServer, String str, Map map, String str2, long j, boolean z, int i) {
        if ((i & 8) != 0) {
            j = 0;
        }
        if ((i & 16) != 0) {
            z = true;
        }
        hlsProxyServer.configureStream(str, map, str2, j, z);
    }

    public final void configureStream(String streamUrl, Map<String, String> headers, String ip, long positionMs, boolean flattenMaster) {
        String lowerCase;
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(ip, "ip");
        List listListOf = CollectionsKt.listOf(new String[]{"https", "http"});
        String scheme = new URI(streamUrl).getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (!CollectionsKt.contains(listListOf, lowerCase)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (!((!StringsKt.isBlank(ip)) && !Intrinsics.areEqual(ip, "0.0.0.0"))) {
            throw new IllegalArgumentException("No usable LAN address".toString());
        }
        cancelActiveStream();
        this._quality.setValue((Object) null);
        this.stream = new Stream(streamUrl, MapsKt.toMap(headers), StringsKt.contains$default(ip, ':', false, 2, (Object) null) ? "[" + ip + "]" : ip, flattenMaster, RangesKt.coerceAtLeast(positionMs, 0L));
    }

    public final String playlistUrl() {
        Stream it = this.stream;
        if (it != null) {
            String strLocalUrl = localUrl(it, it.getUrl(), Kind.PLAYLIST);
            if (strLocalUrl != null) {
                return strLocalUrl;
            }
        }
        throw new IllegalStateException("No active cast stream".toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v24, types: [com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Stream] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    public final Object prefetchM3u8(Continuation<? super Boolean> continuation) {
        C00881 c00881;
        boolean z;
        Stream active;
        if (continuation instanceof C00881) {
            C00881 c00882 = (C00881) continuation;
            c00881 = c00882;
            if ((c00882.label & Integer.MIN_VALUE) != 0) {
                c00881.label -= Integer.MIN_VALUE;
            } else {
                c00881 = new C00881(continuation);
            }
        } else {
            c00881 = new C00881(continuation);
        }
        Object $result = c00881.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = c00881.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Stream stream = this.stream;
                    if (stream == null) {
                        return Boxing.boxBoolean(false);
                    }
                    active = stream;
                    c00881.L$0$5f790d9c = active;
                    c00881.label = 1;
                    if (playlist$default$539cc487$87bbb83(this, active, active.getUrl(), 0, c00881, 4) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    active = c00881.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 = this.stream;
            z = r0 == active;
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception e2) {
            Function1<? super String, Unit> function1 = this.onDiagnostic;
            if (function1 != null) {
                function1.invoke("Cast playlist unavailable: " + e2.getClass().getSimpleName());
            }
            z = false;
        }
        return Boxing.boxBoolean(z);
    }

    public final void cancelActiveStream() {
        Stream previous = this.stream;
        this.stream = null;
        if (previous != null) {
            CoroutineScope scope = previous.getScope();
            if (scope != null) {
                CoroutineScopeKt.cancel$default(scope, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$start$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/Application;"})
    @DebugMetadata(f = "HlsProxyServer.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$start$1", v = 2)
    static final class C00911 extends SuspendLambda implements Function2<Application, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        C00911(Continuation<? super C00911> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> c00911 = HlsProxyServer.this.new C00911(continuation);
            c00911.L$0 = value;
            return c00911;
        }

        private Object invoke(Application p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Application $this$embeddedServer = (Application) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            HlsProxyServer hlsProxyServer = HlsProxyServer.this;
            RoutingRootKt.routing($this$embeddedServer, (v1) -> {
                return invokeSuspend$lambda$0(r1, v1);
            });
            return Unit.INSTANCE;
        }

        private static final Unit invokeSuspend$lambda$0(HlsProxyServer this$0, Routing $this$routing) {
            RoutingBuilderKt.get((Route) $this$routing, "/playlist.m3u8", new HlsProxyServer$start$1$1$1(this$0, null));
            RoutingBuilderKt.head((Route) $this$routing, "/playlist.m3u8", new HlsProxyServer$start$1$1$2(this$0, null));
            RoutingBuilderKt.get((Route) $this$routing, "/segment.ts", new HlsProxyServer$start$1$1$3(this$0, null));
            RoutingBuilderKt.head((Route) $this$routing, "/segment.ts", new HlsProxyServer$start$1$1$4(this$0, null));
            RoutingBuilderKt.options((Route) $this$routing, "/{path...}", new HlsProxyServer$start$1$1$5(this$0, null));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((Application) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final Throwable start$lambda$3(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getCause();
    }

    public final synchronized void stop() {
        cancelActiveStream();
        try {
            EmbeddedServer<?, ?> embeddedServer = this.server;
            if (embeddedServer != null) {
                embeddedServer.stop(100L, 500L);
            }
        } finally {
            this.server = null;
            this.boundPort = 0;
            CoroutineScope coroutineScope = this.engineScope;
            if (coroutineScope != null) {
                CoroutineScopeKt.cancel$default(coroutineScope, (CancellationException) null, 1, (Object) null);
            }
            this.engineScope = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object fetch(Stream active, String url, Kind kind, Continuation<? super byte[]> continuation) throws Exception {
        AnonymousClass1 anonymousClass1;
        Job job;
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
            switch (anonymousClass1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (kind == Kind.PLAYLIST) {
                        AnonymousClass1 anonymousClass3 = anonymousClass1;
                        anonymousClass3.L$0 = SpillingKt.nullOutSpilledVariable(active);
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(url);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(kind);
                        anonymousClass1.label = 1;
                        Object objFetchUpstream = fetchUpstream(active, url, kind, anonymousClass3);
                        return objFetchUpstream == coroutine_suspended ? coroutine_suspended : objFetchUpstream;
                    }
                    byte[] bArrCached = active.cached(url);
                    if (bArrCached != null) {
                        return bArrCached;
                    }
                    Job jobAsync$default = BuildersKt.async$default(active.getScope(), (CoroutineContext) null, CoroutineStart.LAZY, new HlsProxyServer$fetch$candidate$1(this, active, url, kind, null), 1, (Object) null);
                    Job job2 = (Deferred) active.getInFlight().putIfAbsent(url, jobAsync$default);
                    if (job2 != null) {
                        Job.cancel$default(jobAsync$default, (CancellationException) null, 1, (Object) null);
                    }
                    Job job3 = job2;
                    if (job3 == null) {
                        job3 = jobAsync$default;
                    }
                    job = job3;
                    AnonymousClass1 anonymousClass4 = anonymousClass1;
                    anonymousClass4.L$0 = active;
                    anonymousClass1.L$1 = url;
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(kind);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(jobAsync$default);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(job2);
                    anonymousClass1.L$5$5f790d9c = job;
                    anonymousClass1.label = 2;
                    objAwait = job.await(anonymousClass4);
                    if (objAwait == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    ResultKt.throwOnFailure($result);
                    return $result;
                case 2:
                    job = (Deferred) anonymousClass1.L$5$5f790d9c;
                    url = (String) anonymousClass1.L$1;
                    active = (Stream) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objAwait = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            byte[] bArr = (byte[]) objAwait;
            if (job.isCompleted()) {
                active.getInFlight().remove(url, job);
            }
            return bArr;
        } catch (Throwable th) {
            if (job.isCompleted()) {
                active.getInFlight().remove(url, job);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:17:0x008e  */
    /* JADX WARN: Code duplicated, block: B:19:0x009a  */
    /* JADX WARN: Code duplicated, block: B:20:0x009e  */
    /* JADX WARN: Code duplicated, block: B:22:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:24:0x00b3 A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:27:0x018e  */
    /* JADX WARN: Code duplicated, block: B:33:0x022f A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x024b A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:44:0x031f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0323  */
    /* JADX WARN: Code duplicated, block: B:47:0x0327  */
    /* JADX WARN: Code duplicated, block: B:48:0x032b  */
    /* JADX WARN: Code duplicated, block: B:50:0x032f  */
    /* JADX WARN: Code duplicated, block: B:52:0x0334 A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0349  */
    /* JADX WARN: Code duplicated, block: B:57:0x034d A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x035e A[Catch: CancellationException -> 0x0368, Exception -> 0x036c, TryCatch #2 {CancellationException -> 0x0368, Exception -> 0x036c, blocks: (B:24:0x00b3, B:31:0x021a, B:33:0x022f, B:34:0x024a, B:35:0x024b, B:42:0x030a, B:52:0x0334, B:57:0x034d, B:58:0x035d, B:59:0x035e, B:30:0x0213, B:41:0x0303), top: B:80:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0438  */
    /* JADX WARN: Code duplicated, block: B:75:0x0444  */
    /* JADX WARN: Code duplicated, block: B:76:0x044a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x03d0: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r11 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:67:0x037b */
    /* JADX WARN: Not initialized variable reg: 12, insn: 0x03d7: MOVE (r3 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r12 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), block:B:67:0x037b */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0375: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r13 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('attempt' int)]) (LINE:213), block:B:65:0x036e */
    /* JADX WARN: Type inference failed for: r0v7, types: [int, java.lang.Throwable] */
    public final Object fetchUpstream(Stream active, String url, Kind kind, Continuation<? super byte[]> continuation) throws Exception {
        C00861 c00861;
        int attempt;
        int i;
        int i2;
        int i3;
        HttpResponse response;
        Object rawBytes;
        byte[] bytes;
        Long length;
        boolean z;
        boolean z2;
        boolean z3;
        int attempt2;
        Object objExecute;
        HttpResponse httpResponse;
        Exception exc;
        boolean z4;
        if (continuation instanceof C00861) {
            C00861 c00862 = (C00861) continuation;
            c00861 = c00862;
            if ((c00862.label & Integer.MIN_VALUE) != 0) {
                c00861.label -= Integer.MIN_VALUE;
            } else {
                c00861 = new C00861(continuation);
            }
        } else {
            c00861 = new C00861(continuation);
        }
        Object $result = c00861.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = c00861.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    byte[] localResource = readLocalResource(url, kind);
                    if (localResource != null) {
                        return localResource;
                    }
                    continuation = new Ref.ObjectRef<>();
                    i = 3;
                    i3 = 0;
                    if (i3 < i) {
                        exc = (Exception) ((Ref.ObjectRef) continuation).element;
                        if (exc != null) {
                            throw exc;
                        }
                        throw new IllegalStateException("Upstream failed");
                    }
                    attempt2 = i3;
                    if (this.stream == active) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        throw new IllegalStateException("Cast source changed".toString());
                    }
                    HttpClient $this$get$iv = this.httpClient;
                    String urlString$iv = url;
                    C00861 c00863 = c00861;
                    HttpRequestBuilder $this$get_u24lambda_u240$iv = new HttpRequestBuilder();
                    HttpRequestKt.url($this$get_u24lambda_u240$iv, urlString$iv);
                    resourceHeaders($this$get_u24lambda_u240$iv, active, url, kind);
                    $this$get_u24lambda_u240$iv.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement($this$get_u24lambda_u240$iv, $this$get$iv);
                    c00861.L$0$5f790d9c = active;
                    c00861.L$1 = url;
                    c00861.L$2$5f790d9c = kind;
                    c00861.L$3$5f790d9c = continuation;
                    c00861.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00861.L$5 = SpillingKt.nullOutSpilledVariable(urlString$iv);
                    c00861.L$6 = SpillingKt.nullOutSpilledVariable(c00863);
                    c00861.L$7 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00861.L$8 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00861.L$9 = SpillingKt.nullOutSpilledVariable($this$get_u24lambda_u240$iv);
                    c00861.L$10 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00861.L$11 = SpillingKt.nullOutSpilledVariable($this$get_u24lambda_u240$iv);
                    c00861.I$0 = i;
                    c00861.I$1 = i3;
                    c00861.I$2 = attempt2;
                    c00861.label = 1;
                    objExecute = httpStatement.execute(c00863);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpResponse = (HttpResponse) objExecute;
                    response = httpResponse;
                    if (!Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.Companion.getOK())) {
                        throw new IllegalStateException(("Upstream status " + response.getStatus().getValue()).toString());
                    }
                    C00861 c00864 = c00861;
                    c00864.L$0$5f790d9c = active;
                    c00861.L$1 = url;
                    c00861.L$2$5f790d9c = kind;
                    c00861.L$3$5f790d9c = continuation;
                    c00861.L$4 = response;
                    c00861.L$5 = null;
                    c00861.L$6 = null;
                    c00861.L$7 = null;
                    c00861.L$8 = null;
                    c00861.L$9 = null;
                    c00861.L$10 = null;
                    c00861.L$11 = null;
                    c00861.I$0 = i;
                    c00861.I$1 = i3;
                    c00861.I$2 = attempt2;
                    c00861.label = 2;
                    rawBytes = ReadersKt.readRawBytes(response, c00864);
                    if (rawBytes == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) rawBytes;
                    length = HttpMessagePropertiesKt.contentLength((HttpMessage) response);
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        if (length != null) {
                            if (length.longValue() == bytes.length) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        throw new IllegalStateException("Incomplete resource".toString());
                    }
                    validateResource(bytes, url, kind);
                    return bytes;
                case 1:
                    attempt2 = c00861.I$2;
                    i3 = c00861.I$1;
                    i = c00861.I$0;
                    continuation = c00861.L$3$5f790d9c;
                    kind = c00861.L$2$5f790d9c;
                    url = (String) c00861.L$1;
                    active = c00861.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    httpResponse = (HttpResponse) objExecute;
                    response = httpResponse;
                    if (!Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.Companion.getOK())) {
                        throw new IllegalStateException(("Upstream status " + response.getStatus().getValue()).toString());
                    }
                    C00861 c00865 = c00861;
                    c00865.L$0$5f790d9c = active;
                    c00861.L$1 = url;
                    c00861.L$2$5f790d9c = kind;
                    c00861.L$3$5f790d9c = continuation;
                    c00861.L$4 = response;
                    c00861.L$5 = null;
                    c00861.L$6 = null;
                    c00861.L$7 = null;
                    c00861.L$8 = null;
                    c00861.L$9 = null;
                    c00861.L$10 = null;
                    c00861.L$11 = null;
                    c00861.I$0 = i;
                    c00861.I$1 = i3;
                    c00861.I$2 = attempt2;
                    c00861.label = 2;
                    rawBytes = ReadersKt.readRawBytes(response, c00865);
                    if (rawBytes == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) rawBytes;
                    length = HttpMessagePropertiesKt.contentLength((HttpMessage) response);
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        if (length != null) {
                            if (length.longValue() == bytes.length) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!z3) {
                        throw new IllegalStateException("Incomplete resource".toString());
                    }
                    validateResource(bytes, url, kind);
                    return bytes;
                case 2:
                    int i4 = c00861.I$2;
                    int i5 = c00861.I$1;
                    int i6 = c00861.I$0;
                    response = (HttpResponse) c00861.L$4;
                    Ref.ObjectRef objectRef = c00861.L$3$5f790d9c;
                    kind = c00861.L$2$5f790d9c;
                    url = (String) c00861.L$1;
                    Stream stream = c00861.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    rawBytes = $result;
                    bytes = (byte[]) rawBytes;
                    length = HttpMessagePropertiesKt.contentLength((HttpMessage) response);
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        if (length != null) {
                            if (length.longValue() == bytes.length) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!z3) {
                        throw new IllegalStateException("Incomplete resource".toString());
                    }
                    validateResource(bytes, url, kind);
                    return bytes;
                case 3:
                    int i7 = c00861.I$2;
                    i2 = c00861.I$1;
                    i = c00861.I$0;
                    continuation = c00861.L$3$5f790d9c;
                    kind = c00861.L$2$5f790d9c;
                    url = (String) c00861.L$1;
                    active = c00861.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    i3 = i2 + 1;
                    if (i3 < i) {
                        exc = (Exception) ((Ref.ObjectRef) continuation).element;
                        if (exc != null) {
                            throw exc;
                        }
                        throw new IllegalStateException("Upstream failed");
                    }
                    attempt2 = i3;
                    if (this.stream == active) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        throw new IllegalStateException("Cast source changed".toString());
                    }
                    HttpClient $this$get$iv2 = this.httpClient;
                    String urlString$iv2 = url;
                    C00861 c00866 = c00861;
                    HttpRequestBuilder $this$get_u24lambda_u240$iv2 = new HttpRequestBuilder();
                    HttpRequestKt.url($this$get_u24lambda_u240$iv2, urlString$iv2);
                    resourceHeaders($this$get_u24lambda_u240$iv2, active, url, kind);
                    $this$get_u24lambda_u240$iv2.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement2 = new HttpStatement($this$get_u24lambda_u240$iv2, $this$get$iv2);
                    c00861.L$0$5f790d9c = active;
                    c00861.L$1 = url;
                    c00861.L$2$5f790d9c = kind;
                    c00861.L$3$5f790d9c = continuation;
                    c00861.L$4 = SpillingKt.nullOutSpilledVariable($this$get$iv2);
                    c00861.L$5 = SpillingKt.nullOutSpilledVariable(urlString$iv2);
                    c00861.L$6 = SpillingKt.nullOutSpilledVariable(c00866);
                    c00861.L$7 = SpillingKt.nullOutSpilledVariable($this$get$iv2);
                    c00861.L$8 = SpillingKt.nullOutSpilledVariable($this$get$iv2);
                    c00861.L$9 = SpillingKt.nullOutSpilledVariable($this$get_u24lambda_u240$iv2);
                    c00861.L$10 = SpillingKt.nullOutSpilledVariable($this$get$iv2);
                    c00861.L$11 = SpillingKt.nullOutSpilledVariable($this$get_u24lambda_u240$iv2);
                    c00861.I$0 = i;
                    c00861.I$1 = i3;
                    c00861.I$2 = attempt2;
                    c00861.label = 1;
                    objExecute = httpStatement2.execute(c00866);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    httpResponse = (HttpResponse) objExecute;
                    response = httpResponse;
                    if (!Intrinsics.areEqual(httpResponse.getStatus(), HttpStatusCode.Companion.getOK())) {
                        throw new IllegalStateException(("Upstream status " + response.getStatus().getValue()).toString());
                    }
                    C00861 c00867 = c00861;
                    c00867.L$0$5f790d9c = active;
                    c00861.L$1 = url;
                    c00861.L$2$5f790d9c = kind;
                    c00861.L$3$5f790d9c = continuation;
                    c00861.L$4 = response;
                    c00861.L$5 = null;
                    c00861.L$6 = null;
                    c00861.L$7 = null;
                    c00861.L$8 = null;
                    c00861.L$9 = null;
                    c00861.L$10 = null;
                    c00861.L$11 = null;
                    c00861.I$0 = i;
                    c00861.I$1 = i3;
                    c00861.I$2 = attempt2;
                    c00861.label = 2;
                    rawBytes = ReadersKt.readRawBytes(response, c00867);
                    if (rawBytes == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = (byte[]) rawBytes;
                    length = HttpMessagePropertiesKt.contentLength((HttpMessage) response);
                    if (bytes.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        if (length != null) {
                            if (length.longValue() == bytes.length) {
                                z3 = false;
                            }
                        }
                        z3 = true;
                    }
                    if (!z3) {
                        throw new IllegalStateException("Incomplete resource".toString());
                    }
                    validateResource(bytes, url, kind);
                    return bytes;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception e2) {
            ((Ref.ObjectRef) continuation).element = e2;
            if (attempt < 2) {
                long j = 250 * ((long) (attempt + 1));
                C00861 c00868 = c00861;
                c00868.L$0$5f790d9c = active;
                c00861.L$1 = url;
                c00861.L$2$5f790d9c = kind;
                c00861.L$3$5f790d9c = continuation;
                c00861.L$4 = null;
                c00861.L$5 = null;
                c00861.L$6 = null;
                c00861.L$7 = null;
                c00861.L$8 = null;
                c00861.L$9 = null;
                c00861.L$10 = null;
                c00861.L$11 = null;
                c00861.I$0 = i;
                c00861.I$1 = i2;
                c00861.I$2 = attempt;
                c00861.label = 3;
                if (DelayKt.delay(j, c00868) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0045  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v9, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    private final byte[] readLocalResource(String url, Kind kind) {
        ?? r7;
        ?? r0;
        ?? Contains = SetsKt.setOf(new Kind[]{Kind.MEDIA, Kind.ENCRYPTED_MEDIA, Kind.INIT}).contains(kind);
        if (Contains == 0) {
            return null;
        }
        try {
            LocalResourceCache localResourceCache = this.localCache;
            if (localResourceCache != null) {
                byte[] bArr = localResourceCache.read$505d7142();
                if (bArr != null) {
                    validateResource(bArr, url, kind);
                    Contains = bArr;
                    r0 = Contains;
                } else {
                    r0 = 0;
                }
            } else {
                r0 = 0;
            }
            r7 = r0;
        } catch (CancellationException e) {
            throw Contains;
        } catch (Exception unused) {
            r7 = 0;
        }
        return r7;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x014f  */
    private static void validateResource(byte[] bytes, String url, Kind kind) {
        boolean z;
        boolean z2;
        if (!(!(bytes.length == 0))) {
            throw new IllegalStateException("Empty resource".toString());
        }
        String prefix = StringsKt.trimStart(new String(CollectionsKt.toByteArray(ArraysKt.take(bytes, 128)), Charsets.UTF_8)).toString();
        if (!((StringsKt.startsWith(prefix, "<html", true) || StringsKt.startsWith(prefix, "<!doctype", true) || StringsKt.startsWith(prefix, "{\"error", true)) ? false : true)) {
            throw new IllegalStateException("Upstream error document".toString());
        }
        if (kind == Kind.PLAYLIST && !StringsKt.startsWith$default(prefix, "#EXTM3U", false, 2, (Object) null)) {
            throw new IllegalStateException("Invalid playlist".toString());
        }
        if (kind == Kind.KEY) {
            if (!(bytes.length == 16)) {
                throw new IllegalStateException("Invalid AES-128 key".toString());
            }
        }
        if (kind == Kind.MEDIA) {
            String path = new URI(url).getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (StringsKt.endsWith(path, ".ts", true) && bytes[0] == 71) {
                if (bytes.length % 188 == 0) {
                    Iterable $this$all$iv = RangesKt.step(RangesKt.until(0, bytes.length), 188);
                    if (!($this$all$iv instanceof Collection) || !((Collection) $this$all$iv).isEmpty()) {
                        IntIterator it = $this$all$iv.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z2 = true;
                                break;
                            }
                            int it2 = it.nextInt();
                            if (!(bytes[it2] == 71)) {
                                z2 = false;
                                break;
                            }
                        }
                    } else {
                        z2 = true;
                        break;
                    }
                    if (z2) {
                        z = true;
                    } else {
                        z = false;
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    throw new IllegalStateException("Truncated TS".toString());
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object playlist(Stream active, String url, int depth, Continuation<? super byte[]> continuation) throws Exception {
        C00871 c00871;
        Object objFetch;
        boolean z;
        if (continuation instanceof C00871) {
            C00871 c00872 = (C00871) continuation;
            c00871 = c00872;
            if ((c00872.label & Integer.MIN_VALUE) != 0) {
                c00871.label -= Integer.MIN_VALUE;
            } else {
                c00871 = new C00871(continuation);
            }
        } else {
            c00871 = new C00871(continuation);
        }
        Object $result = c00871.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00871.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                if (!(depth < 5)) {
                    throw new IllegalStateException("Cyclic/nested playlist".toString());
                }
                byte[] bArr = active.getPlaylists().get(url);
                if (bArr != null) {
                    return bArr;
                }
                Kind kind = Kind.PLAYLIST;
                C00871 c00873 = c00871;
                c00873.L$0 = active;
                c00871.L$1 = url;
                c00871.I$0 = depth;
                c00871.label = 1;
                objFetch = fetch(active, url, kind, c00873);
                if (objFetch == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                depth = c00871.I$0;
                url = (String) c00871.L$1;
                active = (Stream) c00871.L$0;
                ResultKt.throwOnFailure($result);
                objFetch = $result;
                break;
            case 2:
                int i = c00871.I$0;
                ResultKt.throwOnFailure($result);
                return $result;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String content = new String((byte[]) objFetch, Charsets.UTF_8);
        Iterable $this$map$iv = StringsKt.lines(content);
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            destination$iv$iv.add(StringsKt.trim((String) item$iv$iv).toString());
        }
        List<String> lines = (List) destination$iv$iv;
        CastHlsVariants castHlsVariants = CastHlsVariants.INSTANCE;
        List<CastHlsVariants.Variant> list = CastHlsVariants.parse(lines);
        if (list.isEmpty()) {
            List $this$any$iv = lines;
            if ($this$any$iv.isEmpty()) {
                z = false;
            } else {
                Iterator it = $this$any$iv.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = false;
                    } else if (Intrinsics.areEqual((String) it.next(), "#EXT-X-ENDLIST")) {
                        z = true;
                    }
                }
            }
            if (z) {
                Stream stream = active;
                List $this$filter$iv = lines;
                Collection destination$iv$iv2 = new ArrayList();
                for (Object element$iv$iv : $this$filter$iv) {
                    if (StringsKt.startsWith$default((String) element$iv$iv, "#EXTINF:", false, 2, (Object) null)) {
                        destination$iv$iv2.add(element$iv$iv);
                    }
                }
                long j = 0;
                for (Object obj : (List) destination$iv$iv2) {
                    long j2 = j;
                    Double doubleOrNull = StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default((String) obj, ':', (String) null, 2, (Object) null), ',', (String) null, 2, (Object) null));
                    double dDoubleValue = doubleOrNull != null ? doubleOrNull.doubleValue() : 0.0d;
                    double seconds = dDoubleValue;
                    j = j2 + ((!((Math.abs(dDoubleValue) > Double.MAX_VALUE ? 1 : (Math.abs(dDoubleValue) == Double.MAX_VALUE ? 0 : -1)) <= 0) || seconds <= 0.0d) ? 0L : (long) (seconds * 1000.0d));
                }
                stream.setDurationMs(j);
            }
        }
        if (!list.isEmpty()) {
            for (CastHlsVariants.Variant variant : list) {
                String it2 = variant.getLabel();
                if (it2 != null) {
                    active.getQuality().put(resolve(url, variant.getUri()), it2);
                }
            }
            if (active.getFlatten()) {
                CastHlsVariants.Variant selected = CastHlsVariants.select$default$249f0c74(CastHlsVariants.INSTANCE, list, 0L, 2);
                if (!selected.getExternalAudio()) {
                    String variant2 = resolve(url, selected.getUri());
                    active.getAllowed().put(variant2, Kind.PLAYLIST);
                    String it3 = selected.getLabel();
                    if (it3 != null) {
                        active.getQuality().put(variant2, it3);
                    }
                    C00871 c00874 = c00871;
                    c00874.L$0 = SpillingKt.nullOutSpilledVariable(active);
                    c00871.L$1 = SpillingKt.nullOutSpilledVariable(url);
                    c00871.L$2 = SpillingKt.nullOutSpilledVariable(content);
                    c00871.L$3 = SpillingKt.nullOutSpilledVariable(lines);
                    c00871.L$4 = SpillingKt.nullOutSpilledVariable(list);
                    c00871.L$5 = SpillingKt.nullOutSpilledVariable(selected);
                    c00871.L$6 = SpillingKt.nullOutSpilledVariable(variant2);
                    c00871.I$0 = depth;
                    c00871.label = 2;
                    Object objPlaylist = playlist(active, variant2, depth + 1, c00874);
                    return objPlaylist == coroutine_suspended ? coroutine_suspended : objPlaylist;
                }
            }
        }
        if ((!list.isEmpty()) && !active.getFlatten() && active.getWarmed().add(url)) {
            String variant3 = resolve(url, CastHlsVariants.select$default$249f0c74(CastHlsVariants.INSTANCE, list, 0L, 2).getUri());
            active.getAllowed().put(variant3, Kind.PLAYLIST);
            BuildersKt.launch$default(active.getScope(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass9(active, variant3, depth, null), 3, (Object) null);
        }
        Ref.BooleanRef encrypted = new Ref.BooleanRef();
        List $this$filterTo$iv$iv = lines;
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
            if (((String) element$iv$iv2).length() > 0) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        String str = url;
        Stream stream2 = active;
        byte[] rewritten = CollectionsKt.joinToString$default((List) destination$iv$iv3, "\n", (CharSequence) null, "\n", 0, (CharSequence) null, (v4) -> {
            return playlist$lambda$9(r6, r7, r8, r9, v4);
        }, 26, (Object) null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(rewritten, "getBytes(...)");
        if (StringsKt.contains$default(content, "#EXT-X-ENDLIST", false, 2, (Object) null)) {
            active.getPlaylists().put(url, rewritten);
        }
        if (list.isEmpty() && StringsKt.contains$default(content, "#EXT-X-ENDLIST", false, 2, (Object) null) && active.getWarmed().add(url)) {
            long elapsed = 0;
            long segmentDuration = 0;
            List targets = new ArrayList();
            for (String line : lines) {
                if (StringsKt.startsWith$default(line, "#EXTINF:", false, 2, (Object) null)) {
                    Double doubleOrNull2 = StringsKt.toDoubleOrNull(StringsKt.substringBefore$default(StringsKt.substringAfter$default(line, ':', (String) null, 2, (Object) null), ',', (String) null, 2, (Object) null));
                    segmentDuration = (long) ((doubleOrNull2 != null ? doubleOrNull2.doubleValue() : 0.0d) * 1000.0d);
                } else if ((!StringsKt.isBlank(line)) && !StringsKt.startsWith$default(line, '#', false, 2, (Object) null)) {
                    if (elapsed + segmentDuration > active.getStartAt() && targets.size() < 2) {
                        targets.add(resolve(url, line));
                    }
                    elapsed += segmentDuration;
                }
            }
            BuildersKt.launch$default(active.getScope(), (CoroutineContext) null, (CoroutineStart) null, new AnonymousClass10(targets, this, active, null), 3, (Object) null);
        }
        return rewritten;
    }

    private static /* synthetic */ Object playlist$default$539cc487$87bbb83(HlsProxyServer hlsProxyServer, Stream stream, String str, int i, ContinuationImpl continuationImpl, int i2) {
        return hlsProxyServer.playlist(stream, str, 0, continuationImpl);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$playlist$9, reason: invalid class name */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$playlist$9.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HlsProxyServer.kt", l = {269}, nl = {270}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$playlist$9", v = 2)
    static final class AnonymousClass9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Stream $active;
        private /* synthetic */ String $variant;
        private /* synthetic */ int $depth;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass9(Stream $active, String $variant, int $depth, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$active = $active;
            this.$variant = $variant;
            this.$depth = $depth;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return HlsProxyServer.this.new AnonymousClass9(this.$active, this.$variant, this.$depth, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        /* JADX WARN: Type inference failed for: r0v2, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v7 */
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r0 = this.label;
            try {
                switch (r0) {
                    case 0:
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        Object objPlaylist = HlsProxyServer.this.playlist(this.$active, this.$variant, this.$depth + 1, (Continuation) this);
                        r0 = objPlaylist;
                        if (objPlaylist == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        break;
                    case 1:
                        Object obj2 = obj;
                        ResultKt.throwOnFailure(obj2);
                        r0 = obj2;
                        break;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw r0;
            } catch (Exception unused) {
            }
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static final CharSequence playlist$lambda$9(Ref.BooleanRef $encrypted, HlsProxyServer this$0, String $url, Stream $active, String line) {
        Intrinsics.checkNotNullParameter(line, "line");
        if (StringsKt.startsWith$default(line, '#', false, 2, (Object) null)) {
            if (StringsKt.startsWith$default(line, "#EXT-X-KEY", false, 2, (Object) null)) {
                $encrypted.element = !StringsKt.contains$default(line, "METHOD=NONE", false, 2, (Object) null);
            }
            return new Regex("URI=\"([^\"]+)\"").replace(line, (v4) -> {
                return playlist$lambda$9$0(r2, r3, r4, r5, v4);
            });
        }
        String target = resolve($url, line);
        Kind kind = (classify(target) == Kind.MEDIA && $encrypted.element) ? Kind.ENCRYPTED_MEDIA : classify(target);
        $active.getAllowed().put(target, kind);
        String it = $active.getQuality().get($url);
        if (it != null) {
            $active.getQuality().put(target, it);
        }
        return this$0.localUrl($active, target, kind);
    }

    private static final CharSequence playlist$lambda$9$0(HlsProxyServer this$0, String $url, String $line, Stream $active, MatchResult match) {
        Kind kindClassify;
        Intrinsics.checkNotNullParameter(match, "match");
        String target = resolve($url, (String) match.getGroupValues().get(1));
        if (StringsKt.startsWith$default($line, "#EXT-X-KEY", false, 2, (Object) null) || StringsKt.startsWith$default($line, "#EXT-X-SESSION-KEY", false, 2, (Object) null)) {
            kindClassify = Kind.KEY;
        } else {
            kindClassify = StringsKt.startsWith$default($line, "#EXT-X-MAP", false, 2, (Object) null) ? Kind.INIT : classify(target);
        }
        Kind kind = kindClassify;
        $active.getAllowed().put(target, kind);
        return "URI=\"" + this$0.localUrl($active, target, kind) + "\"";
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$playlist$10, reason: invalid class name */
    /* JADX INFO: compiled from: HlsProxyServer.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/HlsProxyServer$playlist$10.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"})
    @DebugMetadata(f = "HlsProxyServer.kt", l = {311}, nl = {312}, i = {0}, s = {"L$1"}, n = {"target"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$playlist$10", v = 2)
    static final class AnonymousClass10 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private Object L$0;
        private Object L$1;
        private int label;
        private /* synthetic */ List<String> $targets;
        private /* synthetic */ HlsProxyServer this$0;
        private /* synthetic */ Stream $active;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass10(List<String> list, HlsProxyServer $receiver, Stream $active, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$targets = list;
            this.this$0 = $receiver;
            this.$active = $active;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            return new AnonymousClass10(this.$targets, this.this$0, this.$active, continuation);
        }

        private Object invoke(CoroutineScope p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:19:0x00a6 A[Catch: CancellationException -> 0x00ad, Exception -> 0x00b0, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00ad, Exception -> 0x00b0, blocks: (B:9:0x004f, B:12:0x0071, B:19:0x00a6, B:18:0x00a1), top: B:28:0x00a1 }] */
        /* JADX WARN: Code duplicated, block: B:32:0x00b1 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:33:0x0071 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:34:0x006e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:35:0x008f A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0037  */
        /* JADX WARN: Code duplicated, block: B:9:0x004f A[Catch: CancellationException -> 0x00ad, Exception -> 0x00b0, TRY_ENTER, TryCatch #2 {CancellationException -> 0x00ad, Exception -> 0x00b0, blocks: (B:9:0x004f, B:12:0x0071, B:19:0x00a6, B:18:0x00a1), top: B:28:0x00a1 }] */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Throwable] */
        /* JADX WARN: Type inference failed for: r0v15, types: [java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r0v17, types: [java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r0v24, types: [com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer] */
        /* JADX WARN: Type inference failed for: r0v9, types: [java.util.Iterator] */
        /* JADX WARN: Type inference failed for: r10v0 */
        /* JADX WARN: Type inference failed for: r10v1 */
        /* JADX WARN: Type inference failed for: r10v2 */
        /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.Object] */
        public final Object invokeSuspend(Object $result) {
            ?? r0;
            ?? it;
            String target;
            Stream stream;
            Kind kind;
            Object objFetch;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    it = this.$targets.iterator();
                    while (it.hasNext()) {
                        target = (String) it.next();
                        if (this.this$0.stream == this.$active) {
                            r0 = this.this$0;
                            stream = this.$active;
                            kind = this.$active.getAllowed().get(target);
                            if (kind == null) {
                                this.L$0 = it;
                                this.L$1 = SpillingKt.nullOutSpilledVariable(target);
                                this.label = 1;
                                objFetch = r0.fetch(stream, target, kind, (Continuation) this);
                                if (objFetch == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            return Unit.INSTANCE;
                        }
                    }
                    return Unit.INSTANCE;
                case 1:
                    r0 = (Iterator) this.L$0;
                    it = r0;
                    try {
                        ResultKt.throwOnFailure($result);
                        while (it.hasNext()) {
                            target = (String) it.next();
                            if (this.this$0.stream == this.$active) {
                                r0 = this.this$0;
                                stream = this.$active;
                                kind = this.$active.getAllowed().get(target);
                                if (kind == null) {
                                    this.L$0 = it;
                                    this.L$1 = SpillingKt.nullOutSpilledVariable(target);
                                    this.label = 1;
                                    objFetch = r0.fetch(stream, target, kind, (Continuation) this);
                                    if (objFetch == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                return Unit.INSTANCE;
                            }
                        }
                    } catch (CancellationException e) {
                        throw r0;
                    } catch (Exception unused) {
                    }
                    return Unit.INSTANCE;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((CoroutineScope) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static Kind classify(String url) {
        String path = new URI(url).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return StringsKt.endsWith(path, ".m3u8", true) ? Kind.PLAYLIST : Kind.MEDIA;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x009d A[PHI: r0 r1
  0x009d: PHI (r0v18 java.lang.String) = (r0v17 java.lang.String), (r0v23 java.lang.String) binds: [B:15:0x0088, B:17:0x0099] A[DONT_GENERATE, DONT_INLINE]
  0x009d: PHI (r1v15 java.lang.String) = (r1v14 java.lang.String), (r1v17 java.lang.String) binds: [B:15:0x0088, B:17:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    private static String resolve(String parent, String relative) {
        String lowerCase;
        String str;
        URI child = new URI(parent).resolve(relative);
        List listListOf = CollectionsKt.listOf(new String[]{"http", "https"});
        String scheme = child.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        if (!CollectionsKt.contains(listListOf, lowerCase)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (child.getRawQuery() == null && new URI(parent).getRawQuery() != null) {
            String aSCIIString = child.toASCIIString();
            Intrinsics.checkNotNullExpressionValue(aSCIIString, "toASCIIString(...)");
            String strSubstringBefore$default = StringsKt.substringBefore$default(aSCIIString, '#', (String) null, 2, (Object) null);
            String rawQuery = new URI(parent).getRawQuery();
            String it = child.getRawFragment();
            if (it != null) {
                strSubstringBefore$default = strSubstringBefore$default;
                rawQuery = rawQuery;
                str = "#" + it;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            return strSubstringBefore$default + "?" + rawQuery + str;
        }
        String aSCIIString2 = child.toASCIIString();
        Intrinsics.checkNotNullExpressionValue(aSCIIString2, "toASCIIString(...)");
        return aSCIIString2;
    }

    private final String localUrl(Stream active, String url, Kind kind) {
        int port = this.boundPort;
        if (!(port > 0)) {
            throw new IllegalStateException("Cast relay is not listening".toString());
        }
        String endpoint = kind == Kind.PLAYLIST ? "playlist.m3u8" : "segment.ts";
        return "http://" + active.getHost() + ":" + port + "/" + endpoint + "?stream=" + active.getToken() + "&url=" + URLEncoder.encode(url, "UTF-8");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:28:0x00ee  */
    private static ContentType mime(String url, Kind kind) throws NoWhenBranchMatchedException {
        String str;
        ContentType.Companion companion = ContentType.Companion;
        switch (WhenMappings.$EnumSwitchMapping$0[kind.ordinal()]) {
            case 1:
                str = "application/vnd.apple.mpegurl";
                break;
            case 2:
                str = "application/octet-stream";
                break;
            case 3:
                str = "video/mp4";
                break;
            case 4:
            case 5:
                String path = new URI(url).getPath();
                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                String lowerCase = StringsKt.substringAfterLast$default(path, '.', (String) null, 2, (Object) null).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                switch (lowerCase) {
                    case "aac":
                        str = "audio/aac";
                        break;
                    case "m4s":
                        str = "video/iso.segment";
                        break;
                    case "mp3":
                        str = "audio/mpeg";
                        break;
                    case "mp4":
                        str = "video/mp4";
                        break;
                    case "vtt":
                        str = "text/vtt";
                        break;
                    default:
                        str = "video/MP2T";
                        break;
                }
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        return companion.parse(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    public final Object respondBytes(ApplicationCall call, byte[] bytes, ContentType type, boolean head, long length, Continuation<? super Unit> continuation) {
        C00891 c00891;
        MatchResult matchResultMatchEntire;
        String str;
        KType kTypeTypeOf;
        KType kTypeTypeOf2;
        String str2;
        String str3;
        long jCoerceAtMost;
        KType kTypeTypeOf3;
        if (continuation instanceof C00891) {
            C00891 c00892 = (C00891) continuation;
            c00891 = c00892;
            if ((c00892.label & Integer.MIN_VALUE) != 0) {
                c00891.label -= Integer.MIN_VALUE;
            } else {
                c00891 = new C00891(continuation);
            }
        } else {
            c00891 = new C00891(continuation);
        }
        Object $result = c00891.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00891.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                String str4 = head ? null : call.getRequest().getHeaders().get("Range");
                String raw = str4;
                if (str4 != null) {
                    String it = str4;
                    matchResultMatchEntire = new Regex("bytes=(\\d*)-(\\d*)").matchEntire(StringsKt.trim(it).toString());
                } else {
                    matchResultMatchEntire = null;
                }
                MatchResult range = matchResultMatchEntire;
                long start = 0;
                long end = length - 1;
                if (raw != null) {
                    if (range != null) {
                        List groupValues = range.getGroupValues();
                        if (groupValues != null) {
                            str2 = (String) groupValues.get(1);
                        } else {
                            str2 = null;
                        }
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    String first = str2;
                    if (range != null) {
                        List groupValues2 = range.getGroupValues();
                        if (groupValues2 != null) {
                            str3 = (String) groupValues2.get(2);
                        } else {
                            str3 = null;
                        }
                    } else {
                        str3 = null;
                    }
                    if (str3 == null) {
                        str3 = "";
                    }
                    String last = str3;
                    if (first.length() == 0) {
                        Long longOrNull = StringsKt.toLongOrNull(last);
                        long jLongValue = longOrNull != null ? longOrNull.longValue() : 0L;
                        long suffix = jLongValue;
                        start = jLongValue > 0 ? RangesKt.coerceAtLeast(length - suffix, 0L) : length;
                    } else {
                        Long longOrNull2 = StringsKt.toLongOrNull(first);
                        start = longOrNull2 != null ? longOrNull2.longValue() : length;
                        if (last.length() == 0) {
                            jCoerceAtMost = end;
                        } else {
                            Long longOrNull3 = StringsKt.toLongOrNull(last);
                            jCoerceAtMost = longOrNull3 != null ? RangesKt.coerceAtMost(longOrNull3.longValue(), end) : -1L;
                        }
                        end = jCoerceAtMost;
                    }
                    if (range == null || start >= length || end < start) {
                        Object message$iv = new OutgoingContent.NoContent(this, length, call) { // from class: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer.respondBytes.2
                            private final HttpStatusCode status = HttpStatusCode.Companion.getRequestedRangeNotSatisfiable();
                            private final Headers headers;

                            {
                                this.headers = HlsProxyServer.access$relayHeaders(this, "bytes */" + length, call.getRequest().getHeaders().get("Origin"));
                            }

                            public final HttpStatusCode getStatus() {
                                return this.status;
                            }

                            public final Headers getHeaders() {
                                return this.headers;
                            }
                        };
                        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(AnonymousClass2.class);
                        try {
                            kTypeTypeOf3 = Reflection.typeOf(AnonymousClass2.class);
                            break;
                        } catch (Throwable unused) {
                            kTypeTypeOf3 = null;
                        }
                        TypeInfo typeInfo = new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf3);
                        C00891 c00893 = c00891;
                        c00893.L$0 = SpillingKt.nullOutSpilledVariable(call);
                        c00891.L$1 = SpillingKt.nullOutSpilledVariable(bytes);
                        c00891.L$2 = SpillingKt.nullOutSpilledVariable(type);
                        c00891.L$3 = SpillingKt.nullOutSpilledVariable(raw);
                        c00891.L$4 = SpillingKt.nullOutSpilledVariable(range);
                        c00891.L$5 = SpillingKt.nullOutSpilledVariable(first);
                        c00891.L$6 = SpillingKt.nullOutSpilledVariable(last);
                        c00891.L$7 = SpillingKt.nullOutSpilledVariable(call);
                        c00891.L$8 = SpillingKt.nullOutSpilledVariable(message$iv);
                        c00891.Z$0 = head;
                        c00891.J$0 = length;
                        c00891.J$1 = start;
                        c00891.J$2 = end;
                        c00891.label = 1;
                        if (call.respond(message$iv, typeInfo, c00893) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    }
                }
                HttpStatusCode responseStatus = raw == null ? HttpStatusCode.Companion.getOK() : HttpStatusCode.Companion.getPartialContent();
                if (raw == null) {
                    str = null;
                } else {
                    long j = start;
                    str = "bytes " + j + "-" + j + "/" + end;
                }
                String rangeHeader = str;
                if (head) {
                    Object message$iv2 = new OutgoingContent.NoContent(length, type, this, call) { // from class: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer.respondBytes.3
                        private final long contentLength;
                        private final ContentType contentType;
                        private final HttpStatusCode status = HttpStatusCode.Companion.getOK();
                        private final Headers headers;

                        {
                            this.contentLength = length;
                            this.contentType = type;
                            this.headers = HlsProxyServer.relayHeaders$default$57082319(this, null, call.getRequest().getHeaders().get("Origin"), 1);
                        }

                        public final Long getContentLength() {
                            return Long.valueOf(this.contentLength);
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
                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(AnonymousClass3.class);
                    try {
                        kTypeTypeOf2 = Reflection.typeOf(AnonymousClass3.class);
                        break;
                    } catch (Throwable unused2) {
                        kTypeTypeOf2 = null;
                    }
                    TypeInfo typeInfo2 = new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf2);
                    C00891 c00894 = c00891;
                    c00894.L$0 = SpillingKt.nullOutSpilledVariable(call);
                    c00891.L$1 = SpillingKt.nullOutSpilledVariable(bytes);
                    c00891.L$2 = SpillingKt.nullOutSpilledVariable(type);
                    c00891.L$3 = SpillingKt.nullOutSpilledVariable(raw);
                    c00891.L$4 = SpillingKt.nullOutSpilledVariable(range);
                    c00891.L$5 = SpillingKt.nullOutSpilledVariable(responseStatus);
                    c00891.L$6 = SpillingKt.nullOutSpilledVariable(rangeHeader);
                    c00891.L$7 = SpillingKt.nullOutSpilledVariable(call);
                    c00891.L$8 = SpillingKt.nullOutSpilledVariable(message$iv2);
                    c00891.Z$0 = head;
                    c00891.J$0 = length;
                    c00891.J$1 = start;
                    c00891.J$2 = end;
                    c00891.label = 2;
                    if (call.respond(message$iv2, typeInfo2, c00894) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return Unit.INSTANCE;
                }
                byte[] result = raw == null ? bytes : ArraysKt.copyOfRange(bytes, (int) start, ((int) end) + 1);
                Object message$iv3 = new OutgoingContent.ByteArrayContent(result, type, responseStatus, this, rangeHeader, call) { // from class: com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer.respondBytes.4
                    private final long contentLength;
                    private final ContentType contentType;
                    private final HttpStatusCode status;
                    private final Headers headers;
                    private /* synthetic */ byte[] $result;

                    {
                        this.$result = result;
                        this.contentLength = result.length;
                        this.contentType = type;
                        this.status = responseStatus;
                        this.headers = HlsProxyServer.access$relayHeaders(this, rangeHeader, call.getRequest().getHeaders().get("Origin"));
                    }

                    public final Long getContentLength() {
                        return Long.valueOf(this.contentLength);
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
                KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(AnonymousClass4.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(AnonymousClass4.class);
                    break;
                } catch (Throwable unused3) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo3 = new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf);
                C00891 c00895 = c00891;
                c00895.L$0 = SpillingKt.nullOutSpilledVariable(call);
                c00891.L$1 = SpillingKt.nullOutSpilledVariable(bytes);
                c00891.L$2 = SpillingKt.nullOutSpilledVariable(type);
                c00891.L$3 = SpillingKt.nullOutSpilledVariable(raw);
                c00891.L$4 = SpillingKt.nullOutSpilledVariable(range);
                c00891.L$5 = SpillingKt.nullOutSpilledVariable(responseStatus);
                c00891.L$6 = SpillingKt.nullOutSpilledVariable(rangeHeader);
                c00891.L$7 = SpillingKt.nullOutSpilledVariable(result);
                c00891.L$8 = SpillingKt.nullOutSpilledVariable(call);
                c00891.L$9 = SpillingKt.nullOutSpilledVariable(message$iv3);
                c00891.Z$0 = head;
                c00891.J$0 = length;
                c00891.J$1 = start;
                c00891.J$2 = end;
                c00891.label = 3;
                if (call.respond(message$iv3, typeInfo3, c00895) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            case 1:
                long j2 = c00891.J$2;
                long j3 = c00891.J$1;
                long j4 = c00891.J$0;
                boolean z = c00891.Z$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 2:
                long j5 = c00891.J$2;
                long j6 = c00891.J$1;
                long j7 = c00891.J$0;
                boolean z2 = c00891.Z$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            case 3:
                long j8 = c00891.J$2;
                long j9 = c00891.J$1;
                long j10 = c00891.J$0;
                boolean z3 = c00891.Z$0;
                ResultKt.throwOnFailure($result);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0088 A[PHI: r0 r1
  0x0088: PHI (r0v3 io.ktor.util.StringValuesBuilderImpl) = (r0v2 io.ktor.util.StringValuesBuilderImpl), (r0v19 io.ktor.util.StringValuesBuilderImpl) binds: [B:3:0x001e, B:21:0x0084] A[DONT_GENERATE, DONT_INLINE]
  0x0088: PHI (r1v5 java.lang.String) = (r1v4 java.lang.String), (r1v15 java.lang.String) binds: [B:3:0x001e, B:21:0x0084] A[DONT_GENERATE, DONT_INLINE]] */
    private static Headers relayHeaders(String range, String origin) {
        String str;
        Headers.Companion companion = Headers.Companion;
        StringValuesBuilderImpl headersBuilder = new HeadersBuilder(0, 1, (DefaultConstructorMarker) null);
        headersBuilder.append("Accept-Ranges", "bytes");
        StringValuesBuilderImpl stringValuesBuilderImpl = headersBuilder;
        String str2 = "Access-Control-Allow-Origin";
        if (origin == null) {
            str = "*";
        } else {
            stringValuesBuilderImpl = stringValuesBuilderImpl;
            str2 = "Access-Control-Allow-Origin";
            str = origin.length() <= 512 && ((StringsKt.startsWith$default(origin, "https://", false, 2, (Object) null) || StringsKt.startsWith$default(origin, "http://", false, 2, (Object) null)) && !StringsKt.contains$default(origin, '\r', false, 2, (Object) null) && !StringsKt.contains$default(origin, '\n', false, 2, (Object) null)) ? origin : null;
            if (str == null) {
                str = "*";
            }
        }
        stringValuesBuilderImpl.append(str2, str);
        headersBuilder.append("Vary", "Origin");
        headersBuilder.append("Access-Control-Allow-Methods", "GET, HEAD, OPTIONS");
        headersBuilder.append("Access-Control-Allow-Headers", "Range, Content-Type, Accept, Accept-Encoding");
        headersBuilder.append("Access-Control-Expose-Headers", "Content-Length, Content-Range, Accept-Ranges");
        headersBuilder.append("transferMode.dlna.org", "Streaming");
        headersBuilder.append("contentFeatures.dlna.org", "DLNA.ORG_OP=01;DLNA.ORG_CI=0;DLNA.ORG_FLAGS=01700000000000000000000000000000");
        if (range != null) {
            headersBuilder.append("Content-Range", range);
        }
        return headersBuilder.build();
    }

    static /* synthetic */ Headers relayHeaders$default$57082319(HlsProxyServer hlsProxyServer, String str, String str2, int i) {
        return relayHeaders(null, str2);
    }

    private static void resourceHeaders(HttpRequestBuilder $this$resourceHeaders, Stream active, String url, Kind kind) {
        StreamingResourceKind streamingResourceKind;
        StreamingRequestPolicy streamingRequestPolicy = StreamingRequestPolicy.INSTANCE;
        if (kind == Kind.KEY) {
            streamingResourceKind = StreamingResourceKind.ENCRYPTION_KEY;
        } else {
            streamingResourceKind = kind == Kind.PLAYLIST ? StreamingResourceKind.QUALITY_PLAYLIST : StreamingResourceKind.SEGMENT;
        }
        Map<String, String> mapPlaybackResourceHeaders = streamingRequestPolicy.playbackResourceHeaders(url, streamingResourceKind, active.getHeaders(), StreamingClientProfile.MOBILE);
        HttpRequestKt.headers((HttpMessageBuilder) $this$resourceHeaders, (v1) -> {
            return resourceHeaders$lambda$0(r1, v1);
        });
    }

    private static final Unit resourceHeaders$lambda$0(Map $policy, HeadersBuilder $this$headers) {
        Intrinsics.checkNotNullParameter($this$headers, "$this$headers");
        LinkedHashMap result$iv = new LinkedHashMap();
        for (Map.Entry entry$iv : $policy.entrySet()) {
            String it = (String) entry$iv.getKey();
            Set of = SetsKt.setOf(new String[]{"host", "connection", "accept-encoding", "content-length", "range"});
            String lowerCase = it.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (!of.contains(lowerCase)) {
                result$iv.put(entry$iv.getKey(), entry$iv.getValue());
            }
        }
        for (Map.Entry entry : result$iv.entrySet()) {
            String k = (String) entry.getKey();
            String v = (String) entry.getValue();
            $this$headers.append(k, v);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:101:0x067e A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0739  */
    /* JADX WARN: Code duplicated, block: B:112:0x079e A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0819  */
    /* JADX WARN: Code duplicated, block: B:122:0x0874 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x08d6  */
    /* JADX WARN: Code duplicated, block: B:130:0x0912 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TRY_LEAVE, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x0973  */
    /* JADX WARN: Code duplicated, block: B:140:0x09b6 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x0a51  */
    /* JADX WARN: Code duplicated, block: B:151:0x0aa4  */
    /* JADX WARN: Code duplicated, block: B:153:0x0aa8 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0adc  */
    /* JADX WARN: Code duplicated, block: B:160:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:163:0x0b46  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Code duplicated, block: B:87:0x0640 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x0649  */
    /* JADX WARN: Code duplicated, block: B:91:0x0653 A[Catch: CancellationException -> 0x0b86, Exception -> 0x0b8a, TryCatch #10 {CancellationException -> 0x0b86, Exception -> 0x0b8a, blocks: (B:42:0x032f, B:44:0x0337, B:46:0x0342, B:48:0x034e, B:52:0x0368, B:54:0x0370, B:55:0x038a, B:57:0x0398, B:63:0x0459, B:65:0x045d, B:71:0x04e7, B:73:0x04eb, B:80:0x0627, B:87:0x0640, B:91:0x0653, B:93:0x065b, B:97:0x066c, B:99:0x0676, B:101:0x067e, B:102:0x0698, B:104:0x06a6, B:110:0x079a, B:112:0x079e, B:118:0x0868, B:83:0x0632, B:120:0x086c, B:122:0x0874, B:129:0x090c, B:138:0x09ac, B:140:0x09b6, B:141:0x09d0, B:143:0x09de, B:149:0x0aa0, B:153:0x0aa8, B:155:0x0ab8, B:157:0x0acd, B:161:0x0ae1, B:130:0x0912, B:137:0x09a9, B:62:0x0454, B:70:0x04e2, B:79:0x0620, B:109:0x0795, B:117:0x0863, B:128:0x0905, B:136:0x09a2, B:148:0x0a9b, B:166:0x0b7e), top: B:213:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x0659  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0c3f: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('url' java.lang.String)]), block:B:181:0x0c0a */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0d8c: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('url' java.lang.String)]), block:B:190:0x0d57 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0b94: MOVE (r1 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('kind' com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind)])
, block:B:174:0x0b94 */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0c49: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('kind' com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind)])
, block:B:181:0x0c0a */
    /* JADX WARN: Not initialized variable reg: 17, insn: 0x0d96: MOVE (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r17 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('kind' com.darkdeveloper.kawaiianimes.data.cast.HlsProxyServer$Kind)])
, block:B:190:0x0d57 */
    /* JADX WARN: Type inference failed for: r0v102, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v466, types: [io.ktor.client.statement.HttpResponse] */
    /* JADX WARN: Type inference failed for: r0v55, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r20v2 */
    /* JADX WARN: Type inference failed for: r20v5 */
    /* JADX WARN: Type inference failed for: r20v7 */
    public final Object serve(ApplicationCall call, boolean head, Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        C00901 c00901;
        KType kTypeTypeOf;
        String url;
        Kind kind;
        KType kTypeTypeOf2;
        String url2;
        Kind kind2;
        Kind kind3;
        ?? r20;
        Kind kind4;
        String url3;
        Object objFetch;
        byte[] bArr;
        byte[] bytes;
        ApplicationCall applicationCall;
        ContentType contentTypeMime;
        boolean z;
        String it;
        ApplicationCall $this$respond$iv;
        Object message$iv;
        KType kTypeTypeOf3;
        TypeInfo typeInfo;
        C00901 c00902;
        Object objPlaylist$default$539cc487$87bbb83;
        ?? r0;
        Long lContentLength;
        Long length;
        HttpStatusCode status;
        ContentType contentTypeMime2;
        long jLongValue;
        C00901 c00903;
        ApplicationCall $this$respond$iv2;
        Object message$iv2;
        KType kTypeTypeOf4;
        TypeInfo typeInfo2;
        C00901 c00904;
        byte[] cached;
        Object objExecute;
        KType kTypeTypeOf5;
        KType kTypeTypeOf6;
        KType kTypeTypeOf7;
        if (continuation instanceof C00901) {
            C00901 c00905 = (C00901) continuation;
            c00901 = c00905;
            if ((c00905.label & Integer.MIN_VALUE) != 0) {
                c00901.label -= Integer.MIN_VALUE;
            } else {
                c00901 = new C00901(continuation);
            }
        } else {
            c00901 = new C00901(continuation);
        }
        Object $result = c00901.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r1 = c00901.label;
        try {
            try {
                switch (r1) {
                    case 0:
                        ResultKt.throwOnFailure($result);
                        Continuation<? super Unit> continuation2 = this.stream;
                        continuation = continuation2;
                        if (continuation2 == null || !Intrinsics.areEqual(call.getRequest().getQueryParameters().get("stream"), continuation.getToken())) {
                            HttpStatusCode status$iv = HttpStatusCode.Companion.getGone();
                            call.getResponse().status(status$iv);
                            KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(String.class);
                            try {
                                kTypeTypeOf5 = Reflection.typeOf(String.class);
                                break;
                            } catch (Throwable unused) {
                                kTypeTypeOf5 = null;
                            }
                            TypeInfo typeInfo3 = new TypeInfo(orCreateKotlinClass, false, kTypeTypeOf5);
                            C00901 c00906 = c00901;
                            c00906.L$0 = SpillingKt.nullOutSpilledVariable(call);
                            c00901.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(call);
                            c00901.L$3 = SpillingKt.nullOutSpilledVariable(status$iv);
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable("Inactive cast stream");
                            c00901.L$5 = SpillingKt.nullOutSpilledVariable(call);
                            c00901.L$6 = SpillingKt.nullOutSpilledVariable("Inactive cast stream");
                            c00901.Z$0 = head;
                            c00901.label = 1;
                            if (call.respond("Inactive cast stream", typeInfo3, c00906) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        String url4 = call.getRequest().getQueryParameters().get("url");
                        if (url4 == null) {
                            url4 = continuation.getUrl();
                        }
                        url3 = url4;
                        Kind kind5 = continuation.getAllowed().get(url3);
                        kind4 = kind5;
                        if (kind5 != null) {
                            continuation.getReceiverRequests().incrementAndGet();
                            if (head && kind4 != Kind.PLAYLIST) {
                                byte[] bArrCached = continuation.cached(url3);
                                if (bArrCached == null) {
                                    byte[] it2 = readLocalResource(url3, kind4);
                                    if (it2 != null) {
                                        continuation.retain(url3, it2);
                                        bArrCached = it2;
                                    } else {
                                        bArrCached = null;
                                    }
                                }
                                cached = bArrCached;
                                if (bArrCached != null) {
                                    if (this.stream == continuation) {
                                        ContentType contentTypeMime3 = mime(url3, kind4);
                                        long length2 = cached.length;
                                        C00901 c00907 = c00901;
                                        c00907.L$0 = call;
                                        c00901.L$1 = continuation;
                                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                        c00901.L$3 = kind4;
                                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                        c00901.Z$0 = head;
                                        c00901.label = 4;
                                        if (respondBytes(call, new byte[0], contentTypeMime3, true, length2, c00907) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    Object message$iv3 = HttpStatusCode.Companion.getGone();
                                    KClass orCreateKotlinClass2 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                                    try {
                                        kTypeTypeOf6 = Reflection.typeOf(HttpStatusCode.class);
                                        break;
                                    } catch (Throwable unused2) {
                                        kTypeTypeOf6 = null;
                                    }
                                    TypeInfo typeInfo4 = new TypeInfo(orCreateKotlinClass2, false, kTypeTypeOf6);
                                    C00901 c00908 = c00901;
                                    c00908.L$0 = call;
                                    c00901.L$1 = continuation;
                                    c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                    c00901.L$3 = kind4;
                                    c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                    c00901.L$5 = SpillingKt.nullOutSpilledVariable(call);
                                    c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv3);
                                    c00901.Z$0 = head;
                                    c00901.label = 3;
                                    if (call.respond(message$iv3, typeInfo4, c00908) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                HttpClient $this$head$iv = this.httpClient;
                                HttpRequestBuilder builder$iv$iv = new HttpRequestBuilder();
                                builder$iv$iv.setMethod(HttpMethod.Head);
                                HttpRequestKt.url(builder$iv$iv, url3);
                                resourceHeaders(builder$iv$iv, continuation, url3, kind4);
                                builder$iv$iv.setMethod(HttpMethod.Head);
                                HttpStatement httpStatement = new HttpStatement(builder$iv$iv, $this$head$iv);
                                C00901 c00909 = c00901;
                                c00909.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = url3;
                                c00901.L$3 = kind4;
                                c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$head$iv);
                                c00901.L$6 = SpillingKt.nullOutSpilledVariable(url3);
                                c00901.L$7 = SpillingKt.nullOutSpilledVariable($this$head$iv);
                                c00901.L$8 = SpillingKt.nullOutSpilledVariable(builder$iv$iv);
                                c00901.L$9 = SpillingKt.nullOutSpilledVariable($this$head$iv);
                                c00901.L$10 = SpillingKt.nullOutSpilledVariable(builder$iv$iv);
                                c00901.Z$0 = head;
                                c00901.label = 5;
                                objExecute = httpStatement.execute(c00909);
                                if (objExecute == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                r1 = (HttpResponse) objExecute;
                                r20 = r1;
                                r0 = r20;
                                if (r0 != 0) {
                                    lContentLength = HttpMessagePropertiesKt.contentLength((HttpMessage) r0);
                                } else {
                                    lContentLength = null;
                                }
                                length = lContentLength;
                                if (r0 != 0) {
                                    status = r0.getStatus();
                                } else {
                                    status = null;
                                }
                                if (Intrinsics.areEqual(status, HttpStatusCode.Companion.getOK()) && length != null && length.longValue() > 0) {
                                    if (this.stream != continuation) {
                                        contentTypeMime2 = mime(url3, kind4);
                                        jLongValue = length.longValue();
                                        c00903 = c00901;
                                        c00903.L$0 = call;
                                        c00901.L$1 = continuation;
                                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                        c00901.L$3 = kind4;
                                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                        c00901.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                                        c00901.L$6 = SpillingKt.nullOutSpilledVariable(length);
                                        c00901.L$7 = null;
                                        c00901.L$8 = null;
                                        c00901.L$9 = null;
                                        c00901.L$10 = null;
                                        c00901.Z$0 = head;
                                        c00901.label = 7;
                                        if (respondBytes(call, new byte[0], contentTypeMime2, true, jLongValue, c00903) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    $this$respond$iv2 = call;
                                    message$iv2 = HttpStatusCode.Companion.getGone();
                                    KClass orCreateKotlinClass3 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                                    try {
                                        kTypeTypeOf4 = Reflection.typeOf(HttpStatusCode.class);
                                        break;
                                    } catch (Throwable unused3) {
                                        kTypeTypeOf4 = null;
                                    }
                                    typeInfo2 = new TypeInfo(orCreateKotlinClass3, false, kTypeTypeOf4);
                                    c00904 = c00901;
                                    c00904.L$0 = call;
                                    c00901.L$1 = continuation;
                                    c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                    c00901.L$3 = kind4;
                                    c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                    c00901.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                                    c00901.L$6 = SpillingKt.nullOutSpilledVariable(length);
                                    c00901.L$7 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                                    c00901.L$8 = SpillingKt.nullOutSpilledVariable(message$iv2);
                                    c00901.L$9 = null;
                                    c00901.L$10 = null;
                                    c00901.Z$0 = head;
                                    c00901.label = 6;
                                    if ($this$respond$iv2.respond(message$iv2, typeInfo2, c00904) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            if (kind4 != Kind.PLAYLIST) {
                                C00901 c009010 = c00901;
                                c009010.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = url3;
                                c00901.L$3 = kind4;
                                c00901.L$4 = null;
                                c00901.L$5 = null;
                                c00901.L$6 = null;
                                c00901.L$7 = null;
                                c00901.L$8 = null;
                                c00901.L$9 = null;
                                c00901.L$10 = null;
                                c00901.Z$0 = head;
                                c00901.label = 9;
                                objFetch = fetch(continuation, url3, kind4, c009010);
                                if (objFetch == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                bArr = (byte[]) objFetch;
                                bytes = bArr;
                                if (this.stream != continuation) {
                                    if (!head) {
                                        this._quality.setValue(it);
                                        Unit unit = Unit.INSTANCE;
                                    }
                                    applicationCall = call;
                                    contentTypeMime = mime(url3, kind4);
                                    if (head) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    c00901.L$0 = call;
                                    c00901.L$1 = continuation;
                                    c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                    c00901.L$3 = kind4;
                                    c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                                    c00901.Z$0 = head;
                                    c00901.label = 11;
                                    if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    return Unit.INSTANCE;
                                }
                                $this$respond$iv = call;
                                message$iv = HttpStatusCode.Companion.getGone();
                                KClass orCreateKotlinClass4 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                                kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                                typeInfo = new TypeInfo(orCreateKotlinClass4, false, kTypeTypeOf3);
                                c00902 = c00901;
                                c00902.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                c00901.L$3 = kind4;
                                c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                                c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                                c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                                c00901.Z$0 = head;
                                c00901.label = 10;
                                if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            c00901.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = url3;
                            c00901.L$3 = kind4;
                            c00901.L$4 = null;
                            c00901.L$5 = null;
                            c00901.L$6 = null;
                            c00901.L$7 = null;
                            c00901.L$8 = null;
                            c00901.L$9 = null;
                            c00901.L$10 = null;
                            c00901.Z$0 = head;
                            c00901.label = 8;
                            objPlaylist$default$539cc487$87bbb83 = playlist$default$539cc487$87bbb83(this, continuation, url3, 0, c00901, 4);
                            if (objPlaylist$default$539cc487$87bbb83 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bArr = (byte[]) objPlaylist$default$539cc487$87bbb83;
                            bytes = bArr;
                            if (this.stream != continuation) {
                                if (!head && (it = continuation.getQuality().get(url3)) != null) {
                                    this._quality.setValue(it);
                                    Unit unit2 = Unit.INSTANCE;
                                }
                                applicationCall = call;
                                contentTypeMime = mime(url3, kind4);
                                if (head) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c00901.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                c00901.L$3 = kind4;
                                c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                                c00901.Z$0 = head;
                                c00901.label = 11;
                                if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            $this$respond$iv = call;
                            message$iv = HttpStatusCode.Companion.getGone();
                            KClass orCreateKotlinClass5 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                            try {
                                kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                                break;
                            } catch (Throwable unused4) {
                                kTypeTypeOf3 = null;
                            }
                            typeInfo = new TypeInfo(orCreateKotlinClass5, false, kTypeTypeOf3);
                            c00902 = c00901;
                            c00902.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                            c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                            c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                            c00901.Z$0 = head;
                            c00901.label = 10;
                            if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        HttpStatusCode status$iv2 = HttpStatusCode.Companion.getForbidden();
                        call.getResponse().status(status$iv2);
                        KClass orCreateKotlinClass6 = Reflection.getOrCreateKotlinClass(String.class);
                        try {
                            kTypeTypeOf7 = Reflection.typeOf(String.class);
                            break;
                        } catch (Throwable unused5) {
                            kTypeTypeOf7 = null;
                        }
                        TypeInfo typeInfo5 = new TypeInfo(orCreateKotlinClass6, false, kTypeTypeOf7);
                        C00901 c009011 = c00901;
                        c009011.L$0 = SpillingKt.nullOutSpilledVariable(call);
                        c00901.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                        c00901.L$3 = SpillingKt.nullOutSpilledVariable(kind4);
                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(call);
                        c00901.L$5 = SpillingKt.nullOutSpilledVariable(status$iv2);
                        c00901.L$6 = SpillingKt.nullOutSpilledVariable("Resource not in active playlist");
                        c00901.L$7 = SpillingKt.nullOutSpilledVariable(call);
                        c00901.L$8 = SpillingKt.nullOutSpilledVariable("Resource not in active playlist");
                        c00901.Z$0 = head;
                        c00901.label = 2;
                        if (call.respond("Resource not in active playlist", typeInfo5, c009011) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 1:
                        boolean z2 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 2:
                        boolean z3 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 3:
                        boolean z4 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 4:
                        boolean z5 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 5:
                        head = c00901.Z$0;
                        cached = (byte[]) c00901.L$4;
                        kind4 = (Kind) c00901.L$3;
                        url3 = (String) c00901.L$2;
                        continuation = (Stream) c00901.L$1;
                        call = (ApplicationCall) c00901.L$0;
                        ResultKt.throwOnFailure($result);
                        objExecute = $result;
                        r1 = (HttpResponse) objExecute;
                        r20 = r1;
                        r0 = r20;
                        if (r0 != 0) {
                            lContentLength = HttpMessagePropertiesKt.contentLength((HttpMessage) r0);
                        } else {
                            lContentLength = null;
                        }
                        length = lContentLength;
                        if (r0 != 0) {
                            status = r0.getStatus();
                        } else {
                            status = null;
                        }
                        if (Intrinsics.areEqual(status, HttpStatusCode.Companion.getOK())) {
                            if (this.stream != continuation) {
                                contentTypeMime2 = mime(url3, kind4);
                                jLongValue = length.longValue();
                                c00903 = c00901;
                                c00903.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                c00901.L$3 = kind4;
                                c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                                c00901.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                                c00901.L$6 = SpillingKt.nullOutSpilledVariable(length);
                                c00901.L$7 = null;
                                c00901.L$8 = null;
                                c00901.L$9 = null;
                                c00901.L$10 = null;
                                c00901.Z$0 = head;
                                c00901.label = 7;
                                if (respondBytes(call, new byte[0], contentTypeMime2, true, jLongValue, c00903) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            $this$respond$iv2 = call;
                            message$iv2 = HttpStatusCode.Companion.getGone();
                            KClass orCreateKotlinClass7 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                            kTypeTypeOf4 = Reflection.typeOf(HttpStatusCode.class);
                            typeInfo2 = new TypeInfo(orCreateKotlinClass7, false, kTypeTypeOf4);
                            c00904 = c00901;
                            c00904.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(cached);
                            c00901.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                            c00901.L$6 = SpillingKt.nullOutSpilledVariable(length);
                            c00901.L$7 = SpillingKt.nullOutSpilledVariable($this$respond$iv2);
                            c00901.L$8 = SpillingKt.nullOutSpilledVariable(message$iv2);
                            c00901.L$9 = null;
                            c00901.L$10 = null;
                            c00901.Z$0 = head;
                            c00901.label = 6;
                            if ($this$respond$iv2.respond(message$iv2, typeInfo2, c00904) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        if (kind4 != Kind.PLAYLIST) {
                            c00901.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = url3;
                            c00901.L$3 = kind4;
                            c00901.L$4 = null;
                            c00901.L$5 = null;
                            c00901.L$6 = null;
                            c00901.L$7 = null;
                            c00901.L$8 = null;
                            c00901.L$9 = null;
                            c00901.L$10 = null;
                            c00901.Z$0 = head;
                            c00901.label = 8;
                            objPlaylist$default$539cc487$87bbb83 = playlist$default$539cc487$87bbb83(this, continuation, url3, 0, c00901, 4);
                            if (objPlaylist$default$539cc487$87bbb83 == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            bArr = (byte[]) objPlaylist$default$539cc487$87bbb83;
                            bytes = bArr;
                            if (this.stream != continuation) {
                                if (!head) {
                                    this._quality.setValue(it);
                                    Unit unit3 = Unit.INSTANCE;
                                }
                                applicationCall = call;
                                contentTypeMime = mime(url3, kind4);
                                if (head) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c00901.L$0 = call;
                                c00901.L$1 = continuation;
                                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                                c00901.L$3 = kind4;
                                c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                                c00901.Z$0 = head;
                                c00901.label = 11;
                                if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                return Unit.INSTANCE;
                            }
                            $this$respond$iv = call;
                            message$iv = HttpStatusCode.Companion.getGone();
                            KClass orCreateKotlinClass8 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                            kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                            typeInfo = new TypeInfo(orCreateKotlinClass8, false, kTypeTypeOf3);
                            c00902 = c00901;
                            c00902.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                            c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                            c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                            c00901.Z$0 = head;
                            c00901.label = 10;
                            if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        C00901 c009012 = c00901;
                        c009012.L$0 = call;
                        c00901.L$1 = continuation;
                        c00901.L$2 = url3;
                        c00901.L$3 = kind4;
                        c00901.L$4 = null;
                        c00901.L$5 = null;
                        c00901.L$6 = null;
                        c00901.L$7 = null;
                        c00901.L$8 = null;
                        c00901.L$9 = null;
                        c00901.L$10 = null;
                        c00901.Z$0 = head;
                        c00901.label = 9;
                        objFetch = fetch(continuation, url3, kind4, c009012);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bArr = (byte[]) objFetch;
                        bytes = bArr;
                        if (this.stream != continuation) {
                            if (!head) {
                                this._quality.setValue(it);
                                Unit unit4 = Unit.INSTANCE;
                            }
                            applicationCall = call;
                            contentTypeMime = mime(url3, kind4);
                            if (head) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c00901.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                            c00901.Z$0 = head;
                            c00901.label = 11;
                            if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        $this$respond$iv = call;
                        message$iv = HttpStatusCode.Companion.getGone();
                        KClass orCreateKotlinClass9 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                        kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                        typeInfo = new TypeInfo(orCreateKotlinClass9, false, kTypeTypeOf3);
                        c00902 = c00901;
                        c00902.L$0 = call;
                        c00901.L$1 = continuation;
                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                        c00901.L$3 = kind4;
                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                        c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                        c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                        c00901.Z$0 = head;
                        c00901.label = 10;
                        if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 6:
                        boolean z6 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 7:
                        boolean z7 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 8:
                        head = c00901.Z$0;
                        kind4 = (Kind) c00901.L$3;
                        url3 = (String) c00901.L$2;
                        continuation = (Stream) c00901.L$1;
                        call = (ApplicationCall) c00901.L$0;
                        ResultKt.throwOnFailure($result);
                        objPlaylist$default$539cc487$87bbb83 = $result;
                        bArr = (byte[]) objPlaylist$default$539cc487$87bbb83;
                        bytes = bArr;
                        if (this.stream != continuation) {
                            if (!head) {
                                this._quality.setValue(it);
                                Unit unit5 = Unit.INSTANCE;
                            }
                            applicationCall = call;
                            contentTypeMime = mime(url3, kind4);
                            if (head) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c00901.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                            c00901.Z$0 = head;
                            c00901.label = 11;
                            if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        $this$respond$iv = call;
                        message$iv = HttpStatusCode.Companion.getGone();
                        KClass orCreateKotlinClass10 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                        kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                        typeInfo = new TypeInfo(orCreateKotlinClass10, false, kTypeTypeOf3);
                        c00902 = c00901;
                        c00902.L$0 = call;
                        c00901.L$1 = continuation;
                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                        c00901.L$3 = kind4;
                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                        c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                        c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                        c00901.Z$0 = head;
                        c00901.label = 10;
                        if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 9:
                        head = c00901.Z$0;
                        kind4 = (Kind) c00901.L$3;
                        url3 = (String) c00901.L$2;
                        continuation = (Stream) c00901.L$1;
                        call = (ApplicationCall) c00901.L$0;
                        ResultKt.throwOnFailure($result);
                        objFetch = $result;
                        bArr = (byte[]) objFetch;
                        bytes = bArr;
                        if (this.stream != continuation) {
                            if (!head) {
                                this._quality.setValue(it);
                                Unit unit6 = Unit.INSTANCE;
                            }
                            applicationCall = call;
                            contentTypeMime = mime(url3, kind4);
                            if (head) {
                                z = true;
                            } else {
                                z = false;
                            }
                            c00901.L$0 = call;
                            c00901.L$1 = continuation;
                            c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                            c00901.L$3 = kind4;
                            c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                            c00901.Z$0 = head;
                            c00901.label = 11;
                            if (respondBytes(applicationCall, bytes, contentTypeMime, z, bytes.length, c00901) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            return Unit.INSTANCE;
                        }
                        $this$respond$iv = call;
                        message$iv = HttpStatusCode.Companion.getGone();
                        KClass orCreateKotlinClass11 = Reflection.getOrCreateKotlinClass(HttpStatusCode.class);
                        kTypeTypeOf3 = Reflection.typeOf(HttpStatusCode.class);
                        typeInfo = new TypeInfo(orCreateKotlinClass11, false, kTypeTypeOf3);
                        c00902 = c00901;
                        c00902.L$0 = call;
                        c00901.L$1 = continuation;
                        c00901.L$2 = SpillingKt.nullOutSpilledVariable(url3);
                        c00901.L$3 = kind4;
                        c00901.L$4 = SpillingKt.nullOutSpilledVariable(bytes);
                        c00901.L$5 = SpillingKt.nullOutSpilledVariable($this$respond$iv);
                        c00901.L$6 = SpillingKt.nullOutSpilledVariable(message$iv);
                        c00901.Z$0 = head;
                        c00901.label = 10;
                        if ($this$respond$iv.respond(message$iv, typeInfo, c00902) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return Unit.INSTANCE;
                    case 10:
                        boolean z8 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 11:
                        boolean z9 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 12:
                        boolean z10 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    case 13:
                        boolean z11 = c00901.Z$0;
                        ResultKt.throwOnFailure($result);
                        return Unit.INSTANCE;
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (CancellationException e) {
                throw r1;
            } catch (Exception unused6) {
                r20 = 0;
            }
        } catch (CancellationException e2) {
            throw r1;
        } catch (Exception e3) {
            Function1<? super String, Unit> function1 = this.onDiagnostic;
            if (function1 != null) {
                String lowerCase = kind3.name().toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                function1.invoke("Cast " + lowerCase + " failed: " + e3.getClass().getSimpleName());
                Unit unit7 = Unit.INSTANCE;
            }
            if (this.stream != continuation) {
                HttpStatusCode status$iv3 = HttpStatusCode.Companion.getGone();
                call.getResponse().status(status$iv3);
                KClass orCreateKotlinClass12 = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kTypeTypeOf2 = Reflection.typeOf(String.class);
                } catch (Throwable unused7) {
                    kTypeTypeOf2 = null;
                }
                TypeInfo typeInfo6 = new TypeInfo(orCreateKotlinClass12, false, kTypeTypeOf2);
                C00901 c009013 = c00901;
                c009013.L$0 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url2);
                c00901.L$3 = SpillingKt.nullOutSpilledVariable(kind2);
                c00901.L$4 = SpillingKt.nullOutSpilledVariable(e3);
                c00901.L$5 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$6 = SpillingKt.nullOutSpilledVariable(status$iv3);
                c00901.L$7 = SpillingKt.nullOutSpilledVariable("Inactive cast stream");
                c00901.L$8 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$9 = SpillingKt.nullOutSpilledVariable("Inactive cast stream");
                c00901.L$10 = null;
                c00901.Z$0 = head;
                c00901.label = 12;
                if (call.respond("Inactive cast stream", typeInfo6, c009013) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                HttpStatusCode status$iv4 = HttpStatusCode.Companion.getBadGateway();
                call.getResponse().status(status$iv4);
                KClass orCreateKotlinClass13 = Reflection.getOrCreateKotlinClass(String.class);
                try {
                    kTypeTypeOf = Reflection.typeOf(String.class);
                } catch (Throwable unused8) {
                    kTypeTypeOf = null;
                }
                TypeInfo typeInfo7 = new TypeInfo(orCreateKotlinClass13, false, kTypeTypeOf);
                C00901 c009014 = c00901;
                c009014.L$0 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$1 = SpillingKt.nullOutSpilledVariable(continuation);
                c00901.L$2 = SpillingKt.nullOutSpilledVariable(url);
                c00901.L$3 = SpillingKt.nullOutSpilledVariable(kind);
                c00901.L$4 = SpillingKt.nullOutSpilledVariable(e3);
                c00901.L$5 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$6 = SpillingKt.nullOutSpilledVariable(status$iv4);
                c00901.L$7 = SpillingKt.nullOutSpilledVariable("Cast upstream unavailable");
                c00901.L$8 = SpillingKt.nullOutSpilledVariable(call);
                c00901.L$9 = SpillingKt.nullOutSpilledVariable("Cast upstream unavailable");
                c00901.L$10 = null;
                c00901.Z$0 = head;
                c00901.label = 13;
                if (call.respond("Cast upstream unavailable", typeInfo7, c009014) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
    }

    public final synchronized void start() throws Throwable {
        Iterator it;
        Object obj;
        Unit unit;
        if (this.server != null) {
            return;
        }
        CoroutineScope scope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()).plus((CoroutineExceptionHandler) new HlsProxyServer$start$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, this)));
        Ref.ObjectRef candidate = new Ref.ObjectRef();
        try {
            candidate.element = EmbeddedServerKt.embeddedServer$default(scope, CIO.INSTANCE, this.requestedPort, "0.0.0.0", (List) null, (CoroutineContext) null, new C00911(null), 24, (Object) null);
            ((EmbeddedServer) candidate.element).start(false);
            int actualPort = ((Number) BuildersKt.runBlockingK$default((CoroutineContext) null, new HlsProxyServer$start$actualPort$1(candidate, null), 1, (Object) null)).intValue();
            if (!(actualPort > 0)) {
                throw new IllegalStateException("Cast relay did not bind a listening port".toString());
            }
            this.boundPort = actualPort;
            this.engineScope = scope;
            this.server = (EmbeddedServer) candidate.element;
        } catch (Exception e) {
            try {
                Result.Companion companion = Result.Companion;
                EmbeddedServer embeddedServer = (EmbeddedServer) candidate.element;
                if (embeddedServer != null) {
                    embeddedServer.stop(0L, 500L);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.constructor-impl(unit);
                while (true) {
                    if (!it.hasNext()) {
                        obj = null;
                        break;
                    }
                    Object element$iv = it.next();
                    if (!(((Throwable) element$iv) instanceof CancellationException)) {
                        obj = element$iv;
                        break;
                    }
                }
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                Result.constructor-impl(ResultKt.createFailure(th));
            }
            CoroutineScopeKt.cancel$default(scope, (CancellationException) null, 1, (Object) null);
            this.boundPort = 0;
            it = SequencesKt.generateSequence(e, HlsProxyServer::start$lambda$3).iterator();
            Exception exc = (Throwable) obj;
            if (exc == null) {
                exc = e;
            }
            Throwable cause = exc;
            if (!(exc instanceof CancellationException)) {
                throw new IOException("Unable to start Cast relay", cause);
            }
            throw cause;
        }
    }
}
