/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.ktor.client.HttpClient
 *  io.ktor.client.HttpClientConfig
 *  io.ktor.client.HttpClientKt
 *  io.ktor.client.engine.HttpClientEngineFactory
 *  io.ktor.client.engine.okhttp.OkHttp
 *  io.ktor.client.engine.okhttp.OkHttpConfig
 *  io.ktor.client.request.HttpRequestBuilder
 *  io.ktor.client.request.HttpRequestKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.client.statement.ReadersKt
 *  io.ktor.http.HeadersBuilder
 *  io.ktor.http.HttpMessage
 *  io.ktor.http.HttpMessageBuilder
 *  io.ktor.http.HttpMessagePropertiesKt
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.server.application.Application
 *  io.ktor.server.cio.CIO
 *  io.ktor.server.engine.ApplicationEngineFactory
 *  io.ktor.server.engine.EmbeddedServer
 *  io.ktor.server.engine.EmbeddedServerKt
 *  io.ktor.server.routing.Route
 *  io.ktor.server.routing.Routing
 *  io.ktor.server.routing.RoutingBuilderKt
 *  io.ktor.server.routing.RoutingContext
 *  io.ktor.server.routing.RoutingRootKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.internal.ProgressionUtilKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  okhttp3.ConnectionPool
 *  okhttp3.OkHttpClient
 *  okhttp3.Protocol
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.HlsPlaylistSupport;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import com.darkdeveloper.kawaiianimes.di.PlatformHttpClient_desktopKt;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopEpisodeCache;
import com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy;
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
import io.ktor.client.engine.HttpClientEngineFactory;
import io.ktor.client.engine.okhttp.OkHttp;
import io.ktor.client.engine.okhttp.OkHttpConfig;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.client.statement.ReadersKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.HttpMessage;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMessagePropertiesKt;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.server.application.Application;
import io.ktor.server.cio.CIO;
import io.ktor.server.engine.ApplicationEngineFactory;
import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.Routing;
import io.ktor.server.routing.RoutingBuilderKt;
import io.ktor.server.routing.RoutingContext;
import io.ktor.server.routing.RoutingRootKt;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Serializable;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import okhttp3.ConnectionPool;
import okhttp3.OkHttpClient;
import okhttp3.Protocol;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 S2\u00020\u0001:\u0005STUVWB\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003J0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u0018H\u0082@\u00a2\u0006\u0002\u0010+J&\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bH\u0082@\u00a2\u0006\u0002\u0010-J$\u0010.\u001a\u00020\u00122\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e002\b\b\u0002\u00101\u001a\u00020\u0018J\u000e\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000eJ\u0006\u00104\u001a\u00020\u0012J\f\u00105\u001a\u00020\u0018*\u000206H\u0002J\u0018\u00107\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000bH\u0002J\u001a\u00108\u001a\u0004\u0018\u0001092\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000eH\u0002J \u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010<\u001a\u000209H\u0002J(\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020(2\u0006\u0010<\u001a\u0002092\u0006\u0010?\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002J\f\u0010@\u001a\u00020\u0018*\u000206H\u0002J\u0006\u0010A\u001a\u00020\u0012J\u0006\u0010B\u001a\u00020\u0012J4\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020\u00182\b\b\u0002\u0010H\u001a\u00020IH\u0002J*\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020\u0018H\u0002J\u0018\u0010L\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0002J \u0010M\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u0018H\u0002J0\u0010O\u001a\u00020\u0012*\u00020P2\u0006\u0010Q\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e00H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0007X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R7\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u000e\u00a2\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u00188F\u00a2\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\t8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00188@X\u0080\u0004\u00a2\u0006\u0006\u001a\u0004\b#\u0010\u001e\u00ca\u0001\f\bY\u0012\b\bZ\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006X"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "server", "Lio/ktor/server/engine/EmbeddedServer;", "currentPort", "", "source", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;", "onSourceFailed", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "message", "", "getOnSourceFailed", "()Lkotlin/jvm/functions/Function1;", "setOnSourceFailed", "(Lkotlin/jvm/functions/Function1;)V", "serverDead", "", "segmentCache", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "httpClient", "Lio/ktor/client/HttpClient;", "isRunning", "()Z", "port", "getPort", "()I", "sourceHasFailed", "getSourceHasFailed$KawaiiAnimesKMP_composeApp", "loadResource", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "url", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "session", "encryptedWithAes128", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUpstream", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHeaders", "headers", "", "repairCache", "proxyUrl", "originalUrl", "start", "isDesktopNetworkUnavailable", "", "markServerDead", "readCached", "", "key", "putCached", "bytes", "isCompleteResource", "resourceKind", "isTransportStream", "isTimeoutFailure", "stop", "release", "rewriteM3u8", "content", "baseUrl", "queryParams", "replaceInheritedQueryParams", "sourceId", "", "resolveUrl", "uri", "rebaseCachedUrlToCurrentBase", "applyInheritedQueryParams", "replaceExisting", "applyHeaders", "Lio/ktor/client/request/HttpRequestBuilder;", "resourceUrl", "sourceHeaders", "Companion", "SourceSession", "ResourceTransfer", "UpstreamBody", "SegmentDiskCache", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,913:1\n102#2,2:914\n104#2:925\n133#2,2:941\n135#2:952\n133#2,2:953\n135#2:964\n71#2,2:975\n73#2:986\n102#2,2:987\n104#2:998\n164#2,2:999\n166#2:1010\n71#2,2:1011\n73#2:1022\n31#3,9:916\n31#3,9:943\n31#3,9:955\n31#3,9:977\n31#3,9:989\n31#3,9:1001\n31#3,9:1013\n1#4:926\n460#5,7:927\n117#6,7:934\n125#6,2:965\n721#7:967\n497#7:968\n722#7,3:969\n295#7,2:972\n51#7:974\n777#8:1023\n873#8,2:1024\n777#8:1026\n873#8,2:1027\n1745#8:1029\n1820#8,3:1030\n777#8:1033\n873#8,2:1034\n777#8:1036\n873#8,2:1037\n1745#8:1039\n1820#8,3:1040\n777#8:1043\n873#8,2:1044\n777#8:1046\n873#8,2:1047\n221#9,2:1049\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy\n*L\n124#1:914,2\n124#1:925\n158#1:941,2\n158#1:952\n169#1:953,2\n169#1:964\n215#1:975,2\n215#1:986\n421#1:987,2\n421#1:998\n455#1:999,2\n455#1:1010\n515#1:1011,2\n515#1:1022\n124#1:916,9\n158#1:943,9\n169#1:955,9\n215#1:977,9\n421#1:989,9\n455#1:1001,9\n515#1:1013,9\n146#1:927,7\n149#1:934,7\n149#1:965,2\n198#1:967\n198#1:968\n198#1:969,3\n198#1:972,2\n198#1:974\n837#1:1023\n837#1:1024,2\n867#1:1026\n867#1:1027,2\n868#1:1029\n868#1:1030,3\n872#1:1033\n872#1:1034,2\n873#1:1036\n873#1:1037,2\n874#1:1039\n874#1:1040,3\n877#1:1043\n877#1:1044,2\n879#1:1046\n879#1:1047,2\n901#1:1049,2\n*E\n"})
public final class DesktopHlsProxy {
    private static final Companion Companion = new Companion(0);
    private final Logger log = Logger.Companion.withTag("DesktopHlsProxy");
    private EmbeddedServer<?, ?> server;
    private int currentPort;
    private volatile SourceSession source = new SourceSession(0L, MapsKt.emptyMap(), false);
    private Function1<? super String, Unit> onSourceFailed;
    private volatile boolean serverDead;
    private final SegmentDiskCache segmentCache = DesktopEpisodeCache.INSTANCE.getCache();
    private final HttpClient httpClient;
    @JvmField
    private static int $stable;
    @Deprecated
    private static int MPEG_TS_PACKET_SIZE = 188;
    @Deprecated
    private static int MPEG_TS_SYNC_BYTE = 71;
    private static final Regex UNSAFE_FILE_NAME;

    /*
     * WARNING - void declaration
     */
    public DesktopHlsProxy() {
        void var2_2;
        Object[] objectArray = new Protocol[2];
        Object[] objectArray2 = objectArray;
        objectArray[0] = Protocol.HTTP_2;
        objectArray2[1] = Protocol.HTTP_1_1;
        OkHttpClient upstreamClient = PlatformHttpClient_desktopKt.createDohAwareOkHttpClient().newBuilder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).callTimeout(90L, TimeUnit.SECONDS).connectionPool(new ConnectionPool(8, 5L, TimeUnit.MINUTES)).protocols(CollectionsKt.listOf((Object[])objectArray2)).build();
        this.httpClient = HttpClientKt.HttpClient((HttpClientEngineFactory)((HttpClientEngineFactory)OkHttp.INSTANCE), arg_0 -> DesktopHlsProxy._init_$lambda$0(upstreamClient, arg_0));
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        objectArray2.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    private Function1<String, Unit> getOnSourceFailed() {
        return this.onSourceFailed;
    }

    /*
     * WARNING - void declaration
     */
    public final void setOnSourceFailed(Function1<? super String, Unit> function1) {
        void var1_1;
        this.onSourceFailed = var1_1;
    }

    public final boolean isRunning() {
        return this.server != null;
    }

    public final int getPort() {
        return this.currentPort;
    }

    public final boolean getSourceHasFailed$KawaiiAnimesKMP_composeApp() {
        return this.serverDead;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object loadResource(String url, StreamingResourceKind kind, SourceSession session, boolean encryptedWithAes128, Continuation<? super UpstreamBody> $completion) {
        if (!($completion instanceof loadResource.1)) ** GOTO lbl-1000
        var12_9 = $completion;
        if ((var12_9.label & -2147483648) != 0) {
            var12_9.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                StreamingResourceKind L$1$5f790d9c;
                SourceSession L$2$5f790d9c;
                ResourceTransfer L$3$5f790d9c;
                Mutex L$4$5f790d9c;
                Object L$5;
                boolean Z$0;
                boolean Z$1;
                int I$0;
                /* synthetic */ Object result;
                private /* synthetic */ DesktopHlsProxy this$0;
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
                    return DesktopHlsProxy.access$loadResource(this.this$0, null, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var6_15 = this;
                try {
                    var7_16 = Result.constructor-impl((Object)new URI(url).getPath());
                }
                catch (Throwable var7_17) {
                    var7_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_17));
                }
                var6_15 = var7_16;
                v0 = (String)(Result.isFailure-impl((Object)var6_15) != false ? null : var6_15);
                if (v0 == null) {
                    v0 = "";
                }
                isTransportStream = StringsKt.endsWith((String)v0, (String)".ts", (boolean)true);
                var7_16 = session.getTransfers();
                synchronized (var7_16) {
                    $result = session.getTransfers();
                    key$iv = url;
                    value$iv = $this$getOrPut$iv /* !! */ .get(key$iv);
                    if (value$iv == null) {
                        answer$iv = new ResourceTransfer();
                        $this$getOrPut$iv /* !! */ .put((String)key$iv, (ResourceTransfer)answer$iv);
                        v1 /* !! */  = answer$iv;
                    } else {
                        v1 /* !! */  = value$iv;
                    }
                    $this$getOrPut$iv /* !! */  = v1 /* !! */ ;
                    it = v1 /* !! */ ;
                    value$iv = it.getUsers();
                    it.setUsers(value$iv + 1);
                    $this$getOrPut$iv /* !! */  = $this$getOrPut$iv /* !! */ ;
                }
                transfer = $this$getOrPut$iv /* !! */ ;
                $this$withLock_u24default$iv = transfer.getMutex();
                $continuation.L$0 = url;
                $continuation.L$1$5f790d9c = kind;
                $continuation.L$2$5f790d9c = session;
                $continuation.L$3$5f790d9c = transfer;
                $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                $continuation.Z$0 = encryptedWithAes128;
                $continuation.Z$1 = isTransportStream;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var13_14) {
                    return var13_14;
                }
                ** GOTO lbl72
            }
            case 1: {
                isTransportStream = $continuation.Z$1;
                encryptedWithAes128 = $continuation.Z$0;
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                transfer = $continuation.L$3$5f790d9c;
                session = $continuation.L$2$5f790d9c;
                kind = $continuation.L$1$5f790d9c;
                url = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$getOrPut$iv /* !! */ );
lbl72:
                // 3 sources

                if (this.source == session) ** GOTO lbl75
                v2 = new UpstreamBody(HttpStatusCode.Companion.getGone(), new byte[0], null, null, false, 24);
                ** GOTO lbl150
lbl75:
                // 1 sources

                key = SegmentDiskCache.cacheKeyFor(url);
                playlist = kind == StreamingResourceKind.QUALITY_PLAYLIST ? 1 : 0;
                v3 = this.readCached(session, key);
                if (v3 == null) ** GOTO lbl92
                bytes = v3;
                if (playlist == 0 && !DesktopHlsProxy.isCompleteResource(kind, bytes, isTransportStream != false, encryptedWithAes128 != false)) ** GOTO lbl83
                v2 = new UpstreamBody(HttpStatusCode.Companion.getOK(), bytes, Boxing.boxLong((long)bytes.length), null, true, 8);
                ** GOTO lbl150
lbl83:
                // 1 sources

                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Warn;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Cache entry inv\u00e1lida/incompleta; redescargando " + key;
                }
                this.segmentCache.remove(key);
lbl92:
                // 2 sources

                $continuation.L$0 = url;
                $continuation.L$1$5f790d9c = kind;
                $continuation.L$2$5f790d9c = session;
                $continuation.L$3$5f790d9c = transfer;
                $continuation.L$4$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$5 = key;
                $continuation.Z$0 = encryptedWithAes128;
                $continuation.Z$1 = isTransportStream;
                $continuation.I$0 = playlist;
                $continuation.label = 2;
                v4 = this.fetchUpstream(url, kind, session, (Continuation<? super UpstreamBody>)$continuation);
                ** if (v4 != var13_14) goto lbl105
lbl104:
                // 1 sources

                return var13_14;
lbl105:
                // 1 sources

                ** GOTO lbl120
            }
            case 2: {
                playlist = $continuation.I$0;
                isTransportStream = $continuation.Z$1;
                encryptedWithAes128 = $continuation.Z$0;
                key = (String)$continuation.L$5;
                $this$withLock_u24default$iv = $continuation.L$4$5f790d9c;
                transfer = $continuation.L$3$5f790d9c;
                session = $continuation.L$2$5f790d9c;
                kind = $continuation.L$1$5f790d9c;
                url = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)this_$iv$iv);
                    v4 = this_$iv$iv;
lbl120:
                    // 2 sources

                    if (!Intrinsics.areEqual((Object)(response = (UpstreamBody)v4).getStatus(), (Object)HttpStatusCode.Companion.getOK())) ** GOTO lbl149
                    if (playlist == 0) ** GOTO lbl137
                    if (StringsKt.contains$default((CharSequence)new String(response.getBytes(), Charsets.UTF_8), (CharSequence)"#EXTM3U", (boolean)false, (int)2, null)) {
                        try {
                            this.putCached(session, key, response.getBytes());
                        }
                        catch (IOException e) {
                            $this$iv = this.log;
                            $this$iv.getTag();
                            kind = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Warn;
                            if (var2_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "Failed to cache m3u8 " + key + ": " + e.getMessage();
                            }
                        }
                    }
                    ** GOTO lbl149
lbl137:
                    // 1 sources

                    expectedLength = response.getLength();
                    v5 = isTransportStream != false || StringsKt.equals((v6 = response.getContentType()) != null && (v6 = StringsKt.substringBefore$default((String)v6, (char)';', null, (int)2, null)) != null ? StringsKt.trim((CharSequence)v6).toString() : null, (String)"video/mp2t", (boolean)true) != false ? true : (isTsResponse = false);
                    if (expectedLength == null) ** GOTO lbl142
                    var22_30 = response.getBytes().length;
                    if (expectedLength != var22_30) ** GOTO lbl143
lbl142:
                    // 2 sources

                    if (DesktopHlsProxy.isCompleteResource((StreamingResourceKind)var2_2, response.getBytes(), isTsResponse != false, var4_5 != false)) ** GOTO lbl148
lbl143:
                    // 2 sources

                    v7 = response.getBytes().length;
                    v8 = response.getLength();
                    if (v8 == null) {
                        v8 = "unknown";
                    }
                    throw new IOException("Incomplete/invalid segment: received=" + v7 + ", expected=" + v8);
lbl148:
                    // 1 sources

                    this.putCached(session, key, response.getBytes());
lbl149:
                    // 4 sources

                    v2 = response;
lbl150:
                    // 3 sources

                    var2_2 = v2;
                    ** GOTO lbl157
                    {
                        catch (Throwable var2_3) {
                            throw var2_3;
                        }
                    }
                    finally {
                        $this$withLock_u24default$iv.unlock(null);
                    }
lbl157:
                    // 1 sources

                    var7_16 = var2_2;
                    var8_13 = session.getTransfers();
                }
                catch (Throwable var7_18) {
                    var8_10 = session.getTransfers();
                    synchronized (var8_10) {
                        v10 = transfer;
                        v10.setUsers(v10.getUsers() + -1);
                        if (transfer.getUsers() == 0) {
                            var3_4.getTransfers().remove(var1_1);
                        }
                    }
                    throw var7_18;
                }
                synchronized (var8_13) {
                    v9 = transfer;
                    v9.setUsers(v9.getUsers() + -1);
                    if (transfer.getUsers() == 0) {
                        session.getTransfers().remove(url);
                    }
                }
                return var7_16;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object loadResource$default$500a7619(DesktopHlsProxy desktopHlsProxy, String string2, StreamingResourceKind streamingResourceKind, SourceSession sourceSession, boolean bl, Continuation continuation, int n) {
        return desktopHlsProxy.loadResource(string2, streamingResourceKind, sourceSession, false, (Continuation<? super UpstreamBody>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    private final Object fetchUpstream(String url, StreamingResourceKind kind, SourceSession session, Continuation<? super UpstreamBody> $completion) {
        void var2_2;
        void var1_1;
        void var3_3;
        void $this$prepareGet$iv$iv$iv;
        void builder$iv$iv$iv;
        HttpRequestBuilder httpRequestBuilder;
        HttpClient httpClient = this.httpClient;
        String urlString$iv = url;
        HttpRequestBuilder $this$prepareGet_u24lambda_u240$iv = httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url((HttpRequestBuilder)httpRequestBuilder, (String)urlString$iv);
        HttpRequestBuilder httpRequestBuilder2 = $this$prepareGet_u24lambda_u240$iv;
        DesktopHlsProxy.applyHeaders(httpRequestBuilder2, url, kind, session.getHeaders());
        builder$iv$iv$iv.setMethod(HttpMethod.Get);
        url = $this$prepareGet$iv$iv$iv;
        void builder$iv$iv$iv$iv = builder$iv$iv$iv;
        return new HttpStatement((HttpRequestBuilder)var3_3, (HttpClient)var1_1).execute((Function2)new Function2<HttpResponse, Continuation<? super UpstreamBody>, Object>((StreamingResourceKind)var2_2, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ StreamingResourceKind $kind;
            {
                void var2_2;
                void var1_1;
                this.$kind = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (HttpResponse)this.L$0;
                var3_3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        if (this.$kind != StreamingResourceKind.QUALITY_PLAYLIST) break;
                        this.L$0 = response;
                        this.label = 1;
                        v0 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)((Continuation)this), (int)1, null);
                        if (v0 == var3_3) {
                            return var3_3;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        v1 = ((String)v0).getBytes(Charsets.UTF_8);
                        v2 = v1;
                        Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getBytes(...)");
                        ** GOTO lbl30
                    }
                }
                this.L$0 = response;
                this.label = 2;
                v3 = ReadersKt.readRawBytes((HttpResponse)response, (Continuation)((Continuation)this));
                if (v3 == var3_3) {
                    return var3_3;
                }
                ** GOTO lbl29
                {
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl29:
                        // 2 sources

                        v2 = (byte[])v3;
lbl30:
                        // 2 sources

                        bytes = v2;
                        return new UpstreamBody(response.getStatus(), (byte[])var1_1, HttpMessagePropertiesKt.contentLength((HttpMessage)((HttpMessage)response)), var2_2.getHeaders().get("Content-Type"), false, 16);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                fetchUpstream.3 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(HttpResponse p1, Continuation<? super UpstreamBody> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }, $completion);
    }

    /*
     * WARNING - void declaration
     */
    public final synchronized void updateHeaders(Map<String, String> headers, boolean repairCache) {
        void var3_4;
        void var2_3;
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        this.source = new SourceSession(this.source.getId() + 1L, MapsKt.toMap(headers), repairCache);
        this.serverDead = false;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        if (var2_3.getConfig().getMinSeverity().compareTo((Enum)var3_4) <= 0) {
            void var1_1;
            String cfr_ignored_0 = "Headers updated: " + var1_1.size() + " entries";
        }
    }

    public static /* synthetic */ void updateHeaders$default$7759189d(DesktopHlsProxy desktopHlsProxy, Map map2, boolean bl, int n) {
        desktopHlsProxy.updateHeaders(map2, false);
    }

    /*
     * WARNING - void declaration
     */
    public final String proxyUrl(String originalUrl) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)originalUrl, (String)"originalUrl");
        String encoded = URLEncoder.encode(originalUrl, "UTF-8");
        return "http://127.0.0.1:" + this.currentPort + "/hls?url=" + (String)var1_1 + "&source=" + this.source.getId();
    }

    /*
     * WARNING - void declaration
     */
    public final void start() {
        void it;
        int n;
        int n2;
        if (this.isRunning()) {
            return;
        }
        Closeable closeable = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"));
        DesktopHlsProxy desktopHlsProxy = this;
        Throwable throwable = null;
        try {
            ServerSocket serverSocket = (ServerSocket)closeable;
            n2 = serverSocket.getLocalPort();
        }
        catch (Throwable throwable2) {
            try {
                Throwable throwable3 = throwable2;
                throwable = throwable2;
                throw throwable3;
            }
            catch (Throwable throwable4) {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
                throw throwable4;
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        desktopHlsProxy.currentPort = n = n2;
        closeable = EmbeddedServerKt.embeddedServer$default((ApplicationEngineFactory)((ApplicationEngineFactory)CIO.INSTANCE), (int)this.currentPort, (String)"127.0.0.1", null, (Function2)((Function2)new Function2<Application, Continuation<? super Unit>, Object>(this, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ DesktopHlsProxy this$0;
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
                RoutingRootKt.routing((Application)application, arg_0 -> start.2.invokeSuspend$lambda$0(this.this$0, arg_0));
                return Unit.INSTANCE;
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                start.2 var2_2;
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
            private static final Unit invokeSuspend$lambda$0(DesktopHlsProxy this$0, Routing $this$routing) {
                DesktopHlsProxy desktopHlsProxy;
                void var1_1;
                RoutingBuilderKt.get((Route)((Route)$this$routing), (String)"/hls", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(this$0, null){
                    private Object L$1;
                    private Object L$2;
                    private Object L$3;
                    private Object L$4;
                    private Object L$5;
                    private Object L$6;
                    private Object L$7;
                    private Object L$8;
                    private Object L$9;
                    private Object L$10;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ DesktopHlsProxy this$0;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Exception decompiling
                     */
                    public final Object invokeSuspend(Object $result) {
                        /*
                         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                         * 
                         * org.benf.cfr.reader.util.ConfusedCFRException: Started 2 blocks at once
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                         *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                         *     at org.benf.cfr.reader.Main.main(Main.java:54)
                         */
                        throw new IllegalStateException("Decompilation failed");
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
                RoutingBuilderKt.get((Route)((Route)var1_1), (String)"/seg", (Function2)((Function2)new Function2<RoutingContext, Continuation<? super Unit>, Object>(desktopHlsProxy, null){
                    private Object L$1;
                    private Object L$2;
                    private Object L$3;
                    private Object L$4;
                    private Object L$5;
                    private Object L$6;
                    private Object L$7;
                    private Object L$8;
                    private Object L$9;
                    private Object L$10;
                    private Object L$11;
                    private Object L$12;
                    private Object L$13;
                    private Object L$14;
                    private boolean Z$0;
                    private int I$0;
                    private int I$1;
                    private int I$2;
                    private int I$3;
                    private long J$0;
                    private int label;
                    private /* synthetic */ Object L$0;
                    private /* synthetic */ DesktopHlsProxy this$0;
                    {
                        void var2_2;
                        void var1_1;
                        this.this$0 = var1_1;
                        super(2, (Continuation)var2_2);
                    }

                    /*
                     * Exception decompiling
                     */
                    public final Object invokeSuspend(Object $result) {
                        /*
                         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
                         * 
                         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [18[SWITCH], 25[CASE]], but top level block is 7[TRYBLOCK]
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
                         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:598)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredExpressionStatement.dump(StructuredExpressionStatement.java:29)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperAnonymousInner.dumpWithArgs(ClassFileDumperAnonymousInner.java:87)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.ConstructorInvokationAnonymousInner.dumpInner(ConstructorInvokationAnonymousInner.java:82)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:139)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.CastExpression.dumpInner(CastExpression.java:114)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.StaticFunctionInvokation.dumpInner(StaticFunctionInvokation.java:143)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dumpWithOuterPrecedence(AbstractExpression.java:142)
                         *     at org.benf.cfr.reader.bytecode.analysis.parse.expression.AbstractExpression.dump(AbstractExpression.java:98)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.StructuredAssignment.dump(StructuredAssignment.java:69)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.bytecode.analysis.structured.statement.Block.dump(Block.java:564)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.dump(Op04StructuredStatement.java:220)
                         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.dump(AttributeCode.java:135)
                         *     at org.benf.cfr.reader.state.TypeUsageCollectingDumper.dump(TypeUsageCollectingDumper.java:194)
                         *     at org.benf.cfr.reader.entities.Method.dump(Method.java:627)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.AbstractClassFileDumper.dumpMethods(AbstractClassFileDumper.java:211)
                         *     at org.benf.cfr.reader.entities.classfilehelpers.ClassFileDumperNormal.dump(ClassFileDumperNormal.java:70)
                         *     at org.benf.cfr.reader.entities.ClassFile.dump(ClassFile.java:1167)
                         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:952)
                         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
                         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
                         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
                         *     at org.benf.cfr.reader.Main.main(Main.java:54)
                         */
                        throw new IllegalStateException("Decompilation failed");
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
                return Unit.INSTANCE;
            }
        }), (int)8, null);
        throwable = closeable;
        DesktopHlsProxy desktopHlsProxy2 = this;
        it.start(false);
        Pair<Integer, Long> cacheStats = this.segmentCache.stats();
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Info;
        if (throwable.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            void var3_8;
            String cfr_ignored_0 = "\ud83d\ude80 Proxy started on port " + this.currentPort + " | Cache: " + cacheStats.getFirst() + " segments, " + var3_8.getSecond() + "MB en disco, max=1GB";
        }
        desktopHlsProxy2.server = closeable;
    }

    /*
     * WARNING - void declaration
     */
    private static boolean isDesktopNetworkUnavailable(Throwable $this$isDesktopNetworkUnavailable) {
        for (Throwable current = $this$isDesktopNetworkUnavailable; current != null; current = current.getCause()) {
            void var1_1;
            String detail;
            Intrinsics.checkNotNullExpressionValue((Object)(Reflection.getOrCreateKotlinClass(current.getClass()).getSimpleName() + ": " + current.getMessage()).toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
            if (!StringsKt.contains$default((CharSequence)detail, (CharSequence)"network is unreachable", (boolean)false, (int)2, null) && !StringsKt.contains$default((CharSequence)detail, (CharSequence)"network is down", (boolean)false, (int)2, null) && !StringsKt.contains$default((CharSequence)detail, (CharSequence)"no route to host", (boolean)false, (int)2, null) && !StringsKt.contains$default((CharSequence)detail, (CharSequence)"enetunreach", (boolean)false, (int)2, null) && !StringsKt.contains$default((CharSequence)((CharSequence)var1_1), (CharSequence)"enetdown", (boolean)false, (int)2, null)) continue;
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private final void markServerDead(String message, SourceSession session) {
        DesktopHlsProxy desktopHlsProxy = this;
        synchronized (desktopHlsProxy) {
            Function1<? super String, Unit> function1;
            if (this.source != session || this.serverDead) {
                function1 = null;
            } else {
                this.serverDead = true;
                function1 = this.onSourceFailed;
            }
            session = function1;
        }
        SourceSession callback = session;
        if (callback != null) {
            void var1_1;
            void var2_3;
            Logger $this$iv = this.log;
            $this$iv.getTag();
            $this$iv = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Error;
            if (desktopHlsProxy.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                String cfr_ignored_0 = "HLS source marked as dead: " + message;
            }
            var2_3.invoke((Object)var1_1);
        }
    }

    /*
     * WARNING - void declaration
     */
    private final byte[] readCached(SourceSession session, String key) {
        DesktopHlsProxy desktopHlsProxy = this;
        synchronized (desktopHlsProxy) {
            SourceSession sourceSession;
            Object object;
            if (this.source != session) {
                object = null;
            } else if (session.getRepairCache() && sourceSession.getRefreshedKeys().add(key)) {
                this.segmentCache.remove(key);
                object = null;
            } else {
                void var2_3;
                object = this.segmentCache.read((String)var2_3);
            }
            sourceSession = object;
            return sourceSession;
        }
    }

    /*
     * WARNING - void declaration
     */
    private final void putCached(SourceSession session, String key, byte[] bytes) {
        DesktopHlsProxy desktopHlsProxy = this;
        synchronized (desktopHlsProxy) {
            void var1_1;
            if (this.source == var1_1) {
                void var3_4;
                void var2_3;
                this.segmentCache.put((String)var2_3, (byte[])var3_4);
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    private static boolean isCompleteResource(StreamingResourceKind resourceKind, byte[] bytes, boolean isTransportStream, boolean encryptedWithAes128) {
        void var3_4;
        Object object;
        if (bytes.length == 0) {
            return false;
        }
        if (resourceKind == StreamingResourceKind.ENCRYPTION_KEY) {
            return true;
        }
        if (!isTransportStream && !encryptedWithAes128) {
            return true;
        }
        Object prefix = ((Object)StringsKt.trimStart((CharSequence)StringsKt.decodeToString$default((byte[])bytes, (int)0, (int)Math.min(bytes.length, 64), (boolean)false, (int)5, null))).toString();
        if (StringsKt.startsWith((String)prefix, (String)"<html", (boolean)true) || StringsKt.startsWith((String)prefix, (String)"<!doctype", (boolean)true) || StringsKt.startsWith((String)object, (String)"{\"error", (boolean)true)) {
            return false;
        }
        if (var3_4 != false) {
            return bytes.length % 16 == 0;
        }
        if (bytes.length % 188 != 0) {
            return false;
        }
        int n = bytes.length + -1;
        int offset = 0;
        if ((n = ProgressionUtilKt.getProgressionLastElement((int)0, (int)n, (int)188)) >= 0) {
            while (true) {
                if (bytes[offset] != 71) {
                    return false;
                }
                if (offset == n) break;
                offset += 188;
            }
        }
        return true;
    }

    private static boolean isTimeoutFailure(Throwable $this$isTimeoutFailure) {
        for (Throwable current = $this$isTimeoutFailure; current != null; current = current.getCause()) {
            if (!(current instanceof SocketTimeoutException)) {
                String string2 = current.getMessage();
                boolean bl = string2 != null ? StringsKt.contains((CharSequence)string2, (CharSequence)"timeout", (boolean)true) : false;
                if (!bl) continue;
            }
            return true;
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private void stop() {
        void var2_2;
        void var1_1;
        EmbeddedServer<?, ?> embeddedServer = this.server;
        if (embeddedServer != null) {
            embeddedServer.stop(100L, 500L);
        }
        this.server = null;
        Logger $this$iv = this.log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        var1_1.getConfig().getMinSeverity().compareTo((Enum)var2_2);
    }

    public final void release() {
        DesktopHlsProxy desktopHlsProxy = this;
        EmbeddedServer<?, ?> embeddedServer = desktopHlsProxy.server;
        if (embeddedServer != null) {
            embeddedServer.stop(100L, 500L);
        }
        desktopHlsProxy.server = null;
        desktopHlsProxy = desktopHlsProxy.log;
        desktopHlsProxy.getTag();
        desktopHlsProxy = (BaseLogger)desktopHlsProxy;
        Severity severity = Severity.Debug;
        desktopHlsProxy.getConfig().getMinSeverity().compareTo((Enum)severity);
        this.httpClient.close();
    }

    private final String rewriteM3u8(String content, String baseUrl, String queryParams, boolean replaceInheritedQueryParams, long sourceId) {
        Iterator iterator;
        StringBuilder result2 = new StringBuilder();
        String proxyHost = "127.0.0.1:" + this.currentPort;
        boolean encryptedWithAes128 = false;
        for (String string2 : StringsKt.lines((CharSequence)((CharSequence)((Object)iterator)))) {
            String trimmed = ((Object)StringsKt.trim((CharSequence)string2)).toString();
            if (((CharSequence)trimmed).length() == 0) continue;
            if (StringsKt.startsWith$default((String)trimmed, (String)"#", (boolean)false, (int)2, null)) {
                MatchResult match;
                String attributes;
                boolean isKey = StringsKt.startsWith$default((String)trimmed, (String)"#EXT-X-KEY:", (boolean)false, (int)2, null);
                if (isKey) {
                    attributes = StringsKt.substringAfter$default((String)trimmed, (char)':', null, (int)2, null);
                    String keyFormat = HlsPlaylistSupport.extractAttribute(attributes, "KEYFORMAT");
                    if (keyFormat == null || Intrinsics.areEqual((Object)keyFormat, (Object)"identity")) {
                        encryptedWithAes128 = Intrinsics.areEqual((Object)HlsPlaylistSupport.extractAttribute(attributes, "METHOD"), (Object)"AES-128");
                    }
                }
                if (StringsKt.contains$default((CharSequence)trimmed, (CharSequence)"URI=\"", (boolean)false, (int)2, null) && (match = Regex.find$default((Regex)(attributes = new Regex("URI=\"([^\"]+)\"")), (CharSequence)trimmed, (int)0, (int)2, null)) != null) {
                    String endpoint;
                    String originalUri = (String)match.getGroupValues().get(1);
                    String absoluteUri = this.resolveUrl(originalUri, baseUrl, queryParams, replaceInheritedQueryParams);
                    String encoded = URLEncoder.encode(absoluteUri, "UTF-8");
                    String string3 = endpoint = StringsKt.contains$default((CharSequence)absoluteUri, (CharSequence)".m3u8", (boolean)false, (int)2, null) ? "hls" : "seg";
                    String resourceSuffix = isKey ? "&kind=key" : (Intrinsics.areEqual((Object)endpoint, (Object)"seg") && encryptedWithAes128 ? "&aes128=1" : "");
                    String proxyUri = "http://" + proxyHost + "/" + endpoint + "?url=" + encoded + resourceSuffix + "&source=" + sourceId;
                    result2.append(StringsKt.replace$default((String)trimmed, (String)originalUri, (String)proxyUri, (boolean)false, (int)4, null)).append('\n');
                    continue;
                }
                result2.append(trimmed).append('\n');
                continue;
            }
            String absoluteUri = this.resolveUrl(trimmed, baseUrl, queryParams, replaceInheritedQueryParams);
            String encoded = URLEncoder.encode(absoluteUri, "UTF-8");
            String endpoint = StringsKt.contains$default((CharSequence)absoluteUri, (CharSequence)".m3u8", (boolean)false, (int)2, null) ? "hls" : "seg";
            String resourceSuffix = Intrinsics.areEqual((Object)endpoint, (Object)"seg") && encryptedWithAes128 ? "&aes128=1" : "";
            result2.append("http://" + proxyHost + "/" + endpoint + "?url=" + encoded + resourceSuffix + "&source=" + sourceId).append('\n');
        }
        String string4 = result2.toString();
        Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toString(...)");
        return string4;
    }

    private static /* synthetic */ String rewriteM3u8$default$5a2a2ffe(DesktopHlsProxy desktopHlsProxy, String string2, String string3, String string4, boolean bl, long l, int n) {
        if ((n & 8) != 0) {
            bl = false;
        }
        if ((n & 0x10) != 0) {
            l = desktopHlsProxy.source.getId();
        }
        return desktopHlsProxy.rewriteM3u8(string2, string3, string4, bl, l);
    }

    /*
     * WARNING - void declaration
     */
    private final String resolveUrl(String uri, String baseUrl, String queryParams, boolean replaceInheritedQueryParams) {
        Object object;
        Object object2;
        String string2;
        void var3_3;
        void var1_1;
        Object object3;
        void absolute;
        String string3;
        try {
            string3 = new URI(baseUrl).resolve(uri).toString();
        }
        catch (Exception exception) {
            Object object4;
            if (StringsKt.startsWith$default((String)uri, (String)"http://", (boolean)false, (int)2, null) || StringsKt.startsWith$default((String)uri, (String)"https://", (boolean)false, (int)2, null)) {
                object4 = uri;
            } else if (StringsKt.startsWith$default((String)uri, (String)"/", (boolean)false, (int)2, null)) {
                Object object5 = Regex.find$default((Regex)new Regex("^(https?://[^/]+)"), (CharSequence)baseUrl, (int)0, (int)2, null);
                if (object5 == null || (object5 = object5.getGroupValues()) == null || (object5 = (String)object5.get(1)) == null) {
                    object5 = baseUrl;
                }
                string3 = object5;
                object4 = (String)object5 + uri;
            } else {
                object4 = baseUrl + uri;
            }
            string3 = object4;
        }
        uri = string3;
        Intrinsics.checkNotNull((Object)uri);
        var1_1 = replaceInheritedQueryParams ? this.rebaseCachedUrlToCurrentBase((String)absolute, (String)object3) : var1_1;
        boolean bl = replaceInheritedQueryParams;
        object3 = var3_3;
        var1_1 = var1_1;
        object3 = StringsKt.substringBefore$default((String)StringsKt.removePrefix((String)object3, (CharSequence)"?"), (String)"#", null, (int)2, null);
        if (StringsKt.isBlank((CharSequence)((CharSequence)object3))) {
            return var1_1;
        }
        int n = StringsKt.indexOf$default((CharSequence)((CharSequence)var1_1), (char)'#', (int)0, (boolean)false, (int)6, null);
        if (n >= 0) {
            String string4 = var1_1.substring(0, n);
            v4 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
        } else {
            v4 = string3 = var1_1;
        }
        if (n >= 0) {
            String string5 = var1_1.substring(n);
            string2 = string5;
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
        } else {
            string2 = "";
        }
        String string6 = string2;
        String string7 = StringsKt.substringBefore$default((String)string3, (String)"?", null, (int)2, null);
        string3 = StringsKt.substringAfter((String)string3, (String)"?", (String)"");
        String[] stringArray = new String[1];
        Object object6 = stringArray;
        stringArray[0] = "&";
        Object object7 = object6 = (Iterable)StringsKt.split$default((CharSequence)((CharSequence)object3), (String[])object6, (boolean)false, (int)0, (int)6, null);
        Object object8 = new ArrayList();
        object7 = object7.iterator();
        while (object7.hasNext()) {
            object2 = object7.next();
            object = (String)object2;
            if (!(!StringsKt.isBlank((CharSequence)((CharSequence)object)))) continue;
            object8.add(object2);
        }
        object3 = (List)object8;
        object8 = object6 = (Iterable)object3;
        Object object9 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object6, (int)10));
        object2 = object8.iterator();
        while (object2.hasNext()) {
            object8 = object = object2.next();
            object7 = object9;
            object7.add(StringsKt.substringBefore$default((String)object8, (String)"=", null, (int)2, null));
        }
        object6 = CollectionsKt.toSet((Iterable)((List)object9));
        String[] stringArray2 = new String[1];
        object7 = stringArray2;
        stringArray2[0] = "&";
        object9 = object7 = (Iterable)StringsKt.split$default((CharSequence)string3, (String[])object7, (boolean)false, (int)0, (int)6, null);
        object7 = new ArrayList();
        object = object9.iterator();
        while (object.hasNext()) {
            object8 = object.next();
            object9 = (String)object8;
            if (!(!StringsKt.isBlank((CharSequence)((CharSequence)object9)))) continue;
            object7.add(object8);
        }
        object9 = object7 = (Iterable)((List)object7);
        object7 = new ArrayList();
        object = object9.iterator();
        while (object.hasNext()) {
            object8 = object.next();
            object9 = (String)object8;
            if (!(!bl || !object6.contains(StringsKt.substringBefore$default((String)object9, (String)"=", null, (int)2, null)))) continue;
            object7.add(object8);
        }
        object6 = (List)object7;
        object7 = object8 = (Iterable)object6;
        object2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)object8, (int)10));
        object8 = object7.iterator();
        while (object8.hasNext()) {
            object9 = object8.next();
            String string8 = (String)object9;
            object7 = object2;
            object7.add(StringsKt.substringBefore$default((String)string8, (String)"=", null, (int)2, null));
        }
        object7 = CollectionsKt.toSet((Iterable)((List)object2));
        object2 = object9 = (Iterable)object3;
        object = new ArrayList();
        for (Object t : object2) {
            object3 = (String)t;
            if (!(!object7.contains(StringsKt.substringBefore$default((String)object3, (String)"=", null, (int)2, null)))) continue;
            object.add(t);
        }
        object8 = (List)object;
        String[] stringArray3 = new String[1];
        object9 = stringArray3;
        stringArray3[0] = "&";
        object9 = StringsKt.split$default((CharSequence)string3, (String[])object9, (boolean)false, (int)0, (int)6, null);
        object7 = object6;
        object2 = object9;
        object = new ArrayList();
        for (Object e : object2) {
            object3 = (String)e;
            if (!(!StringsKt.isBlank((CharSequence)((CharSequence)object3)))) continue;
            object.add(e);
        }
        if (Intrinsics.areEqual((Object)object7, (Object)((List)object)) && object8.isEmpty()) {
            return var1_1;
        }
        object9 = CollectionsKt.plus((Collection)((Collection)object6), (Iterable)((Iterable)object8));
        if (object9.isEmpty()) {
            return string7 + string6;
        }
        return string7 + "?" + CollectionsKt.joinToString$default((Iterable)((Iterable)object9), (CharSequence)"&", null, null, (int)0, null, null, (int)62, null) + string6;
    }

    private static /* synthetic */ String resolveUrl$default$7106de1c(DesktopHlsProxy desktopHlsProxy, String string2, String string3, String string4, boolean bl, int n) {
        if ((n & 8) != 0) {
            bl = false;
        }
        return desktopHlsProxy.resolveUrl(string2, string3, string4, bl);
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private final String rebaseCachedUrlToCurrentBase(String url, String baseUrl) {
        void var3_18;
        void var2_2;
        Object object;
        Object object2;
        Object object3;
        Object object4;
        Iterable iterable;
        Iterator iterator;
        String scheme;
        String string2;
        void var6_7;
        Object object5 = this;
        try {
            object5 = Result.constructor-impl((Object)new URI(baseUrl));
        }
        catch (Throwable throwable) {
            object5 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        URI uRI = (URI)(Result.isFailure-impl((Object)object5) ? null : object5);
        if (uRI == null) {
            return url;
        }
        Object currentBase = uRI;
        object5 = this;
        try {
            DesktopHlsProxy cfr_ignored_0 = (DesktopHlsProxy)object5;
            Object object6 = Result.constructor-impl((Object)new URI(url));
        }
        catch (Throwable throwable) {
            Object object7 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        object5 = var6_7;
        URI uRI2 = (URI)(Result.isFailure-impl((Object)object5) ? null : object5);
        if (uRI2 == null) {
            return url;
        }
        URI cached = uRI2;
        String string3 = uRI2.getScheme();
        if (string3 != null) {
            String string4 = string3.toLowerCase(Locale.ROOT);
            string2 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"toLowerCase(...)");
        } else {
            string2 = scheme = null;
        }
        if (!Intrinsics.areEqual((Object)string2, (Object)"http") && !Intrinsics.areEqual((Object)scheme, (Object)"https")) {
            return url;
        }
        String string5 = ((URI)currentBase).getPath();
        if (string5 == null) return url;
        char[] cArray = new char[1];
        currentBase = cArray;
        cArray[0] = 47;
        String string6 = StringsKt.trimEnd((String)string5, (char[])currentBase);
        if (string6 == null || (currentBase = StringsKt.substringAfterLast$default((String)string6, (char)'/', null, (int)2, null)) == null) return url;
        currentBase = iterator = currentBase;
        Iterator<Object> iterator2 = !StringsKt.isBlank((CharSequence)((CharSequence)((Object)iterator))) ? iterator : null;
        if (iterator2 == null) {
            return url;
        }
        Iterator currentVideoDir = iterator2;
        String string7 = cached.getPath();
        if (string7 == null) return url;
        String[] stringArray = new String[1];
        String[] stringArray2 = stringArray;
        stringArray[0] = "/";
        currentBase = StringsKt.split$default((CharSequence)string7, (String[])stringArray2, (boolean)false, (int)0, (int)6, null);
        if (currentBase == null) return url;
        Iterable iterable2 = iterable = (Iterable)currentBase;
        Collection collection = new ArrayList();
        for (Object t : iterable2) {
            String string8 = (String)t;
            if (!(!StringsKt.isBlank((CharSequence)string8))) continue;
            collection.add(t);
        }
        List list = (List)collection;
        int n = list.indexOf(currentVideoDir);
        if (n < 0 || n == CollectionsKt.getLastIndex((List)list)) {
            void var1_1;
            return var1_1;
        }
        String suffix = CollectionsKt.joinToString$default((Iterable)CollectionsKt.drop((Iterable)list, (int)(n + 1)), (CharSequence)"/", null, null, (int)0, null, null, (int)62, null);
        String string9 = cached.getRawQuery();
        if (string9 != null) {
            String string10 = string9;
            object4 = "?" + string9;
        } else {
            object4 = object3 = null;
        }
        if (object4 == null) {
            object3 = "";
        }
        String string11 = object3;
        String string12 = cached.getRawFragment();
        if (string12 != null) {
            String string13 = string12;
            object2 = "#" + string12;
        } else {
            object2 = object = null;
        }
        if (object2 == null) {
            object = "";
        }
        String string14 = object;
        String string15 = new URI((String)var2_2).resolve((String)var3_18 + string11 + string14).toString();
        Intrinsics.checkNotNullExpressionValue((Object)string15, (String)"toString(...)");
        return string15;
    }

    /*
     * WARNING - void declaration
     */
    private static String applyInheritedQueryParams(String url, String queryParams, boolean replaceExisting22) {
        void var3_7;
        Iterator $this$filter$iv;
        String string2;
        Object item$iv$iv32;
        Collection $this$mapTo$iv$iv;
        void $this$filterTo$iv$iv;
        Object $this$filterTo$iv$iv2;
        Object item$iv$iv2;
        String $this$mapTo$iv$iv2;
        Object $this$filterTo$iv$iv3;
        String string3;
        String urlWithoutFragment;
        String inheritedQuery = StringsKt.substringBefore$default((String)StringsKt.removePrefix((String)queryParams, (CharSequence)"?"), (String)"#", null, (int)2, null);
        if (StringsKt.isBlank((CharSequence)inheritedQuery)) {
            return url;
        }
        int fragmentIndex = StringsKt.indexOf$default((CharSequence)url, (char)'#', (int)0, (boolean)false, (int)6, null);
        if (fragmentIndex >= 0) {
            String string4 = url.substring(0, fragmentIndex);
            v1 = string4;
            Intrinsics.checkNotNullExpressionValue((Object)string4, (String)"substring(...)");
        } else {
            v1 = urlWithoutFragment = url;
        }
        if (fragmentIndex >= 0) {
            String string5 = url.substring(fragmentIndex);
            string3 = string5;
            Intrinsics.checkNotNullExpressionValue((Object)string5, (String)"substring(...)");
        } else {
            string3 = "";
        }
        String fragment = string3;
        String base = StringsKt.substringBefore$default((String)urlWithoutFragment, (String)"?", null, (int)2, null);
        String existingQuery = StringsKt.substringAfter((String)urlWithoutFragment, (String)"?", (String)"");
        String[] stringArray = new String[1];
        Object object = stringArray;
        stringArray[0] = "&";
        object = StringsKt.split$default((CharSequence)inheritedQuery, (String[])object, (boolean)false, (int)0, (int)6, null);
        Iterable iterable = object;
        Iterable destination$iv$iv = new ArrayList();
        for (Object t : $this$filterTo$iv$iv3) {
            String string6 = (String)t;
            if (!(!StringsKt.isBlank((CharSequence)string6))) continue;
            destination$iv$iv.add(t);
        }
        List inheritedParams = (List)destination$iv$iv;
        Iterable $this$map$iv = inheritedParams;
        destination$iv$iv = $this$map$iv;
        Iterable destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        Iterator iterator = $this$mapTo$iv$iv2.iterator();
        while (iterator.hasNext()) {
            void it;
            item$iv$iv2 = iterator.next();
            $this$mapTo$iv$iv2 = (String)item$iv$iv2;
            $this$filterTo$iv$iv3 = destination$iv$iv2;
            $this$filterTo$iv$iv3.add(StringsKt.substringBefore$default((String)it, (String)"=", null, (int)2, null));
        }
        Set inheritedNames = CollectionsKt.toSet((Iterable)((List)destination$iv$iv2));
        String[] stringArray2 = new String[1];
        $this$filterTo$iv$iv3 = stringArray2;
        stringArray2[0] = "&";
        $this$filterTo$iv$iv3 = StringsKt.split$default((CharSequence)existingQuery, (String[])$this$filterTo$iv$iv3, (boolean)false, (int)0, (int)6, null);
        destination$iv$iv2 = $this$filterTo$iv$iv3;
        Iterable destination$iv$iv3 = new ArrayList();
        item$iv$iv2 = $this$filterTo$iv$iv2.iterator();
        while (item$iv$iv2.hasNext()) {
            Object element$iv$iv = item$iv$iv2.next();
            $this$filterTo$iv$iv2 = (String)element$iv$iv;
            if (!(!StringsKt.isBlank((CharSequence)((CharSequence)$this$filterTo$iv$iv2)))) continue;
            destination$iv$iv3.add(element$iv$iv);
        }
        destination$iv$iv3 = (List)destination$iv$iv3;
        $this$filterTo$iv$iv2 = destination$iv$iv3;
        Iterable destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            String it = (String)element$iv$iv;
            if (!(!replaceExisting22 || !inheritedNames.contains(StringsKt.substringBefore$default((String)it, (String)"=", null, (int)2, null)))) continue;
            destination$iv$iv4.add(element$iv$iv);
        }
        List existingParams = (List)destination$iv$iv4;
        Iterable $this$map$iv2 = existingParams;
        destination$iv$iv4 = $this$map$iv2;
        Collection collection = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        for (Object item$iv$iv32 : $this$mapTo$iv$iv) {
            void it;
            String replaceExisting22 = (String)item$iv$iv32;
            $this$mapTo$iv$iv = collection;
            $this$mapTo$iv$iv.add(StringsKt.substringBefore$default((String)it, (String)"=", null, (int)2, null));
        }
        Set existingNames = CollectionsKt.toSet((Iterable)((List)collection));
        item$iv$iv32 = inheritedParams;
        Iterable iterable2 = item$iv$iv32;
        Collection destination$iv$iv5 = new ArrayList();
        for (Object element$iv$iv3 : iterable2) {
            String it = (String)element$iv$iv3;
            if (!(!existingNames.contains(StringsKt.substringBefore$default((String)string2, (String)"=", null, (int)2, null)))) continue;
            destination$iv$iv5.add(element$iv$iv3);
        }
        List missingParams = (List)destination$iv$iv5;
        String[] stringArray3 = new String[1];
        item$iv$iv32 = stringArray3;
        stringArray3[0] = "&";
        item$iv$iv32 = StringsKt.split$default((CharSequence)existingQuery, (String[])item$iv$iv32, (boolean)false, (int)0, (int)6, null);
        iterable = existingParams;
        void var10_17 = $this$filter$iv;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv4 : var10_17) {
            void var2_5;
            string2 = (String)element$iv$iv4;
            if (!(!StringsKt.isBlank((CharSequence)string2))) continue;
            destination$iv$iv6.add(var2_5);
        }
        if (Intrinsics.areEqual((Object)iterable, (Object)((List)destination$iv$iv6)) && missingParams.isEmpty()) {
            String string7;
            return string7;
        }
        List mergedParams = CollectionsKt.plus((Collection)existingParams, (Iterable)missingParams);
        if (mergedParams.isEmpty()) {
            return base + fragment;
        }
        return base + "?" + CollectionsKt.joinToString$default((Iterable)mergedParams, (CharSequence)"&", null, null, (int)0, null, null, (int)62, null) + (String)var3_7;
    }

    /*
     * WARNING - void declaration
     */
    private static void applyHeaders(HttpRequestBuilder $this$applyHeaders, String resourceUrl, StreamingResourceKind kind, Map<String, String> sourceHeaders) {
        void var1_1;
        HttpRequestBuilder httpRequestBuilder;
        void var3_3;
        void var2_2;
        Map<String, String> requestHeaders = StreamingRequestPolicy.INSTANCE.playbackResourceHeaders(resourceUrl, (StreamingResourceKind)var2_2, (Map<String, String>)var3_3, StreamingClientProfile.MOBILE);
        HttpRequestKt.headers((HttpMessageBuilder)((HttpMessageBuilder)httpRequestBuilder), arg_0 -> DesktopHlsProxy.applyHeaders$lambda$0((Map)var1_1, arg_0));
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit lambda$0$0(OkHttpClient $upstreamClient, OkHttpConfig $this$engine) {
        OkHttpClient okHttpClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$engine, (String)"$this$engine");
        var1_1.setPreconfigured(okHttpClient);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit _init_$lambda$0(OkHttpClient $upstreamClient, HttpClientConfig $this$HttpClient) {
        OkHttpClient okHttpClient;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)$this$HttpClient, (String)"$this$HttpClient");
        var1_1.engine(arg_0 -> DesktopHlsProxy.lambda$0$0(okHttpClient, arg_0));
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit applyHeaders$lambda$0(Map $requestHeaders, HeadersBuilder $this$headers) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)$this$headers, (String)"$this$headers");
        for (Map.Entry entry : object.entrySet()) {
            void var3_3;
            String keyLower;
            Map.Entry entry2 = entry;
            entry2 = entry;
            String k = (String)entry.getKey();
            String v = (String)entry2.getValue();
            Intrinsics.checkNotNullExpressionValue((Object)k.toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
            if (Intrinsics.areEqual((Object)keyLower, (Object)"host") || Intrinsics.areEqual((Object)keyLower, (Object)"connection") || Intrinsics.areEqual((Object)keyLower, (Object)"accept-encoding") || Intrinsics.areEqual((Object)keyLower, (Object)"content-length")) continue;
            $this$headers.remove(k);
            $this$headers.append((String)var3_3, (String)((Object)entry2));
        }
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$loadResource(DesktopHlsProxy $this, String url, StreamingResourceKind kind, SourceSession session, boolean encryptedWithAes128, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.loadResource((String)var1_1, (StreamingResourceKind)var2_2, (SourceSession)var3_3, encryptedWithAes128, (Continuation<? super UpstreamBody>)$completion);
    }

    /*
     * WARNING - void declaration
     */
    private static /* synthetic */ Object access$fetchUpstream(DesktopHlsProxy $this, String url, StreamingResourceKind kind, SourceSession session, Continuation $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.fetchUpstream((String)var1_1, (StreamingResourceKind)var2_2, (SourceSession)var3_3, (Continuation<? super UpstreamBody>)$completion);
    }

    public static final /* synthetic */ SourceSession access$getSource$p(DesktopHlsProxy $this) {
        return $this.source;
    }

    public static final /* synthetic */ Logger access$getLog$p(DesktopHlsProxy $this) {
        return $this.log;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ void access$markServerDead(DesktopHlsProxy $this, String message, SourceSession session) {
        DesktopHlsProxy desktopHlsProxy;
        DesktopHlsProxy desktopHlsProxy2 = desktopHlsProxy = $this;
        synchronized (desktopHlsProxy) {
            Function1<? super String, Unit> function1;
            Function1<? super String, Unit> function12;
            if (desktopHlsProxy.source != function12 || desktopHlsProxy.serverDead) {
                function1 = null;
            } else {
                desktopHlsProxy.serverDead = true;
                function1 = desktopHlsProxy.onSourceFailed;
            }
            function12 = function1;
            // ** MonitorExit[var3_4] (shouldn't be in output)
            if (function12 != null) {
                void var1_2;
                desktopHlsProxy2 = desktopHlsProxy.log;
                desktopHlsProxy2.getTag();
                desktopHlsProxy = (BaseLogger)desktopHlsProxy2;
                desktopHlsProxy2 = Severity.Error;
                if (desktopHlsProxy.getConfig().getMinSeverity().compareTo((Enum)((Object)desktopHlsProxy2)) <= 0) {
                    String cfr_ignored_0 = "HLS source marked as dead: " + (String)var1_2;
                }
                function12.invoke((Object)var1_2);
            }
            return;
        }
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ String access$rewriteM3u8(DesktopHlsProxy $this, String content, String baseUrl, String queryParams, boolean replaceInheritedQueryParams, long sourceId) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.rewriteM3u8((String)var1_1, (String)var2_2, (String)var3_3, replaceInheritedQueryParams, sourceId);
    }

    public static final /* synthetic */ boolean access$isTimeoutFailure(DesktopHlsProxy $this, Throwable $receiver) {
        Object object = $receiver;
        while (object != null) {
            block5: {
                block4: {
                    if (object instanceof SocketTimeoutException) break block4;
                    String string2 = ((Throwable)object).getMessage();
                    boolean bl = string2 != null ? StringsKt.contains((CharSequence)string2, (CharSequence)"timeout", (boolean)true) : false;
                    if (!bl) break block5;
                }
                return true;
            }
            object = ((Throwable)object).getCause();
        }
        return false;
    }

    public static final /* synthetic */ boolean access$getServerDead$p(DesktopHlsProxy $this) {
        return $this.serverDead;
    }

    public static final /* synthetic */ SegmentDiskCache access$getSegmentCache$p(DesktopHlsProxy $this) {
        return $this.segmentCache;
    }

    public static final /* synthetic */ boolean access$isDesktopNetworkUnavailable(DesktopHlsProxy $this, Throwable $receiver) {
        Object object = $receiver;
        while (object != null) {
            String string2;
            Intrinsics.checkNotNullExpressionValue((Object)(Reflection.getOrCreateKotlinClass(object.getClass()).getSimpleName() + ": " + ((Throwable)object).getMessage()).toLowerCase(Locale.ROOT), (String)"toLowerCase(...)");
            if (StringsKt.contains$default((CharSequence)string2, (CharSequence)"network is unreachable", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"network is down", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"no route to host", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"enetunreach", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)string2, (CharSequence)"enetdown", (boolean)false, (int)2, null)) {
                return true;
            }
            object = ((Throwable)object).getCause();
        }
        return false;
    }

    static {
        UNSAFE_FILE_NAME = new Regex("[^A-Za-z0-9._-]");
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$Companion;", "", "<init>", "()V", "MPEG_TS_PACKET_SIZE", "", "MPEG_TS_SYNC_BYTE", "UNSAFE_FILE_NAME", "Lkotlin/text/Regex;", "getUNSAFE_FILE_NAME", "()Lkotlin/text/Regex;", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        public static Regex getUNSAFE_FILE_NAME() {
            return UNSAFE_FILE_NAME;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$ResourceTransfer;", "", "<init>", "()V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "users", "", "getUsers", "()I", "setUsers", "(I)V", "KawaiiAnimesKMP:composeApp"})
    private static final class ResourceTransfer {
        private final Mutex mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        private int users;

        public final Mutex getMutex() {
            return this.mutex;
        }

        public final int getUsers() {
            return this.users;
        }

        /*
         * WARNING - void declaration
         */
        public final void setUsers(int n) {
            void var1_1;
            this.users = var1_1;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001d\u001a\u00020\u0012J\u0016\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0012J\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050$J\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006)"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "", "cacheDir", "Ljava/io/File;", "maxSizeBytes", "", "<init>", "(Ljava/io/File;J)V", "getCacheDir", "()Ljava/io/File;", "cacheLock", "trackedSizeBytes", "Ljava/util/concurrent/atomic/AtomicLong;", "trackedFileCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "hasVideo", "", "videoId", "", "log", "Lco/touchlab/kermit/Logger;", "setLimit", "", "bytes", "sizeBytes", "clear", "cacheKeyFor", "url", "get", "key", "read", "", "put", "data", "remove", "stats", "Lkotlin/Pair;", "", "currentSizeMB", "fileForKey", "evictIfNeededLocked", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    @SourceDebugExtension(value={"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,913:1\n1#2:914\n102#3,2:915\n104#3:926\n102#3,2:937\n104#3:948\n31#4,9:917\n31#4,9:939\n1644#5,2:927\n1644#5,2:929\n1644#5,2:935\n777#6:931\n873#6,2:932\n1227#6:934\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache\n*L\n561#1:915,2\n561#1:926\n712#1:937,2\n712#1:948\n561#1:917,9\n712#1:939,9\n573#1:927,2\n577#1:929,2\n709#1:935,2\n589#1:931\n589#1:932,2\n692#1:934\n*E\n"})
    public static final class SegmentDiskCache {
        private final File cacheDir;
        private long maxSizeBytes;
        private final Object cacheLock;
        private final AtomicLong trackedSizeBytes;
        private final AtomicInteger trackedFileCount;
        private final Logger log;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public SegmentDiskCache(File cacheDir, long maxSizeBytes2) {
            void var1_1;
            BaseLogger it;
            long l;
            Object object;
            Intrinsics.checkNotNullParameter((Object)cacheDir, (String)"cacheDir");
            this.cacheDir = cacheDir;
            this.maxSizeBytes = maxSizeBytes2;
            this.cacheLock = new Object();
            this.trackedSizeBytes = new AtomicLong(0L);
            this.trackedFileCount = new AtomicInteger(0);
            this.log = Logger.Companion.withTag("SegmentDiskCache");
            this.cacheDir.mkdirs();
            List files = SequencesKt.toList((Sequence)SequencesKt.filter((Sequence)((Sequence)FilesKt.walkTopDown((File)this.cacheDir)), SegmentDiskCache::_init_$lambda$0));
            Object maxSizeBytes2 = files;
            AtomicLong atomicLong = this.trackedSizeBytes;
            long l2 = 0L;
            maxSizeBytes2 = maxSizeBytes2.iterator();
            while (maxSizeBytes2.hasNext()) {
                object = maxSizeBytes2.next();
                object = (File)object;
                l = l2;
                long l3 = it.length();
                l2 = l + l3;
            }
            l = l2;
            atomicLong.set(l);
            this.trackedFileCount.set(files.size());
            this.evictIfNeededLocked();
            Pair<Integer, Long> stats = this.stats();
            Logger $this$iv = this.log;
            $this$iv.getTag();
            it = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Info;
            if (object.getConfig().getMinSeverity().compareTo((Enum)var1_1) <= 0) {
                void var2_3;
                String cfr_ignored_0 = "\ud83d\udcbe Cache init: dir=" + this.cacheDir.getAbsolutePath() + ", segments=" + stats.getFirst() + ", size=" + var2_3.getSecond() + "MB, max=" + this.maxSizeBytes / 0x100000L + "MB";
            }
        }

        private File getCacheDir() {
            return this.cacheDir;
        }

        /*
         * WARNING - void declaration
         */
        private boolean hasVideo(String videoId) {
            Intrinsics.checkNotNullParameter((Object)videoId, (String)"videoId");
            String safeVideoId = StringsKt.replace$default((String)StringsKt.replace$default((String)StringsKt.replace$default((String)videoId, (String)"..", (String)"_", (boolean)false, (int)4, null), (String)"/", (String)"", (boolean)false, (int)4, null), (String)"\\", (String)"", (boolean)false, (int)4, null);
            if (((CharSequence)safeVideoId).length() == 0) {
                return false;
            }
            File dir = new File(this.cacheDir, safeVideoId);
            if (dir.exists() && dir.isDirectory()) {
                void var1_1;
                String[] stringArray = var1_1.list();
                boolean bl = stringArray != null ? !(stringArray.length == 0) : false;
                if (bl) {
                    return true;
                }
            }
            return false;
        }

        /*
         * WARNING - void declaration
         */
        public final void setLimit(long bytes2) {
            Object object = this.cacheLock;
            synchronized (object) {
                void var1_1;
                if (!(bytes2 > 0L)) {
                    String bytes2 = "Failed requirement.";
                    throw new IllegalArgumentException(bytes2.toString());
                }
                this.maxSizeBytes = var1_1;
                this.evictIfNeededLocked();
                return;
            }
        }

        public final long sizeBytes() {
            return this.trackedSizeBytes.get();
        }

        public final void clear() {
            Object object = this.cacheLock;
            synchronized (object) {
                Object object2;
                Object object3 = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkBottomUp((File)this.cacheDir)), SegmentDiskCache::clear$lambda$0$0);
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    object2 = object3.next();
                    if (((File)(object2 = (File)object2)).delete()) continue;
                    object3 = "No se pudo eliminar un archivo de cach\u00e9";
                    throw new IllegalStateException(object3.toString());
                }
                object3 = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkBottomUp((File)this.cacheDir)), arg_0 -> SegmentDiskCache.clear$lambda$0$2(this, arg_0));
                object3 = object3.iterator();
                while (object3.hasNext()) {
                    object2 = object3.next();
                    object2 = (File)object2;
                    ((File)object2).delete();
                }
                this.trackedSizeBytes.set(0L);
                this.trackedFileCount.set(0);
                return;
            }
        }

        /*
         * WARNING - void declaration
         */
        public static String cacheKeyFor(String url) {
            String string2;
            String string3;
            Object object;
            block8: {
                block7: {
                    CharSequence charSequence;
                    Object element$iv$iv2;
                    void $this$filterTo$iv$iv;
                    Intrinsics.checkNotNullParameter((Object)url, (String)"url");
                    try {
                        String[] stringArray = new URI(url).getPath();
                        if (stringArray == null) {
                            return String.valueOf(url.hashCode());
                        }
                        object = stringArray;
                    }
                    catch (Exception exception) {
                        return String.valueOf(url.hashCode());
                    }
                    String path = object;
                    CharSequence charSequence2 = (CharSequence)object;
                    String[] stringArray = new String[1];
                    object = stringArray;
                    stringArray[0] = "/";
                    object = StringsKt.split$default((CharSequence)charSequence2, (String[])object, (boolean)false, (int)0, (int)6, null);
                    Collection destination$iv$iv = new ArrayList();
                    for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                        String string4 = (String)element$iv$iv2;
                        if (!(((CharSequence)string4).length() > 0)) continue;
                        destination$iv$iv.add(element$iv$iv2);
                    }
                    element$iv$iv2 = (List)((Object)charSequence);
                    string3 = (String)CollectionsKt.lastOrNull((List)element$iv$iv2);
                    if (string3 == null) break block7;
                    charSequence = string3;
                    Companion;
                    element$iv$iv2 = com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$Companion.getUNSAFE_FILE_NAME();
                    String string5 = "_";
                    string3 = element$iv$iv2.replace(charSequence, string5);
                    if (string3 != null) break block8;
                }
                string3 = "resource";
            }
            String fileName = string3;
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] byArray = string2.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
            byte[] byArray2 = messageDigest.digest(byArray);
            Intrinsics.checkNotNullExpressionValue((Object)byArray2, (String)"digest(...)");
            string2 = CollectionsKt.joinToString$default((Iterable)ArraysKt.take((byte[])byArray2, (int)12), (CharSequence)"", null, null, (int)0, null, SegmentDiskCache::cacheKeyFor$lambda$1, (int)30, null);
            return string2 + "/" + (String)object;
        }

        /*
         * WARNING - void declaration
         */
        private File get(String key) {
            Intrinsics.checkNotNullParameter((Object)key, (String)"key");
            File file = this.fileForKey(key);
            if (file.exists() && file.length() > 0L) {
                void var1_1;
                file.setLastModified(System.currentTimeMillis());
                return var1_1;
            }
            return null;
        }

        public final byte[] read(String key) {
            Intrinsics.checkNotNullParameter((Object)key, (String)"key");
            Object object = this.cacheLock;
            synchronized (object) {
                Object object2;
                try {
                    Object object3;
                    void var3_4 = object2;
                    object2 = this;
                    Intrinsics.checkNotNullParameter((Object)var3_4, (String)"key");
                    object2 = ((SegmentDiskCache)object2).fileForKey((String)var3_4);
                    if (((File)object2).exists() && ((File)object2).length() > 0L) {
                        ((File)object2).setLastModified(System.currentTimeMillis());
                        object3 = object2;
                    } else {
                        object3 = null;
                    }
                    object2 = (byte[])(object3 != null ? FilesKt.readBytes(object3) : null);
                }
                catch (IOException iOException) {
                    object2 = null;
                }
                return object2;
            }
        }

        /*
         * WARNING - void declaration
         */
        public final void put(String key, byte[] data) {
            Intrinsics.checkNotNullParameter((Object)key, (String)"key");
            Intrinsics.checkNotNullParameter((Object)data, (String)"data");
            Object object = this.cacheLock;
            synchronized (object) {
                void var1_1;
                Serializable file3 = this.fileForKey(key);
                boolean existed = ((File)file3).exists();
                long previousSize = existed ? ((File)file3).length() : 0L;
                File file2 = ((File)file3).getParentFile();
                if (file2 != null) {
                    file2.mkdirs();
                }
                File temporary = Files.createTempFile(((File)file3).getParentFile().toPath(), "." + ((File)file3).getName() + ".", ".part", new FileAttribute[0]).toFile();
                try {
                    CopyOption[] copyOptionArray = (CopyOption[])new FileOutputStream(temporary).getChannel();
                    Throwable throwable = null;
                    try {
                        FileChannel channel = (FileChannel)copyOptionArray;
                        ByteBuffer buffer = ByteBuffer.wrap(data);
                        while (buffer.hasRemaining()) {
                            channel.write(buffer);
                        }
                        channel.force(true);
                    }
                    catch (Throwable throwable2) {
                        try {
                            file3 = throwable2;
                            throwable = throwable2;
                            throw file3;
                        }
                        catch (Throwable file3) {
                            CloseableKt.closeFinally((Closeable)copyOptionArray, (Throwable)throwable);
                            throw file3;
                        }
                    }
                    CloseableKt.closeFinally((Closeable)copyOptionArray, null);
                    try {
                        CopyOption[] copyOptionArray2 = new CopyOption[2];
                        copyOptionArray = copyOptionArray2;
                        copyOptionArray2[0] = StandardCopyOption.ATOMIC_MOVE;
                        copyOptionArray[1] = StandardCopyOption.REPLACE_EXISTING;
                        Files.move(temporary.toPath(), ((File)file3).toPath(), copyOptionArray);
                    }
                    catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
                        CopyOption[] copyOptionArray3 = new CopyOption[1];
                        CopyOption[] copyOptionArray4 = copyOptionArray3;
                        copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
                        Files.move(temporary.toPath(), ((File)file3).toPath(), copyOptionArray4);
                    }
                }
                finally {
                    if (temporary.exists()) {
                        temporary.delete();
                    }
                }
                ((File)file3).setLastModified(System.currentTimeMillis());
                this.trackedSizeBytes.addAndGet(var1_1.length() - previousSize);
                if (!existed) {
                    this.trackedFileCount.incrementAndGet();
                }
                this.evictIfNeededLocked();
                return;
            }
        }

        /*
         * WARNING - void declaration
         */
        public final void remove(String key) {
            Intrinsics.checkNotNullParameter((Object)key, (String)"key");
            Object object = this.cacheLock;
            synchronized (object) {
                void var1_1;
                File file = this.fileForKey(key);
                if (!file.exists()) {
                    return;
                }
                long size = file.length();
                if (var1_1.delete()) {
                    this.trackedSizeBytes.addAndGet(-size);
                    this.trackedFileCount.decrementAndGet();
                }
                return;
            }
        }

        public final Pair<Integer, Long> stats() {
            return TuplesKt.to((Object)this.trackedFileCount.get(), (Object)this.currentSizeMB());
        }

        private long currentSizeMB() {
            return this.trackedSizeBytes.get() / 0x100000L;
        }

        /*
         * WARNING - void declaration
         */
        private final File fileForKey(String key) {
            void var1_1;
            String safePath = StringsKt.replace$default((String)key, (String)"..", (String)"_", (boolean)false, (int)4, null);
            return new File(this.cacheDir, (String)var1_1);
        }

        /*
         * WARNING - void declaration
         */
        private final void evictIfNeededLocked() {
            File file22;
            long totalSize = this.trackedSizeBytes.get();
            if (totalSize <= this.maxSizeBytes) {
                return;
            }
            List list = SequencesKt.toList((Sequence)SequencesKt.filter((Sequence)((Sequence)FilesKt.walkTopDown((File)this.cacheDir)), SegmentDiskCache::evictIfNeededLocked$lambda$0));
            Iterable iterable = list;
            Object sorted = CollectionsKt.sortedWith((Iterable)iterable, (Comparator)new Comparator(){

                /*
                 * WARNING - void declaration
                 */
                public final int compare(T a, T b) {
                    void var1_1;
                    Comparable comparable;
                    a = (File)a;
                    File it = (File)comparable;
                    comparable = Long.valueOf(((File)a).lastModified());
                    return ComparisonsKt.compareValues((Comparable)comparable, (Comparable)Long.valueOf(var1_1.lastModified()));
                }
            });
            int evicted = 0;
            long freedBytes = 0L;
            sorted = sorted.iterator();
            while (sorted.hasNext()) {
                file22 = (File)sorted.next();
                if ((double)totalSize <= (double)this.maxSizeBytes * 0.8) break;
                long size = file22.length();
                if (!file22.delete()) continue;
                totalSize -= size;
                freedBytes += size;
                int file22 = evicted;
                evicted = file22 + 1;
                this.trackedFileCount.decrementAndGet();
            }
            this.trackedSizeBytes.set(totalSize);
            sorted = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkBottomUp((File)this.cacheDir)), arg_0 -> SegmentDiskCache.evictIfNeededLocked$lambda$2(this, arg_0));
            Iterator iterator = sorted.iterator();
            while (iterator.hasNext()) {
                Object e = iterator.next();
                file22 = (File)e;
                file22.delete();
            }
            if (evicted > 0) {
                void var1_2;
                void this_$iv$iv;
                Logger $this$iv = this.log;
                $this$iv.getTag();
                file22 = (BaseLogger)list;
                Severity severity$iv$iv = Severity.Info;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_2) <= 0) {
                    String cfr_ignored_0 = "\ud83d\uddd1\ufe0f EVICTION: eliminados " + evicted + " segmentos (liberados " + freedBytes / 0x100000L + "MB)";
                }
            }
        }

        private static final boolean _init_$lambda$0(File it) {
            File file;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            return file.isFile();
        }

        private static final boolean clear$lambda$0$0(File it) {
            File file;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            return file.isFile();
        }

        /*
         * WARNING - void declaration
         */
        private static final boolean clear$lambda$0$2(SegmentDiskCache this$0, File it) {
            SegmentDiskCache segmentDiskCache;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            return it.isDirectory() && !Intrinsics.areEqual((Object)var1_1, (Object)segmentDiskCache.cacheDir);
        }

        private static final CharSequence cacheKeyFor$lambda$1(byte it) {
            byte by;
            String string2 = "%02x";
            Object[] objectArray = new Object[1];
            Object[] objectArray2 = objectArray;
            objectArray[0] = by;
            String string3 = String.format(string2, Arrays.copyOf(objectArray2, objectArray2.length));
            Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"format(...)");
            return string3;
        }

        private static final boolean evictIfNeededLocked$lambda$0(File it) {
            File file;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            return file.isFile();
        }

        /*
         * WARNING - void declaration
         */
        private static final boolean evictIfNeededLocked$lambda$2(SegmentDiskCache this$0, File it) {
            SegmentDiskCache segmentDiskCache;
            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
            if (it.isDirectory() && !Intrinsics.areEqual((Object)it, (Object)segmentDiskCache.cacheDir)) {
                void var1_1;
                File[] fileArray = var1_1.listFiles();
                boolean bl = fileArray != null ? fileArray.length == 0 : false;
                if (bl) {
                    return true;
                }
            }
            return false;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;", "", "id", "", "headers", "", "", "repairCache", "", "<init>", "(JLjava/util/Map;Z)V", "getId", "()J", "getHeaders", "()Ljava/util/Map;", "getRepairCache", "()Z", "refreshedKeys", "", "getRefreshedKeys", "()Ljava/util/Set;", "transfers", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$ResourceTransfer;", "getTransfers", "KawaiiAnimesKMP:composeApp"})
    private static final class SourceSession {
        private final long id;
        private final Map<String, String> headers;
        private final boolean repairCache;
        private final Set<String> refreshedKeys;
        private final Map<String, ResourceTransfer> transfers;

        /*
         * WARNING - void declaration
         */
        public SourceSession(long id, Map<String, String> headers, boolean repairCache) {
            void var3_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(headers, (String)"headers");
            this.id = var1_1;
            this.headers = var3_2;
            this.repairCache = repairCache;
            this.refreshedKeys = new LinkedHashSet();
            this.transfers = new LinkedHashMap();
        }

        public final long getId() {
            return this.id;
        }

        public final Map<String, String> getHeaders() {
            return this.headers;
        }

        public final boolean getRepairCache() {
            return this.repairCache;
        }

        public final Set<String> getRefreshedKeys() {
            return this.refreshedKeys;
        }

        public final Map<String, ResourceTransfer> getTransfers() {
            return this.transfers;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u000bH\u00c6\u0003JD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001\u00a2\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\"\u001a\u00020#H\u00d6\u0081\u0004J\n\u0010$\u001a\u00020\tH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "", "status", "Lio/ktor/http/HttpStatusCode;", "bytes", "", "length", "", "contentType", "", "fromCache", "", "<init>", "(Lio/ktor/http/HttpStatusCode;[BLjava/lang/Long;Ljava/lang/String;Z)V", "getStatus", "()Lio/ktor/http/HttpStatusCode;", "getBytes", "()[B", "getLength", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getContentType", "()Ljava/lang/String;", "getFromCache", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Lio/ktor/http/HttpStatusCode;[BLjava/lang/Long;Ljava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class UpstreamBody {
        private final HttpStatusCode status;
        private final byte[] bytes;
        private final Long length;
        private final String contentType;
        private final boolean fromCache;

        /*
         * WARNING - void declaration
         */
        private UpstreamBody(HttpStatusCode status, byte[] bytes, Long length, String contentType, boolean fromCache) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            Intrinsics.checkNotNullParameter((Object)bytes, (String)"bytes");
            this.status = var1_1;
            this.bytes = var2_2;
            this.length = var3_3;
            this.contentType = contentType;
            this.fromCache = fromCache;
        }

        public /* synthetic */ UpstreamBody(HttpStatusCode httpStatusCode, byte[] byArray, Long l, String string2, boolean bl, int n) {
            if ((n & 8) != 0) {
                string2 = null;
            }
            if ((n & 0x10) != 0) {
                bl = false;
            }
            this(httpStatusCode, byArray, l, string2, bl);
        }

        public final HttpStatusCode getStatus() {
            return this.status;
        }

        public final byte[] getBytes() {
            return this.bytes;
        }

        public final Long getLength() {
            return this.length;
        }

        public final String getContentType() {
            return this.contentType;
        }

        public final boolean getFromCache() {
            return this.fromCache;
        }

        private HttpStatusCode component1() {
            return this.status;
        }

        private byte[] component2() {
            return this.bytes;
        }

        private Long component3() {
            return this.length;
        }

        private String component4() {
            return this.contentType;
        }

        private boolean component5() {
            return this.fromCache;
        }

        /*
         * WARNING - void declaration
         */
        private static UpstreamBody copy(HttpStatusCode status, byte[] bytes, Long length, String contentType, boolean fromCache) {
            void var3_3;
            void var2_2;
            void var1_1;
            HttpStatusCode httpStatusCode;
            Intrinsics.checkNotNullParameter((Object)status, (String)"status");
            Intrinsics.checkNotNullParameter((Object)bytes, (String)"bytes");
            return new UpstreamBody(httpStatusCode, (byte[])var1_1, (Long)var2_2, (String)var3_3, fromCache);
        }

        private static /* synthetic */ UpstreamBody copy$default$46d89ccf(UpstreamBody upstreamBody, HttpStatusCode object, byte[] object2, Long object3, String string2, boolean bl, int n) {
            if ((n & 1) != 0) {
                object = upstreamBody.status;
            }
            if ((n & 2) != 0) {
                object2 = upstreamBody.bytes;
            }
            if ((n & 4) != 0) {
                object3 = upstreamBody.length;
            }
            if ((n & 8) != 0) {
                string2 = upstreamBody.contentType;
            }
            if ((n & 0x10) != 0) {
                bl = upstreamBody.fromCache;
            }
            HttpStatusCode httpStatusCode = object;
            byte[] byArray = object2;
            Long l = object3;
            boolean bl2 = bl;
            object3 = string2;
            object2 = l;
            object = byArray;
            upstreamBody = httpStatusCode;
            Intrinsics.checkNotNullParameter((Object)httpStatusCode, (String)"status");
            Intrinsics.checkNotNullParameter((Object)object, (String)"bytes");
            return new UpstreamBody((HttpStatusCode)upstreamBody, (byte[])object, (Long)object2, (String)object3, bl2);
        }

        public final String toString() {
            return "UpstreamBody(status=" + this.status + ", bytes=" + Arrays.toString(this.bytes) + ", length=" + this.length + ", contentType=" + this.contentType + ", fromCache=" + this.fromCache + ")";
        }

        public final int hashCode() {
            int n = this.status.hashCode();
            n = n * 31 + Arrays.hashCode(this.bytes);
            n = n * 31 + (this.length == null ? 0 : ((Object)this.length).hashCode());
            n = n * 31 + (this.contentType == null ? 0 : this.contentType.hashCode());
            n = n * 31 + Boolean.hashCode(this.fromCache);
            return n;
        }

        public final boolean equals(Object other) {
            UpstreamBody upstreamBody;
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpstreamBody)) {
                return false;
            }
            upstreamBody = upstreamBody;
            if (!Intrinsics.areEqual((Object)this.status, (Object)upstreamBody.status)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.bytes, (Object)upstreamBody.bytes)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.length, (Object)upstreamBody.length)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.contentType, (Object)upstreamBody.contentType)) {
                return false;
            }
            return this.fromCache == upstreamBody.fromCache;
        }
    }
}

