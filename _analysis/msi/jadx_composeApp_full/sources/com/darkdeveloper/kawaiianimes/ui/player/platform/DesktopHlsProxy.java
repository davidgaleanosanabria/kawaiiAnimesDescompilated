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
import io.ktor.client.HttpClient;
import io.ktor.client.HttpClientConfig;
import io.ktor.client.HttpClientKt;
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
import io.ktor.server.engine.EmbeddedServer;
import io.ktor.server.engine.EmbeddedServerKt;
import io.ktor.server.routing.Route;
import io.ktor.server.routing.Routing;
import io.ktor.server.routing.RoutingBuilderKt;
import io.ktor.server.routing.RoutingRootKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.SocketTimeoutException;
import java.net.URI;
import java.net.URLEncoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.FileAttribute;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.internal.ProgressionUtilKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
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

/* JADX INFO: compiled from: DesktopHlsProxy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 S2\u00020\u0001:\u0005STUVWB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\b\b\u0002\u0010*\u001a\u00020\u0018H\u0082@¢\u0006\u0002\u0010+J&\u0010,\u001a\u00020%2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010-J$\u0010.\u001a\u00020\u00122\u0012\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e002\b\b\u0002\u00101\u001a\u00020\u0018J\u000e\u00102\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\u000eJ\u0006\u00104\u001a\u00020\u0012J\f\u00105\u001a\u00020\u0018*\u000206H\u0002J\u0018\u00107\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010)\u001a\u00020\u000bH\u0002J\u001a\u00108\u001a\u0004\u0018\u0001092\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000eH\u0002J \u0010;\u001a\u00020\u00122\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010:\u001a\u00020\u000e2\u0006\u0010<\u001a\u000209H\u0002J(\u0010=\u001a\u00020\u00182\u0006\u0010>\u001a\u00020(2\u0006\u0010<\u001a\u0002092\u0006\u0010?\u001a\u00020\u00182\u0006\u0010*\u001a\u00020\u0018H\u0002J\f\u0010@\u001a\u00020\u0018*\u000206H\u0002J\u0006\u0010A\u001a\u00020\u0012J\u0006\u0010B\u001a\u00020\u0012J4\u0010C\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020\u00182\b\b\u0002\u0010H\u001a\u00020IH\u0002J*\u0010J\u001a\u00020\u000e2\u0006\u0010K\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\b\b\u0002\u0010G\u001a\u00020\u0018H\u0002J\u0018\u0010L\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010E\u001a\u00020\u000eH\u0002J \u0010M\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\u0006\u0010F\u001a\u00020\u000e2\u0006\u0010N\u001a\u00020\u0018H\u0002J0\u0010O\u001a\u00020\u0012*\u00020P2\u0006\u0010Q\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020(2\u0012\u0010R\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e00H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R7\u0010\f\u001a\u001f\u0012\u0013\u0012\u00110\u000e¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001d\u001a\u00020\u00188F¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u001f\u001a\u00020\t8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u0014\u0010\"\u001a\u00020\u00188@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b#\u0010\u001eÊ\u0001\f\bY\u0012\b\bZ\u0012\u0004\b\u0003\u0010\u0000¨\u0006X"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "server", "Lio/ktor/server/engine/EmbeddedServer;", "currentPort", "", "source", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;", "onSourceFailed", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "message", "", "getOnSourceFailed", "()Lkotlin/jvm/functions/Function1;", "setOnSourceFailed", "(Lkotlin/jvm/functions/Function1;)V", "serverDead", "", "segmentCache", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "httpClient", "Lio/ktor/client/HttpClient;", "isRunning", "()Z", "port", "getPort", "()I", "sourceHasFailed", "getSourceHasFailed$KawaiiAnimesKMP_composeApp", "loadResource", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "url", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "session", "encryptedWithAes128", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchUpstream", "(Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateHeaders", "headers", "", "repairCache", "proxyUrl", "originalUrl", "start", "isDesktopNetworkUnavailable", "", "markServerDead", "readCached", "", "key", "putCached", "bytes", "isCompleteResource", "resourceKind", "isTransportStream", "isTimeoutFailure", "stop", "release", "rewriteM3u8", "content", "baseUrl", "queryParams", "replaceInheritedQueryParams", "sourceId", "", "resolveUrl", "uri", "rebaseCachedUrlToCurrentBase", "applyInheritedQueryParams", "replaceExisting", "applyHeaders", "Lio/ktor/client/request/HttpRequestBuilder;", "resourceUrl", "sourceHeaders", "Companion", "SourceSession", "ResourceTransfer", "UpstreamBody", "SegmentDiskCache", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 6 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 7 builders.kt\nio/ktor/client/request/BuildersKt\n+ 8 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 9 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,913:1\n102#2,2:914\n104#2:925\n133#2,2:941\n135#2:952\n133#2,2:953\n135#2:964\n71#2,2:975\n73#2:986\n102#2,2:987\n104#2:998\n164#2,2:999\n166#2:1010\n71#2,2:1011\n73#2:1022\n31#3,9:916\n31#3,9:943\n31#3,9:955\n31#3,9:977\n31#3,9:989\n31#3,9:1001\n31#3,9:1013\n1#4:926\n460#5,7:927\n117#6,7:934\n125#6,2:965\n721#7:967\n497#7:968\n722#7,3:969\n295#7,2:972\n51#7:974\n777#8:1023\n873#8,2:1024\n777#8:1026\n873#8,2:1027\n1745#8:1029\n1820#8,3:1030\n777#8:1033\n873#8,2:1034\n777#8:1036\n873#8,2:1037\n1745#8:1039\n1820#8,3:1040\n777#8:1043\n873#8,2:1044\n777#8:1046\n873#8,2:1047\n221#9,2:1049\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy\n*L\n124#1:914,2\n124#1:925\n158#1:941,2\n158#1:952\n169#1:953,2\n169#1:964\n215#1:975,2\n215#1:986\n421#1:987,2\n421#1:998\n455#1:999,2\n455#1:1010\n515#1:1011,2\n515#1:1022\n124#1:916,9\n158#1:943,9\n169#1:955,9\n215#1:977,9\n421#1:989,9\n455#1:1001,9\n515#1:1013,9\n146#1:927,7\n149#1:934,7\n149#1:965,2\n198#1:967\n198#1:968\n198#1:969,3\n198#1:972,2\n198#1:974\n837#1:1023\n837#1:1024,2\n867#1:1026\n867#1:1027,2\n868#1:1029\n868#1:1030,3\n872#1:1033\n872#1:1034,2\n873#1:1036\n873#1:1037,2\n874#1:1039\n874#1:1040,3\n877#1:1043\n877#1:1044,2\n879#1:1046\n879#1:1047,2\n901#1:1049,2\n*E\n"})
public final class DesktopHlsProxy {
    private EmbeddedServer<?, ?> server;
    private int currentPort;
    private Function1<? super String, Unit> onSourceFailed;
    private volatile boolean serverDead;
    private final HttpClient httpClient;

    @JvmField
    private static int $stable;

    @Deprecated
    private static int MPEG_TS_PACKET_SIZE = 188;

    @Deprecated
    private static int MPEG_TS_SYNC_BYTE = 71;
    private static final Companion Companion = new Companion(0);
    private static final Regex UNSAFE_FILE_NAME = new Regex("[^A-Za-z0-9._-]");
    private final Logger log = Logger.Companion.withTag("DesktopHlsProxy");
    private volatile SourceSession source = new SourceSession(0, MapsKt.emptyMap(), false);
    private final SegmentDiskCache segmentCache = DesktopEpisodeCache.INSTANCE.getCache();

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$loadResource$1, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$loadResource$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DesktopHlsProxy.kt", l = {926, 162}, nl = {927, 163}, i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "Z$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0", "Z$1", "I$0"}, n = {"url", "kind", "session", "transfer", "$this$withLock_u24default$iv", "encryptedWithAes128", "isTransportStream", "url", "kind", "session", "transfer", "$this$withLock_u24default$iv", "key", "encryptedWithAes128", "isTransportStream", "playlist"}, m = "loadResource", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DesktopHlsProxy.this.loadResource(null, null, null, false, (Continuation) this);
        }
    }

    public DesktopHlsProxy() {
        OkHttpClient upstreamClient = PlatformHttpClient_desktopKt.createDohAwareOkHttpClient().newBuilder().connectTimeout(10L, TimeUnit.SECONDS).readTimeout(30L, TimeUnit.SECONDS).callTimeout(90L, TimeUnit.SECONDS).connectionPool(new ConnectionPool(8, 5L, TimeUnit.MINUTES)).protocols(CollectionsKt.listOf(new Protocol[]{Protocol.HTTP_2, Protocol.HTTP_1_1})).build();
        this.httpClient = HttpClientKt.HttpClient(OkHttp.INSTANCE, (v1) -> {
            return _init_$lambda$0(r2, v1);
        });
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info);
    }

    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$Companion;", "", "<init>", "()V", "MPEG_TS_PACKET_SIZE", "", "MPEG_TS_SYNC_BYTE", "UNSAFE_FILE_NAME", "Lkotlin/text/Regex;", "getUNSAFE_FILE_NAME", "()Lkotlin/text/Regex;", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        public static Regex getUNSAFE_FILE_NAME() {
            return DesktopHlsProxy.UNSAFE_FILE_NAME;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00170\u0016¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SourceSession;", "", "id", "", "headers", "", "", "repairCache", "", "<init>", "(JLjava/util/Map;Z)V", "getId", "()J", "getHeaders", "()Ljava/util/Map;", "getRepairCache", "()Z", "refreshedKeys", "", "getRefreshedKeys", "()Ljava/util/Set;", "transfers", "", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$ResourceTransfer;", "getTransfers", "KawaiiAnimesKMP:composeApp"})
    static final class SourceSession {
        private final long id;
        private final Map<String, String> headers;
        private final boolean repairCache;
        private final Set<String> refreshedKeys;
        private final Map<String, ResourceTransfer> transfers;

        public SourceSession(long id, Map<String, String> map, boolean repairCache) {
            Intrinsics.checkNotNullParameter(map, "headers");
            this.id = id;
            this.headers = map;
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

    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$ResourceTransfer.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\tX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$ResourceTransfer;", "", "<init>", "()V", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "getMutex", "()Lkotlinx/coroutines/sync/Mutex;", "users", "", "getUsers", "()I", "setUsers", "(I)V", "KawaiiAnimesKMP:composeApp"})
    private static final class ResourceTransfer {
        private final Mutex mutex = MutexKt.Mutex$default(false, 1, (Object) null);
        private int users;

        public final Mutex getMutex() {
            return this.mutex;
        }

        public final int getUsers() {
            return this.users;
        }

        public final void setUsers(int i) {
            this.users = i;
        }
    }

    private Function1<String, Unit> getOnSourceFailed() {
        return this.onSourceFailed;
    }

    public final void setOnSourceFailed(Function1<? super String, Unit> function1) {
        this.onSourceFailed = function1;
    }

    private static final Unit _init_$lambda$0(OkHttpClient $upstreamClient, HttpClientConfig $this$HttpClient) {
        Intrinsics.checkNotNullParameter($this$HttpClient, "$this$HttpClient");
        $this$HttpClient.engine((v1) -> {
            return lambda$0$0(r1, v1);
        });
        return Unit.INSTANCE;
    }

    private static final Unit lambda$0$0(OkHttpClient $upstreamClient, OkHttpConfig $this$engine) {
        Intrinsics.checkNotNullParameter($this$engine, "$this$engine");
        $this$engine.setPreconfigured($upstreamClient);
        return Unit.INSTANCE;
    }

    public final boolean isRunning() {
        return this.server != null;
    }

    public final int getPort() {
        return this.currentPort;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\tHÆ\u0003J\t\u0010\u001d\u001a\u00020\u000bHÆ\u0003JD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0014\u0010 \u001a\u00020\u000b2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\"\u001a\u00020#HÖ\u0081\u0004J\n\u0010$\u001a\u00020\tHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "", "status", "Lio/ktor/http/HttpStatusCode;", "bytes", "", "length", "", "contentType", "", "fromCache", "", "<init>", "(Lio/ktor/http/HttpStatusCode;[BLjava/lang/Long;Ljava/lang/String;Z)V", "getStatus", "()Lio/ktor/http/HttpStatusCode;", "getBytes", "()[B", "getLength", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getContentType", "()Ljava/lang/String;", "getFromCache", "()Z", "component1", "component2", "component3", "component4", "component5", "copy", "(Lio/ktor/http/HttpStatusCode;[BLjava/lang/Long;Ljava/lang/String;Z)Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    static final /* data */ class UpstreamBody {
        private final HttpStatusCode status;
        private final byte[] bytes;
        private final Long length;
        private final String contentType;
        private final boolean fromCache;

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

        private static UpstreamBody copy(HttpStatusCode status, byte[] bytes, Long length, String contentType, boolean fromCache) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            return new UpstreamBody(status, bytes, length, contentType, fromCache);
        }

        public final String toString() {
            return "UpstreamBody(status=" + this.status + ", bytes=" + Arrays.toString(this.bytes) + ", length=" + this.length + ", contentType=" + this.contentType + ", fromCache=" + this.fromCache + ")";
        }

        public final int hashCode() {
            return (((((((this.status.hashCode() * 31) + Arrays.hashCode(this.bytes)) * 31) + (this.length == null ? 0 : this.length.hashCode())) * 31) + (this.contentType == null ? 0 : this.contentType.hashCode())) * 31) + Boolean.hashCode(this.fromCache);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpstreamBody)) {
                return false;
            }
            UpstreamBody upstreamBody = (UpstreamBody) other;
            return Intrinsics.areEqual(this.status, upstreamBody.status) && Intrinsics.areEqual(this.bytes, upstreamBody.bytes) && Intrinsics.areEqual(this.length, upstreamBody.length) && Intrinsics.areEqual(this.contentType, upstreamBody.contentType) && this.fromCache == upstreamBody.fromCache;
        }

        private UpstreamBody(HttpStatusCode status, byte[] bytes, Long length, String contentType, boolean fromCache) {
            Intrinsics.checkNotNullParameter(status, "status");
            Intrinsics.checkNotNullParameter(bytes, "bytes");
            this.status = status;
            this.bytes = bytes;
            this.length = length;
            this.contentType = contentType;
            this.fromCache = fromCache;
        }

        public /* synthetic */ UpstreamBody(HttpStatusCode httpStatusCode, byte[] bArr, Long l, String str, boolean z, int i) {
            this(httpStatusCode, bArr, l, (i & 8) != 0 ? null : str, (i & 16) != 0 ? false : z);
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

        private static /* synthetic */ UpstreamBody copy$default$46d89ccf(UpstreamBody upstreamBody, HttpStatusCode httpStatusCode, byte[] bArr, Long l, String str, boolean z, int i) {
            if ((i & 1) != 0) {
                httpStatusCode = upstreamBody.status;
            }
            if ((i & 2) != 0) {
                bArr = upstreamBody.bytes;
            }
            if ((i & 4) != 0) {
                l = upstreamBody.length;
            }
            if ((i & 8) != 0) {
                str = upstreamBody.contentType;
            }
            if ((i & 16) != 0) {
                z = upstreamBody.fromCache;
            }
            HttpStatusCode httpStatusCode2 = httpStatusCode;
            byte[] bArr2 = bArr;
            Intrinsics.checkNotNullParameter(httpStatusCode2, "status");
            Intrinsics.checkNotNullParameter(bArr2, "bytes");
            return new UpstreamBody(httpStatusCode2, bArr2, l, str, z);
        }
    }

    public final boolean getSourceHasFailed$KawaiiAnimesKMP_composeApp() {
        return this.serverDead;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:102:0x03e7 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:104:0x03fb A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0406  */
    /* JADX WARN: Code duplicated, block: B:107:0x040a  */
    /* JADX WARN: Code duplicated, block: B:110:0x0410  */
    /* JADX WARN: Code duplicated, block: B:111:0x0414  */
    /* JADX WARN: Code duplicated, block: B:116:0x042f  */
    /* JADX WARN: Code duplicated, block: B:119:0x043a A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:131:0x047d A[Catch: all -> 0x0492, TryCatch #1 {, blocks: (B:129:0x046a, B:131:0x047d, B:132:0x0488), top: B:162:0x046a }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0358 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:162:0x046a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x01b9 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x01d1 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:48:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:51:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:53:0x01fc  */
    /* JADX WARN: Code duplicated, block: B:55:0x0204  */
    /* JADX WARN: Code duplicated, block: B:56:0x0208  */
    /* JADX WARN: Code duplicated, block: B:59:0x020e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0212  */
    /* JADX WARN: Code duplicated, block: B:64:0x0235 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0261 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:78:0x0333  */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Code duplicated, block: B:80:0x0338 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:88:0x03a3 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x03af A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:92:0x03b8 A[Catch: all -> 0x0454, all -> 0x049d, TryCatch #2 {all -> 0x0454, blocks: (B:42:0x01b1, B:44:0x01b9, B:45:0x01d1, B:49:0x01e8, B:61:0x0213, B:64:0x0235, B:66:0x0261, B:67:0x0269, B:63:0x0219, B:69:0x0276, B:76:0x031e, B:80:0x0338, B:82:0x0358, B:84:0x0369, B:86:0x0393, B:88:0x03a3, B:90:0x03af, B:92:0x03b8, B:94:0x03c4, B:96:0x03d2, B:102:0x03e7, B:114:0x041b, B:117:0x0431, B:118:0x0439, B:104:0x03fb, B:112:0x0415, B:119:0x043a, B:75:0x0317), top: B:164:0x0045, outer: #5 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:98:0x03db  */
    /* JADX WARN: Code duplicated, block: B:99:0x03df  */
    /* JADX WARN: Not initialized variable reg: 15, insn: 0x04a7: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r15 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('transfer' com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$ResourceTransfer)])
 A[TRY_ENTER] (LINE:191), block:B:145:0x04a7 */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0455: MOVE (r0 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = 
  (r16 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY] A[D('$this$withLock_u24default$iv' kotlinx.coroutines.sync.Mutex)])
, block:B:124:0x0455 */
    public final Object loadResource(String url, StreamingResourceKind kind, SourceSession session, boolean encryptedWithAes128, Continuation<? super UpstreamBody> continuation) {
        AnonymousClass1 anonymousClass1;
        ResourceTransfer transfer;
        Mutex $this$withLock_u24default$iv;
        int i;
        boolean isTransportStream;
        String key;
        Mutex $this$withLock_u24default$iv2;
        ResourceTransfer transfer2;
        Object objFetchUpstream;
        UpstreamBody response;
        UpstreamBody upstreamBody;
        Long expectedLength;
        boolean z;
        boolean isTsResponse;
        StreamingResourceKind streamingResourceKind;
        byte[] bytes;
        boolean z2;
        boolean z3;
        Object length;
        String contentType;
        String string;
        String strSubstringBefore$default;
        int i2;
        byte[] bytes2;
        StreamingResourceKind streamingResourceKind2;
        boolean z4;
        boolean z5;
        BaseLogger this_$iv$iv;
        Object obj;
        Object obj2;
        ResourceTransfer resourceTransfer;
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
                        try {
                            Result.Companion companion = Result.Companion;
                            DesktopHlsProxy desktopHlsProxy = this;
                            obj = Result.constructor-impl(new URI(url).getPath());
                            break;
                        } catch (Throwable th) {
                            Result.Companion companion2 = Result.Companion;
                            obj = Result.constructor-impl(ResultKt.createFailure(th));
                        }
                        Object obj3 = obj;
                        String str = (String) (Result.isFailure-impl(obj3) ? null : obj3);
                        if (str == null) {
                            str = "";
                        }
                        isTransportStream = StringsKt.endsWith(str, ".ts", true);
                        synchronized (session.getTransfers()) {
                            Map<String, ResourceTransfer> transfers = session.getTransfers();
                            Object value$iv = transfers.get(url);
                            if (value$iv == null) {
                                ResourceTransfer resourceTransfer2 = new ResourceTransfer();
                                transfers.put(url, resourceTransfer2);
                                obj2 = resourceTransfer2;
                            } else {
                                obj2 = value$iv;
                            }
                            Object obj4 = obj2;
                            ResourceTransfer it = (ResourceTransfer) obj2;
                            it.setUsers(it.getUsers() + 1);
                            resourceTransfer = (ResourceTransfer) obj4;
                        }
                        transfer2 = resourceTransfer;
                        Mutex mutex = transfer2.getMutex();
                        $this$withLock_u24default$iv2 = mutex;
                        AnonymousClass1 anonymousClass3 = anonymousClass1;
                        anonymousClass3.L$0 = url;
                        anonymousClass1.L$1$5f790d9c = kind;
                        anonymousClass1.L$2$5f790d9c = session;
                        anonymousClass1.L$3$5f790d9c = transfer2;
                        anonymousClass1.L$4$5f790d9c = $this$withLock_u24default$iv2;
                        anonymousClass1.Z$0 = encryptedWithAes128;
                        anonymousClass1.Z$1 = isTransportStream;
                        anonymousClass1.label = 1;
                        if (mutex.lock((Object) null, anonymousClass3) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        if (this.source != session) {
                            SegmentDiskCache segmentDiskCache = this.segmentCache;
                            key = SegmentDiskCache.cacheKeyFor(url);
                            if (kind == StreamingResourceKind.QUALITY_PLAYLIST) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            i = i2;
                            bytes2 = readCached(session, key);
                            if (bytes2 != null) {
                                if (i == 0) {
                                    streamingResourceKind2 = kind;
                                    if (isTransportStream) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (encryptedWithAes128) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (isCompleteResource(streamingResourceKind2, bytes2, z4, z5)) {
                                        BaseLogger baseLogger = this.log;
                                        baseLogger.getTag();
                                        this_$iv$iv = baseLogger;
                                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                            String str2 = "Cache entry inválida/incompleta; redescargando " + key;
                                        }
                                        this.segmentCache.remove(key);
                                    }
                                }
                                upstreamBody = new UpstreamBody(HttpStatusCode.Companion.getOK(), bytes2, Boxing.boxLong(bytes2.length), null, true, 8);
                            }
                            AnonymousClass1 anonymousClass4 = anonymousClass1;
                            anonymousClass4.L$0 = url;
                            anonymousClass1.L$1$5f790d9c = kind;
                            anonymousClass1.L$2$5f790d9c = session;
                            anonymousClass1.L$3$5f790d9c = transfer2;
                            anonymousClass1.L$4$5f790d9c = $this$withLock_u24default$iv2;
                            anonymousClass1.L$5 = key;
                            anonymousClass1.Z$0 = encryptedWithAes128;
                            anonymousClass1.Z$1 = isTransportStream;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 2;
                            objFetchUpstream = fetchUpstream(url, kind, session, anonymousClass4);
                            if (objFetchUpstream == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (UpstreamBody) objFetchUpstream;
                            if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                                if (i == 0) {
                                    expectedLength = response.getLength();
                                    if (isTransportStream) {
                                        z = true;
                                    } else {
                                        contentType = response.getContentType();
                                        if (contentType != null || (strSubstringBefore$default = StringsKt.substringBefore$default(contentType, ';', (String) null, 2, (Object) null)) == null) {
                                            string = null;
                                        } else {
                                            string = StringsKt.trim(strSubstringBefore$default).toString();
                                        }
                                        if (StringsKt.equals(string, "video/mp2t", true)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    }
                                    isTsResponse = z;
                                    if (expectedLength == null) {
                                        streamingResourceKind = kind;
                                        bytes = response.getBytes();
                                        if (isTsResponse) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (encryptedWithAes128) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                            putCached(session, key, response.getBytes());
                                        }
                                    } else if (expectedLength.longValue() == response.getBytes().length) {
                                        streamingResourceKind = kind;
                                        bytes = response.getBytes();
                                        if (isTsResponse) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (encryptedWithAes128) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                            putCached(session, key, response.getBytes());
                                        }
                                    }
                                    int length2 = response.getBytes().length;
                                    length = response.getLength();
                                    if (length == null) {
                                        length = "unknown";
                                    }
                                    throw new IOException("Incomplete/invalid segment: received=" + length2 + ", expected=" + length);
                                }
                                if (StringsKt.contains$default(new String(response.getBytes(), Charsets.UTF_8), "#EXTM3U", false, 2, (Object) null)) {
                                    try {
                                        putCached(session, key, response.getBytes());
                                    } catch (IOException e) {
                                        BaseLogger baseLogger2 = this.log;
                                        baseLogger2.getTag();
                                        BaseLogger this_$iv$iv2 = baseLogger2;
                                        if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                            String str3 = "Failed to cache m3u8 " + key + ": " + e.getMessage();
                                        }
                                    }
                                }
                            }
                            upstreamBody = response;
                            break;
                        } else {
                            upstreamBody = new UpstreamBody(HttpStatusCode.Companion.getGone(), new byte[0], null, null, false, 24);
                        }
                        UpstreamBody upstreamBody2 = upstreamBody;
                        $this$withLock_u24default$iv2.unlock((Object) null);
                        synchronized (session.getTransfers()) {
                            ResourceTransfer resourceTransfer3 = transfer2;
                            resourceTransfer3.setUsers(resourceTransfer3.getUsers() - 1);
                            if (transfer2.getUsers() == 0) {
                                session.getTransfers().remove(url);
                            }
                            Unit unit = Unit.INSTANCE;
                        }
                        return upstreamBody2;
                    case 1:
                        isTransportStream = anonymousClass1.Z$1;
                        encryptedWithAes128 = anonymousClass1.Z$0;
                        $this$withLock_u24default$iv2 = anonymousClass1.L$4$5f790d9c;
                        transfer2 = anonymousClass1.L$3$5f790d9c;
                        session = anonymousClass1.L$2$5f790d9c;
                        kind = anonymousClass1.L$1$5f790d9c;
                        url = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        if (this.source != session) {
                            SegmentDiskCache segmentDiskCache2 = this.segmentCache;
                            key = SegmentDiskCache.cacheKeyFor(url);
                            if (kind == StreamingResourceKind.QUALITY_PLAYLIST) {
                                i2 = 1;
                            } else {
                                i2 = 0;
                            }
                            i = i2;
                            bytes2 = readCached(session, key);
                            if (bytes2 != null) {
                                if (i == 0) {
                                    streamingResourceKind2 = kind;
                                    if (isTransportStream) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (encryptedWithAes128) {
                                        z5 = true;
                                    } else {
                                        z5 = false;
                                    }
                                    if (isCompleteResource(streamingResourceKind2, bytes2, z4, z5)) {
                                        BaseLogger baseLogger3 = this.log;
                                        baseLogger3.getTag();
                                        this_$iv$iv = baseLogger3;
                                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                                            String str4 = "Cache entry inválida/incompleta; redescargando " + key;
                                        }
                                        this.segmentCache.remove(key);
                                    }
                                }
                                upstreamBody = new UpstreamBody(HttpStatusCode.Companion.getOK(), bytes2, Boxing.boxLong(bytes2.length), null, true, 8);
                            }
                            AnonymousClass1 anonymousClass5 = anonymousClass1;
                            anonymousClass5.L$0 = url;
                            anonymousClass1.L$1$5f790d9c = kind;
                            anonymousClass1.L$2$5f790d9c = session;
                            anonymousClass1.L$3$5f790d9c = transfer2;
                            anonymousClass1.L$4$5f790d9c = $this$withLock_u24default$iv2;
                            anonymousClass1.L$5 = key;
                            anonymousClass1.Z$0 = encryptedWithAes128;
                            anonymousClass1.Z$1 = isTransportStream;
                            anonymousClass1.I$0 = i;
                            anonymousClass1.label = 2;
                            objFetchUpstream = fetchUpstream(url, kind, session, anonymousClass5);
                            if (objFetchUpstream == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            response = (UpstreamBody) objFetchUpstream;
                            if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                                if (i == 0) {
                                    expectedLength = response.getLength();
                                    if (isTransportStream) {
                                        contentType = response.getContentType();
                                        if (contentType != null) {
                                            string = null;
                                        } else {
                                            string = null;
                                        }
                                        if (StringsKt.equals(string, "video/mp2t", true)) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                    } else {
                                        z = true;
                                    }
                                    isTsResponse = z;
                                    if (expectedLength == null) {
                                        streamingResourceKind = kind;
                                        bytes = response.getBytes();
                                        if (isTsResponse) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (encryptedWithAes128) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                            putCached(session, key, response.getBytes());
                                        }
                                    } else if (expectedLength.longValue() == response.getBytes().length) {
                                        streamingResourceKind = kind;
                                        bytes = response.getBytes();
                                        if (isTsResponse) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (encryptedWithAes128) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                            putCached(session, key, response.getBytes());
                                        }
                                    }
                                    int length3 = response.getBytes().length;
                                    length = response.getLength();
                                    if (length == null) {
                                        length = "unknown";
                                    }
                                    throw new IOException("Incomplete/invalid segment: received=" + length3 + ", expected=" + length);
                                }
                                if (StringsKt.contains$default(new String(response.getBytes(), Charsets.UTF_8), "#EXTM3U", false, 2, (Object) null)) {
                                    putCached(session, key, response.getBytes());
                                }
                            }
                            upstreamBody = response;
                            break;
                        } else {
                            upstreamBody = new UpstreamBody(HttpStatusCode.Companion.getGone(), new byte[0], null, null, false, 24);
                        }
                        UpstreamBody upstreamBody3 = upstreamBody;
                        $this$withLock_u24default$iv2.unlock((Object) null);
                        synchronized (session.getTransfers()) {
                            ResourceTransfer resourceTransfer4 = transfer2;
                            resourceTransfer4.setUsers(resourceTransfer4.getUsers() - 1);
                            if (transfer2.getUsers() == 0) {
                                session.getTransfers().remove(url);
                            }
                            Unit unit2 = Unit.INSTANCE;
                            return upstreamBody3;
                        }
                    case 2:
                        i = anonymousClass1.I$0;
                        isTransportStream = anonymousClass1.Z$1;
                        encryptedWithAes128 = anonymousClass1.Z$0;
                        key = (String) anonymousClass1.L$5;
                        $this$withLock_u24default$iv2 = anonymousClass1.L$4$5f790d9c;
                        transfer2 = anonymousClass1.L$3$5f790d9c;
                        session = anonymousClass1.L$2$5f790d9c;
                        kind = anonymousClass1.L$1$5f790d9c;
                        url = (String) anonymousClass1.L$0;
                        ResultKt.throwOnFailure($result);
                        objFetchUpstream = $result;
                        response = (UpstreamBody) objFetchUpstream;
                        if (Intrinsics.areEqual(response.getStatus(), HttpStatusCode.Companion.getOK())) {
                            if (i == 0) {
                                expectedLength = response.getLength();
                                if (isTransportStream) {
                                    contentType = response.getContentType();
                                    if (contentType != null) {
                                        string = null;
                                    } else {
                                        string = null;
                                    }
                                    if (StringsKt.equals(string, "video/mp2t", true)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                } else {
                                    z = true;
                                }
                                isTsResponse = z;
                                if (expectedLength == null) {
                                    streamingResourceKind = kind;
                                    bytes = response.getBytes();
                                    if (isTsResponse) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (encryptedWithAes128) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                        putCached(session, key, response.getBytes());
                                    }
                                } else if (expectedLength.longValue() == response.getBytes().length) {
                                    streamingResourceKind = kind;
                                    bytes = response.getBytes();
                                    if (isTsResponse) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (encryptedWithAes128) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (isCompleteResource(streamingResourceKind, bytes, z2, z3)) {
                                        putCached(session, key, response.getBytes());
                                    }
                                }
                                int length4 = response.getBytes().length;
                                length = response.getLength();
                                if (length == null) {
                                    length = "unknown";
                                }
                                throw new IOException("Incomplete/invalid segment: received=" + length4 + ", expected=" + length);
                            }
                            if (StringsKt.contains$default(new String(response.getBytes(), Charsets.UTF_8), "#EXTM3U", false, 2, (Object) null)) {
                                putCached(session, key, response.getBytes());
                            }
                            break;
                        }
                        upstreamBody = response;
                        UpstreamBody upstreamBody4 = upstreamBody;
                        $this$withLock_u24default$iv2.unlock((Object) null);
                        synchronized (session.getTransfers()) {
                            ResourceTransfer resourceTransfer5 = transfer2;
                            resourceTransfer5.setUsers(resourceTransfer5.getUsers() - 1);
                            if (transfer2.getUsers() == 0) {
                                session.getTransfers().remove(url);
                            }
                            Unit unit3 = Unit.INSTANCE;
                            return upstreamBody4;
                        }
                    default:
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } catch (Throwable th2) {
                $this$withLock_u24default$iv.unlock((Object) null);
                throw th2;
            }
        } catch (Throwable th3) {
            synchronized (session.getTransfers()) {
                transfer.setUsers(transfer.getUsers() - 1);
                if (transfer.getUsers() == 0) {
                    session.getTransfers().remove(url);
                }
                Unit unit4 = Unit.INSTANCE;
                throw th3;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetchUpstream(String url, StreamingResourceKind kind, SourceSession session, Continuation<? super UpstreamBody> continuation) {
        HttpClient $this$prepareGet$iv = this.httpClient;
        HttpRequestBuilder $this$prepareGet_u24lambda_u240$iv = new HttpRequestBuilder();
        HttpRequestKt.url($this$prepareGet_u24lambda_u240$iv, url);
        applyHeaders($this$prepareGet_u24lambda_u240$iv, url, kind, session.getHeaders());
        $this$prepareGet_u24lambda_u240$iv.setMethod(HttpMethod.Get);
        return new HttpStatement($this$prepareGet_u24lambda_u240$iv, $this$prepareGet$iv).execute(new AnonymousClass3(kind, null), continuation);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$fetchUpstream$3, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$fetchUpstream$3.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$UpstreamBody;", "response", "Lio/ktor/client/statement/HttpResponse;"})
    @DebugMetadata(f = "DesktopHlsProxy.kt", l = {202, 203}, nl = {203, 201}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"response", "response"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$fetchUpstream$3", v = 2)
    static final class AnonymousClass3 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super UpstreamBody>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ StreamingResourceKind $kind;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(StreamingResourceKind $kind, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$kind = $kind;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass3 = new AnonymousClass3(this.$kind, continuation);
            anonymousClass3.L$0 = value;
            return anonymousClass3;
        }

        private Object invoke(HttpResponse p1, Continuation<? super UpstreamBody> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Object rawBytes;
            Object objBodyAsText$default;
            byte[] bytes;
            HttpMessage httpMessage = (HttpResponse) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (this.$kind != StreamingResourceKind.QUALITY_PLAYLIST) {
                        this.L$0 = httpMessage;
                        this.label = 2;
                        rawBytes = ReadersKt.readRawBytes(httpMessage, (Continuation) this);
                        if (rawBytes == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        bytes = (byte[]) rawBytes;
                        byte[] bytes2 = bytes;
                        return new UpstreamBody(httpMessage.getStatus(), bytes2, HttpMessagePropertiesKt.contentLength(httpMessage), httpMessage.getHeaders().get("Content-Type"), false, 16);
                    }
                    this.L$0 = httpMessage;
                    this.label = 1;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(httpMessage, (Charset) null, (Continuation) this, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bytes = ((String) objBodyAsText$default).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bytes3 = bytes;
                    return new UpstreamBody(httpMessage.getStatus(), bytes3, HttpMessagePropertiesKt.contentLength(httpMessage), httpMessage.getHeaders().get("Content-Type"), false, 16);
                case 1:
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    bytes = ((String) objBodyAsText$default).getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    byte[] bytes4 = bytes;
                    return new UpstreamBody(httpMessage.getStatus(), bytes4, HttpMessagePropertiesKt.contentLength(httpMessage), httpMessage.getHeaders().get("Content-Type"), false, 16);
                case 2:
                    ResultKt.throwOnFailure($result);
                    rawBytes = $result;
                    bytes = (byte[]) rawBytes;
                    byte[] bytes5 = bytes;
                    return new UpstreamBody(httpMessage.getStatus(), bytes5, HttpMessagePropertiesKt.contentLength(httpMessage), httpMessage.getHeaders().get("Content-Type"), false, 16);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((HttpResponse) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    public final synchronized void updateHeaders(Map<String, String> headers, boolean repairCache) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.source = new SourceSession(this.source.getId() + 1, MapsKt.toMap(headers), repairCache);
        this.serverDead = false;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str = "Headers updated: " + headers.size() + " entries";
        }
    }

    public final String proxyUrl(String originalUrl) throws UnsupportedEncodingException {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        String encoded = URLEncoder.encode(originalUrl, "UTF-8");
        return "http://127.0.0.1:" + this.currentPort + "/hls?url=" + encoded + "&source=" + this.source.getId();
    }

    public final void start() {
        if (isRunning()) {
            return;
        }
        ServerSocket serverSocket = new ServerSocket(0, 50, InetAddress.getByName("127.0.0.1"));
        try {
            int localPort = serverSocket.getLocalPort();
            CloseableKt.closeFinally(serverSocket, (Throwable) null);
            this.currentPort = localPort;
            EmbeddedServer<?, ?> embeddedServerEmbeddedServer$default = EmbeddedServerKt.embeddedServer$default(CIO.INSTANCE, this.currentPort, "127.0.0.1", (List) null, new AnonymousClass2(null), 8, (Object) null);
            embeddedServerEmbeddedServer$default.start(false);
            Pair<Integer, Long> pairStats = this.segmentCache.stats();
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                String str = "🚀 Proxy started on port " + this.currentPort + " | Cache: " + pairStats.getFirst() + " segments, " + pairStats.getSecond() + "MB en disco, max=1GB";
            }
            this.server = embeddedServerEmbeddedServer$default;
        } catch (Throwable th) {
            CloseableKt.closeFinally(serverSocket, (Throwable) null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2, reason: invalid class name */
    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$start$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lio/ktor/server/application/Application;"})
    @DebugMetadata(f = "DesktopHlsProxy.kt", l = {}, nl = {}, i = {}, s = {}, n = {}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$start$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<Application, Continuation<? super Unit>, Object> {
        private int label;
        private /* synthetic */ Object L$0;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = DesktopHlsProxy.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(Application p1, Continuation<? super Unit> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        public final Object invokeSuspend(Object $result) {
            Application $this$embeddedServer = (Application) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ResultKt.throwOnFailure($result);
            DesktopHlsProxy desktopHlsProxy = DesktopHlsProxy.this;
            RoutingRootKt.routing($this$embeddedServer, (v1) -> {
                return invokeSuspend$lambda$0(r1, v1);
            });
            return Unit.INSTANCE;
        }

        private static final Unit invokeSuspend$lambda$0(DesktopHlsProxy this$0, Routing $this$routing) {
            RoutingBuilderKt.get((Route) $this$routing, "/hls", new DesktopHlsProxy$start$2$1$1(this$0, null));
            RoutingBuilderKt.get((Route) $this$routing, "/seg", new DesktopHlsProxy$start$2$1$2(this$0, null));
            return Unit.INSTANCE;
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((Application) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    private static boolean isDesktopNetworkUnavailable(Throwable $this$isDesktopNetworkUnavailable) {
        Throwable cause = $this$isDesktopNetworkUnavailable;
        while (true) {
            Throwable current = cause;
            if (current != null) {
                String detail = (Reflection.getOrCreateKotlinClass(current.getClass()).getSimpleName() + ": " + current.getMessage()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(detail, "toLowerCase(...)");
                if (StringsKt.contains$default(detail, "network is unreachable", false, 2, (Object) null) || StringsKt.contains$default(detail, "network is down", false, 2, (Object) null) || StringsKt.contains$default(detail, "no route to host", false, 2, (Object) null) || StringsKt.contains$default(detail, "enetunreach", false, 2, (Object) null) || StringsKt.contains$default(detail, "enetdown", false, 2, (Object) null)) {
                    return true;
                }
                cause = current.getCause();
            } else {
                return false;
            }
        }
    }

    private final void markServerDead(String message, SourceSession session) {
        Function1<? super String, Unit> function1;
        Function1<? super String, Unit> function2;
        synchronized (this) {
            if (this.source != session || this.serverDead) {
                function1 = null;
            } else {
                this.serverDead = true;
                function1 = this.onSourceFailed;
            }
            function2 = function1;
        }
        if (function2 != null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str = "HLS source marked as dead: " + message;
            }
            function2.invoke(message);
        }
    }

    private final byte[] readCached(SourceSession session, String key) {
        byte[] bArr;
        byte[] bArr2;
        synchronized (this) {
            if (this.source != session) {
                bArr = null;
            } else if (session.getRepairCache() && session.getRefreshedKeys().add(key)) {
                this.segmentCache.remove(key);
                bArr = null;
            } else {
                bArr = this.segmentCache.read(key);
            }
            bArr2 = bArr;
        }
        return bArr2;
    }

    private final void putCached(SourceSession session, String key, byte[] bytes) {
        synchronized (this) {
            if (this.source == session) {
                this.segmentCache.put(key, bytes);
            }
            Unit unit = Unit.INSTANCE;
        }
    }

    private static boolean isCompleteResource(StreamingResourceKind resourceKind, byte[] bytes, boolean isTransportStream, boolean encryptedWithAes128) {
        if (bytes.length == 0) {
            return false;
        }
        if (resourceKind == StreamingResourceKind.ENCRYPTION_KEY) {
            return true;
        }
        if (!isTransportStream && !encryptedWithAes128) {
            return true;
        }
        String prefix = StringsKt.trimStart(StringsKt.decodeToString$default(bytes, 0, Math.min(bytes.length, 64), false, 5, (Object) null)).toString();
        if (StringsKt.startsWith(prefix, "<html", true) || StringsKt.startsWith(prefix, "<!doctype", true) || StringsKt.startsWith(prefix, "{\"error", true)) {
            return false;
        }
        if (encryptedWithAes128) {
            return bytes.length % 16 == 0;
        }
        if (bytes.length % 188 != 0) {
            return false;
        }
        int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(0, bytes.length - 1, 188);
        if (progressionLastElement >= 0) {
            for (int offset = 0; bytes[offset] == 71; offset += 188) {
                if (offset == progressionLastElement) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    private static boolean isTimeoutFailure(Throwable $this$isTimeoutFailure) {
        Throwable cause = $this$isTimeoutFailure;
        while (true) {
            Throwable current = cause;
            if (current != null) {
                if (current instanceof SocketTimeoutException) {
                    return true;
                }
                String message = current.getMessage();
                boolean z = message != null && StringsKt.contains(message, "timeout", true);
                if (z) {
                    return true;
                }
                cause = current.getCause();
            } else {
                return false;
            }
        }
    }

    private void stop() {
        EmbeddedServer<?, ?> embeddedServer = this.server;
        if (embeddedServer != null) {
            embeddedServer.stop(100L, 500L);
        }
        this.server = null;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
    }

    /* JADX INFO: compiled from: DesktopHlsProxy.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012J\u000e\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0005J\u0006\u0010\u0018\u001a\u00020\u0005J\u0006\u0010\u0019\u001a\u00020\u0016J\u000e\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u001b\u001a\u00020\u0012J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u001d\u001a\u00020\u0012J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u001d\u001a\u00020\u0012J\u0016\u0010 \u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u001fJ\u000e\u0010\"\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u0012J\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00050$J\u0006\u0010&\u001a\u00020\u0005J\u0010\u0010'\u001a\u00020\u00032\u0006\u0010\u001d\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0016H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b*\u0012\b\b+\u0012\u0004\b\u0003\u0010\u0000¨\u0006)"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache;", "", "cacheDir", "Ljava/io/File;", "maxSizeBytes", "", "<init>", "(Ljava/io/File;J)V", "getCacheDir", "()Ljava/io/File;", "cacheLock", "trackedSizeBytes", "Ljava/util/concurrent/atomic/AtomicLong;", "trackedFileCount", "Ljava/util/concurrent/atomic/AtomicInteger;", "hasVideo", "", "videoId", "", "log", "Lco/touchlab/kermit/Logger;", "setLimit", "", "bytes", "sizeBytes", "clear", "cacheKeyFor", "url", "get", "key", "read", "", "put", "data", "remove", "stats", "Lkotlin/Pair;", "", "currentSizeMB", "fileForKey", "evictIfNeededLocked", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @SourceDebugExtension({"SMAP\nDesktopHlsProxy.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 Logger.kt\nco/touchlab/kermit/Logger\n+ 4 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 5 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,913:1\n1#2:914\n102#3,2:915\n104#3:926\n102#3,2:937\n104#3:948\n31#4,9:917\n31#4,9:939\n1644#5,2:927\n1644#5,2:929\n1644#5,2:935\n777#6:931\n873#6,2:932\n1227#6:934\n*S KotlinDebug\n*F\n+ 1 DesktopHlsProxy.kt\ncom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopHlsProxy$SegmentDiskCache\n*L\n561#1:915,2\n561#1:926\n712#1:937,2\n712#1:948\n561#1:917,9\n712#1:939,9\n573#1:927,2\n577#1:929,2\n709#1:935,2\n589#1:931\n589#1:932,2\n692#1:934\n*E\n"})
    public static final class SegmentDiskCache {
        private final File cacheDir;
        private long maxSizeBytes;
        private final Object cacheLock;
        private final AtomicLong trackedSizeBytes;
        private final AtomicInteger trackedFileCount;
        private final Logger log;

        @JvmField
        private static int $stable;

        public SegmentDiskCache(File cacheDir, long maxSizeBytes) {
            Intrinsics.checkNotNullParameter(cacheDir, "cacheDir");
            this.cacheDir = cacheDir;
            this.maxSizeBytes = maxSizeBytes;
            this.cacheLock = new Object();
            this.trackedSizeBytes = new AtomicLong(0L);
            this.trackedFileCount = new AtomicInteger(0);
            this.log = Logger.Companion.withTag("SegmentDiskCache");
            this.cacheDir.mkdirs();
            List<File> files = SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(this.cacheDir), SegmentDiskCache::_init_$lambda$0));
            AtomicLong atomicLong = this.trackedSizeBytes;
            long length = 0;
            for (File it : files) {
                length += it.length();
            }
            atomicLong.set(length);
            this.trackedFileCount.set(files.size());
            evictIfNeededLocked();
            Pair<Integer, Long> pairStats = stats();
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) > 0) {
                return;
            }
            String str = "💾 Cache init: dir=" + this.cacheDir.getAbsolutePath() + ", segments=" + pairStats.getFirst() + ", size=" + pairStats.getSecond() + "MB, max=" + (this.maxSizeBytes / 1048576) + "MB";
        }

        private File getCacheDir() {
            return this.cacheDir;
        }

        private boolean hasVideo(String videoId) {
            boolean z;
            Intrinsics.checkNotNullParameter(videoId, "videoId");
            String safeVideoId = StringsKt.replace$default(StringsKt.replace$default(StringsKt.replace$default(videoId, "..", "_", false, 4, (Object) null), "/", "", false, 4, (Object) null), "\\", "", false, 4, (Object) null);
            if (safeVideoId.length() == 0) {
                return false;
            }
            File dir = new File(this.cacheDir, safeVideoId);
            if (!dir.exists() || !dir.isDirectory()) {
                return false;
            }
            String[] list = dir.list();
            if (list != null) {
                z = !(list.length == 0);
            } else {
                z = false;
            }
            return z;
        }

        private static final boolean _init_$lambda$0(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFile();
        }

        public final void setLimit(long bytes) {
            synchronized (this.cacheLock) {
                try {
                    if (!(bytes > 0)) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                    this.maxSizeBytes = bytes;
                    evictIfNeededLocked();
                    Unit unit = Unit.INSTANCE;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public final long sizeBytes() {
            return this.trackedSizeBytes.get();
        }

        public final void clear() {
            synchronized (this.cacheLock) {
                Iterator it = SequencesKt.filter(FilesKt.walkBottomUp(this.cacheDir), SegmentDiskCache::clear$lambda$0$0).iterator();
                while (it.hasNext()) {
                    if (!((File) it.next()).delete()) {
                        throw new IllegalStateException("No se pudo eliminar un archivo de caché".toString());
                    }
                }
                Iterator it2 = SequencesKt.filter(FilesKt.walkBottomUp(this.cacheDir), (v1) -> {
                    return clear$lambda$0$2(r1, v1);
                }).iterator();
                while (it2.hasNext()) {
                    ((File) it2.next()).delete();
                }
                this.trackedSizeBytes.set(0L);
                this.trackedFileCount.set(0);
                Unit unit = Unit.INSTANCE;
            }
        }

        private static final boolean clear$lambda$0$0(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFile();
        }

        private static final boolean clear$lambda$0$2(SegmentDiskCache this$0, File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isDirectory() && !Intrinsics.areEqual(it, this$0.cacheDir);
        }

        /* JADX WARN: Code duplicated, block: B:24:0x00bb  */
        public static String cacheKeyFor(String url) throws NoSuchAlgorithmException {
            String strReplace;
            Intrinsics.checkNotNullParameter(url, "url");
            try {
                String path = new URI(url).getPath();
                if (path == null) {
                    return String.valueOf(url.hashCode());
                }
                Iterable $this$filterTo$iv$iv = StringsKt.split$default(path, new String[]{"/"}, false, 0, 6, (Object) null);
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    if (((String) element$iv$iv).length() > 0) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                String str = (String) CollectionsKt.lastOrNull((List) destination$iv$iv);
                if (str != null) {
                    String str2 = str;
                    Companion unused = DesktopHlsProxy.Companion;
                    strReplace = Companion.getUNSAFE_FILE_NAME().replace(str2, "_");
                    if (strReplace == null) {
                        strReplace = "resource";
                    }
                } else {
                    strReplace = "resource";
                }
                String fileName = strReplace;
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bytes = path.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                byte[] bArrDigest = messageDigest.digest(bytes);
                Intrinsics.checkNotNullExpressionValue(bArrDigest, "digest(...)");
                return CollectionsKt.joinToString$default(ArraysKt.take(bArrDigest, 12), "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (v0) -> {
                    return cacheKeyFor$lambda$1(v0);
                }, 30, (Object) null) + "/" + fileName;
            } catch (Exception unused2) {
                return String.valueOf(url.hashCode());
            }
        }

        private static final CharSequence cacheKeyFor$lambda$1(byte it) {
            Object[] objArr = {Byte.valueOf(it)};
            String str = String.format("%02x", Arrays.copyOf(objArr, objArr.length));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        private File get(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            File file = fileForKey(key);
            if (file.exists() && file.length() > 0) {
                file.setLastModified(System.currentTimeMillis());
                return file;
            }
            return null;
        }

        public final void put(String key, byte[] data) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(data, "data");
            synchronized (this.cacheLock) {
                File file = fileForKey(key);
                boolean existed = file.exists();
                long previousSize = existed ? file.length() : 0L;
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                File temporary = Files.createTempFile(file.getParentFile().toPath(), "." + file.getName() + ".", ".part", new FileAttribute[0]).toFile();
                try {
                    FileChannel channel = new FileOutputStream(temporary).getChannel();
                    try {
                        FileChannel channel2 = channel;
                        ByteBuffer buffer = ByteBuffer.wrap(data);
                        while (buffer.hasRemaining()) {
                            channel2.write(buffer);
                        }
                        channel2.force(true);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(channel, (Throwable) null);
                        try {
                            Files.move(temporary.toPath(), file.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
                        } catch (AtomicMoveNotSupportedException unused) {
                            Files.move(temporary.toPath(), file.toPath(), StandardCopyOption.REPLACE_EXISTING);
                        }
                        if (temporary.exists()) {
                            temporary.delete();
                        }
                        file.setLastModified(System.currentTimeMillis());
                        this.trackedSizeBytes.addAndGet(file.length() - previousSize);
                        if (!existed) {
                            this.trackedFileCount.incrementAndGet();
                        }
                        evictIfNeededLocked();
                        Unit unit2 = Unit.INSTANCE;
                    } catch (Throwable th) {
                        CloseableKt.closeFinally(channel, (Throwable) null);
                        throw th;
                    }
                } catch (Throwable th2) {
                    if (temporary.exists()) {
                        temporary.delete();
                    }
                    throw th2;
                }
            }
        }

        public final void remove(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized (this.cacheLock) {
                File file = fileForKey(key);
                if (file.exists()) {
                    long size = file.length();
                    if (file.delete()) {
                        this.trackedSizeBytes.addAndGet(-size);
                        this.trackedFileCount.decrementAndGet();
                    }
                    Unit unit = Unit.INSTANCE;
                }
            }
        }

        public final Pair<Integer, Long> stats() {
            return TuplesKt.to(Integer.valueOf(this.trackedFileCount.get()), Long.valueOf(currentSizeMB()));
        }

        private long currentSizeMB() {
            return this.trackedSizeBytes.get() / 1048576;
        }

        private final File fileForKey(String key) {
            String safePath = StringsKt.replace$default(key, "..", "_", false, 4, (Object) null);
            return new File(this.cacheDir, safePath);
        }

        private final void evictIfNeededLocked() {
            long j = this.trackedSizeBytes.get();
            long totalSize = j;
            if (j <= this.maxSizeBytes) {
                return;
            }
            List<File> sorted = CollectionsKt.sortedWith(SequencesKt.toList(SequencesKt.filter(FilesKt.walkTopDown(this.cacheDir), SegmentDiskCache::evictIfNeededLocked$lambda$0)), new Comparator() { // from class: com.darkdeveloper.kawaiianimes.ui.player.platform.DesktopHlsProxy$SegmentDiskCache$evictIfNeededLocked$$inlined$sortedBy$1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t, T t2) {
                    File it = (File) t2;
                    return ComparisonsKt.compareValues(Long.valueOf(((File) t).lastModified()), Long.valueOf(it.lastModified()));
                }
            });
            int evicted = 0;
            long freedBytes = 0;
            for (File file : sorted) {
                if (totalSize <= this.maxSizeBytes * 0.8d) {
                    break;
                }
                long size = file.length();
                if (file.delete()) {
                    totalSize -= size;
                    freedBytes += size;
                    evicted++;
                    this.trackedFileCount.decrementAndGet();
                }
            }
            this.trackedSizeBytes.set(totalSize);
            Iterator it = SequencesKt.filter(FilesKt.walkBottomUp(this.cacheDir), (v1) -> {
                return evictIfNeededLocked$lambda$2(r1, v1);
            }).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
            if (evicted > 0) {
                BaseLogger baseLogger = this.log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                    String str = "🗑️ EVICTION: eliminados " + evicted + " segmentos (liberados " + (freedBytes / 1048576) + "MB)";
                }
            }
        }

        private static final boolean evictIfNeededLocked$lambda$0(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return it.isFile();
        }

        private static final boolean evictIfNeededLocked$lambda$2(SegmentDiskCache this$0, File it) {
            boolean z;
            Intrinsics.checkNotNullParameter(it, "it");
            if (!it.isDirectory() || Intrinsics.areEqual(it, this$0.cacheDir)) {
                return false;
            }
            File[] fileArrListFiles = it.listFiles();
            if (fileArrListFiles != null) {
                z = fileArrListFiles.length == 0;
            } else {
                z = false;
            }
            return z;
        }

        public final byte[] read(String key) {
            byte[] bytes;
            byte[] bArr;
            File file;
            Intrinsics.checkNotNullParameter(key, "key");
            synchronized (this.cacheLock) {
                try {
                    Intrinsics.checkNotNullParameter(key, "key");
                    File fileFileForKey = fileForKey(key);
                    if (fileFileForKey.exists() && fileFileForKey.length() > 0) {
                        fileFileForKey.setLastModified(System.currentTimeMillis());
                        file = fileFileForKey;
                    } else {
                        file = null;
                    }
                    bytes = file != null ? FilesKt.readBytes(file) : null;
                } catch (IOException unused) {
                    bytes = null;
                }
                bArr = bytes;
            }
            return bArr;
        }
    }

    private static /* synthetic */ String rewriteM3u8$default$5a2a2ffe(DesktopHlsProxy desktopHlsProxy, String str, String str2, String str3, boolean z, long j, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        if ((i & 16) != 0) {
            j = desktopHlsProxy.source.getId();
        }
        return desktopHlsProxy.rewriteM3u8(str, str2, str3, z, j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String rewriteM3u8(String content, String baseUrl, String queryParams, boolean replaceInheritedQueryParams, long sourceId) throws UnsupportedEncodingException {
        MatchResult match;
        String str;
        StringBuilder result = new StringBuilder();
        String proxyHost = "127.0.0.1:" + this.currentPort;
        boolean encryptedWithAes128 = false;
        Iterator it = StringsKt.lines(content).iterator();
        while (it.hasNext()) {
            String trimmed = StringsKt.trim((String) it.next()).toString();
            if (!(trimmed.length() == 0)) {
                if (StringsKt.startsWith$default(trimmed, "#", false, 2, (Object) null)) {
                    boolean isKey = StringsKt.startsWith$default(trimmed, "#EXT-X-KEY:", false, 2, (Object) null);
                    if (isKey) {
                        String attributes = StringsKt.substringAfter$default(trimmed, ':', (String) null, 2, (Object) null);
                        HlsPlaylistSupport hlsPlaylistSupport = HlsPlaylistSupport.INSTANCE;
                        String keyFormat = HlsPlaylistSupport.extractAttribute(attributes, "KEYFORMAT");
                        if (keyFormat == null || Intrinsics.areEqual(keyFormat, "identity")) {
                            HlsPlaylistSupport hlsPlaylistSupport2 = HlsPlaylistSupport.INSTANCE;
                            encryptedWithAes128 = Intrinsics.areEqual(HlsPlaylistSupport.extractAttribute(attributes, "METHOD"), "AES-128");
                        }
                    }
                    if (StringsKt.contains$default(trimmed, "URI=\"", false, 2, (Object) null) && (match = Regex.find$default(new Regex("URI=\"([^\"]+)\""), trimmed, 0, 2, (Object) null)) != null) {
                        String originalUri = (String) match.getGroupValues().get(1);
                        String absoluteUri = resolveUrl(originalUri, baseUrl, queryParams, replaceInheritedQueryParams);
                        String encoded = URLEncoder.encode(absoluteUri, "UTF-8");
                        String endpoint = StringsKt.contains$default(absoluteUri, ".m3u8", false, 2, (Object) null) ? "hls" : "seg";
                        if (isKey) {
                            str = "&kind=key";
                        } else {
                            str = (Intrinsics.areEqual(endpoint, "seg") && encryptedWithAes128) ? "&aes128=1" : "";
                        }
                        String resourceSuffix = str;
                        String proxyUri = "http://" + proxyHost + "/" + endpoint + "?url=" + encoded + resourceSuffix + "&source=" + sourceId;
                        result.append(StringsKt.replace$default(trimmed, originalUri, proxyUri, false, 4, (Object) null)).append('\n');
                    } else {
                        result.append(trimmed).append('\n');
                    }
                } else {
                    String absoluteUri2 = resolveUrl(trimmed, baseUrl, queryParams, replaceInheritedQueryParams);
                    String encoded2 = URLEncoder.encode(absoluteUri2, "UTF-8");
                    String str2 = StringsKt.contains$default(absoluteUri2, ".m3u8", false, 2, (Object) null) ? "hls" : "seg";
                    String endpoint2 = str2;
                    String resourceSuffix2 = (Intrinsics.areEqual(str2, "seg") && encryptedWithAes128) ? "&aes128=1" : "";
                    result.append("http://" + proxyHost + "/" + endpoint2 + "?url=" + encoded2 + resourceSuffix2 + "&source=" + sourceId).append('\n');
                }
            }
        }
        String string = result.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private static /* synthetic */ String resolveUrl$default$7106de1c(DesktopHlsProxy desktopHlsProxy, String str, String str2, String str3, boolean z, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        return desktopHlsProxy.resolveUrl(str, str2, str3, z);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x006b  */
    private final String resolveUrl(String uri, String baseUrl, String queryParams, boolean replaceInheritedQueryParams) {
        String str;
        String string;
        String str2;
        String strSubstring;
        String strSubstring2;
        try {
            string = new URI(baseUrl).resolve(uri).toString();
        } catch (Exception unused) {
            if (StringsKt.startsWith$default(uri, "http://", false, 2, (Object) null) || StringsKt.startsWith$default(uri, "https://", false, 2, (Object) null)) {
                str = uri;
            } else if (StringsKt.startsWith$default(uri, "/", false, 2, (Object) null)) {
                MatchResult matchResultFind$default = Regex.find$default(new Regex("^(https?://[^/]+)"), baseUrl, 0, 2, (Object) null);
                if (matchResultFind$default != null) {
                    List groupValues = matchResultFind$default.getGroupValues();
                    if (groupValues != null) {
                        str2 = (String) groupValues.get(1);
                        if (str2 == null) {
                            str2 = baseUrl;
                        }
                    } else {
                        str2 = baseUrl;
                    }
                } else {
                    str2 = baseUrl;
                }
                str = str2 + uri;
            } else {
                str = baseUrl + uri;
            }
            string = str;
        }
        String absolute = string;
        Intrinsics.checkNotNull(absolute);
        String strRebaseCachedUrlToCurrentBase = replaceInheritedQueryParams ? rebaseCachedUrlToCurrentBase(absolute, baseUrl) : absolute;
        String strSubstringBefore$default = StringsKt.substringBefore$default(StringsKt.removePrefix(queryParams, "?"), "#", (String) null, 2, (Object) null);
        if (StringsKt.isBlank(strSubstringBefore$default)) {
            return strRebaseCachedUrlToCurrentBase;
        }
        int iIndexOf$default = StringsKt.indexOf$default(strRebaseCachedUrlToCurrentBase, '#', 0, false, 6, (Object) null);
        if (iIndexOf$default >= 0) {
            strSubstring = strRebaseCachedUrlToCurrentBase.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = strRebaseCachedUrlToCurrentBase;
        }
        String str3 = strSubstring;
        if (iIndexOf$default >= 0) {
            strSubstring2 = strRebaseCachedUrlToCurrentBase.substring(iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        } else {
            strSubstring2 = "";
        }
        String str4 = strSubstring2;
        String strSubstringBefore$default2 = StringsKt.substringBefore$default(str3, "?", (String) null, 2, (Object) null);
        String strSubstringAfter = StringsKt.substringAfter(str3, "?", "");
        List listSplit$default = StringsKt.split$default(strSubstringBefore$default, new String[]{"&"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listSplit$default) {
            if (!StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = arrayList;
        ArrayList arrayList3 = arrayList2;
        ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it = arrayList3.iterator();
        while (it.hasNext()) {
            arrayList4.add(StringsKt.substringBefore$default((String) it.next(), "=", (String) null, 2, (Object) null));
        }
        Set set = CollectionsKt.toSet(arrayList4);
        List listSplit$default2 = StringsKt.split$default(strSubstringAfter, new String[]{"&"}, false, 0, 6, (Object) null);
        ArrayList arrayList5 = new ArrayList();
        for (Object obj2 : listSplit$default2) {
            if (!StringsKt.isBlank((String) obj2)) {
                arrayList5.add(obj2);
            }
        }
        ArrayList arrayList6 = arrayList5;
        ArrayList arrayList7 = new ArrayList();
        for (Object obj3 : arrayList6) {
            if ((replaceInheritedQueryParams && set.contains(StringsKt.substringBefore$default((String) obj3, "=", (String) null, 2, (Object) null))) ? false : true) {
                arrayList7.add(obj3);
            }
        }
        ArrayList arrayList8 = arrayList7;
        ArrayList arrayList9 = arrayList8;
        ArrayList arrayList10 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList9, 10));
        Iterator it2 = arrayList9.iterator();
        while (it2.hasNext()) {
            arrayList10.add(StringsKt.substringBefore$default((String) it2.next(), "=", (String) null, 2, (Object) null));
        }
        Set set2 = CollectionsKt.toSet(arrayList10);
        ArrayList arrayList11 = arrayList2;
        ArrayList arrayList12 = new ArrayList();
        for (Object obj4 : arrayList11) {
            if (!set2.contains(StringsKt.substringBefore$default((String) obj4, "=", (String) null, 2, (Object) null))) {
                arrayList12.add(obj4);
            }
        }
        ArrayList arrayList13 = arrayList12;
        List listSplit$default3 = StringsKt.split$default(strSubstringAfter, new String[]{"&"}, false, 0, 6, (Object) null);
        ArrayList arrayList14 = new ArrayList();
        for (Object obj5 : listSplit$default3) {
            if (!StringsKt.isBlank((String) obj5)) {
                arrayList14.add(obj5);
            }
        }
        if (Intrinsics.areEqual(arrayList8, arrayList14) && arrayList13.isEmpty()) {
            return strRebaseCachedUrlToCurrentBase;
        }
        List listPlus = CollectionsKt.plus(arrayList8, arrayList13);
        if (listPlus.isEmpty()) {
            return strSubstringBefore$default2 + str4;
        }
        return strSubstringBefore$default2 + "?" + CollectionsKt.joinToString$default(listPlus, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + str4;
    }

    private final String rebaseCachedUrlToCurrentBase(String url, String baseUrl) {
        Object obj;
        Object obj2;
        String lowerCase;
        String strTrimEnd;
        Object objSubstringAfterLast$default;
        Iterable iterableSplit$default;
        try {
            Result.Companion companion = Result.Companion;
            DesktopHlsProxy desktopHlsProxy = this;
            obj = Result.constructor-impl(new URI(baseUrl));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj3 = obj;
        URI currentBase = (URI) (Result.isFailure-impl(obj3) ? null : obj3);
        if (currentBase == null) {
            return url;
        }
        try {
            Result.Companion companion3 = Result.Companion;
            DesktopHlsProxy desktopHlsProxy2 = this;
            obj2 = Result.constructor-impl(new URI(url));
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.Companion;
            obj2 = Result.constructor-impl(ResultKt.createFailure(th2));
        }
        Object obj4 = obj2;
        URI cached = (URI) (Result.isFailure-impl(obj4) ? null : obj4);
        if (cached == null) {
            return url;
        }
        String scheme = cached.getScheme();
        if (scheme != null) {
            lowerCase = scheme.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        String scheme2 = lowerCase;
        if (!Intrinsics.areEqual(lowerCase, "http") && !Intrinsics.areEqual(scheme2, "https")) {
            return url;
        }
        String path = currentBase.getPath();
        if (path != null && (strTrimEnd = StringsKt.trimEnd(path, new char[]{'/'})) != null && (objSubstringAfterLast$default = StringsKt.substringAfterLast$default(strTrimEnd, '/', (String) null, 2, (Object) null)) != null) {
            Object obj5 = !StringsKt.isBlank((CharSequence) objSubstringAfterLast$default) ? objSubstringAfterLast$default : null;
            Object currentVideoDir = obj5;
            if (obj5 != null) {
                String path2 = cached.getPath();
                if (path2 == null || (iterableSplit$default = StringsKt.split$default(path2, new String[]{"/"}, false, 0, 6, (Object) null)) == null) {
                    return url;
                }
                Iterable $this$filterTo$iv$iv = iterableSplit$default;
                Collection destination$iv$iv = new ArrayList();
                for (Object element$iv$iv : $this$filterTo$iv$iv) {
                    if (!StringsKt.isBlank((String) element$iv$iv)) {
                        destination$iv$iv.add(element$iv$iv);
                    }
                }
                List cachedSegments = (List) destination$iv$iv;
                int videoDirIndex = cachedSegments.indexOf(currentVideoDir);
                if (videoDirIndex < 0 || videoDirIndex == CollectionsKt.getLastIndex(cachedSegments)) {
                    return url;
                }
                String suffix = CollectionsKt.joinToString$default(CollectionsKt.drop(cachedSegments, videoDirIndex + 1), "/", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
                String rawQuery = cached.getRawQuery();
                String str = rawQuery != null ? "?" + rawQuery : null;
                if (str == null) {
                    str = "";
                }
                String query = str;
                String rawFragment = cached.getRawFragment();
                String str2 = rawFragment != null ? "#" + rawFragment : null;
                if (str2 == null) {
                    str2 = "";
                }
                String fragment = str2;
                String string = new URI(baseUrl).resolve(suffix + query + fragment).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return string;
            }
        }
        return url;
    }

    private static String applyInheritedQueryParams(String url, String queryParams, boolean replaceExisting) {
        String strSubstring;
        String strSubstring2;
        String inheritedQuery = StringsKt.substringBefore$default(StringsKt.removePrefix(queryParams, "?"), "#", (String) null, 2, (Object) null);
        if (StringsKt.isBlank(inheritedQuery)) {
            return url;
        }
        int fragmentIndex = StringsKt.indexOf$default(url, '#', 0, false, 6, (Object) null);
        if (fragmentIndex >= 0) {
            strSubstring = url.substring(0, fragmentIndex);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = url;
        }
        String urlWithoutFragment = strSubstring;
        if (fragmentIndex >= 0) {
            strSubstring2 = url.substring(fragmentIndex);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        } else {
            strSubstring2 = "";
        }
        String fragment = strSubstring2;
        String base = StringsKt.substringBefore$default(urlWithoutFragment, "?", (String) null, 2, (Object) null);
        String existingQuery = StringsKt.substringAfter(urlWithoutFragment, "?", "");
        Iterable $this$filterTo$iv$iv = StringsKt.split$default(inheritedQuery, new String[]{"&"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv)) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterable inheritedParams = (List) destination$iv$iv;
        Iterable $this$map$iv = inheritedParams;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String it = (String) item$iv$iv;
            destination$iv$iv2.add(StringsKt.substringBefore$default(it, "=", (String) null, 2, (Object) null));
        }
        Set inheritedNames = CollectionsKt.toSet((List) destination$iv$iv2);
        Iterable $this$filterTo$iv$iv2 = StringsKt.split$default(existingQuery, new String[]{"&"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv3 = new ArrayList();
        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
            if (!StringsKt.isBlank((String) element$iv$iv2)) {
                destination$iv$iv3.add(element$iv$iv2);
            }
        }
        Iterable $this$filterTo$iv$iv3 = (List) destination$iv$iv3;
        Collection destination$iv$iv4 = new ArrayList();
        for (Object element$iv$iv3 : $this$filterTo$iv$iv3) {
            String it2 = (String) element$iv$iv3;
            if ((replaceExisting && inheritedNames.contains(StringsKt.substringBefore$default(it2, "=", (String) null, 2, (Object) null))) ? false : true) {
                destination$iv$iv4.add(element$iv$iv3);
            }
        }
        Iterable existingParams = (List) destination$iv$iv4;
        Iterable $this$map$iv2 = existingParams;
        Collection destination$iv$iv5 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String it3 = (String) item$iv$iv2;
            destination$iv$iv5.add(StringsKt.substringBefore$default(it3, "=", (String) null, 2, (Object) null));
        }
        Set existingNames = CollectionsKt.toSet((List) destination$iv$iv5);
        Iterable $this$filterTo$iv$iv4 = inheritedParams;
        Collection destination$iv$iv6 = new ArrayList();
        for (Object element$iv$iv4 : $this$filterTo$iv$iv4) {
            String it4 = (String) element$iv$iv4;
            if (!existingNames.contains(StringsKt.substringBefore$default(it4, "=", (String) null, 2, (Object) null))) {
                destination$iv$iv6.add(element$iv$iv4);
            }
        }
        List missingParams = (List) destination$iv$iv6;
        Iterable $this$filter$iv = StringsKt.split$default(existingQuery, new String[]{"&"}, false, 0, 6, (Object) null);
        Collection destination$iv$iv7 = new ArrayList();
        for (Object element$iv$iv5 : $this$filter$iv) {
            if (!StringsKt.isBlank((String) element$iv$iv5)) {
                destination$iv$iv7.add(element$iv$iv5);
            }
        }
        if (Intrinsics.areEqual(existingParams, (List) destination$iv$iv7) && missingParams.isEmpty()) {
            return url;
        }
        List mergedParams = CollectionsKt.plus((Collection) existingParams, missingParams);
        if (mergedParams.isEmpty()) {
            return base + fragment;
        }
        return base + "?" + CollectionsKt.joinToString$default(mergedParams, "&", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) + fragment;
    }

    private static void applyHeaders(HttpRequestBuilder $this$applyHeaders, String resourceUrl, StreamingResourceKind kind, Map<String, String> map) {
        Map<String, String> mapPlaybackResourceHeaders = StreamingRequestPolicy.INSTANCE.playbackResourceHeaders(resourceUrl, kind, map, StreamingClientProfile.MOBILE);
        HttpRequestKt.headers((HttpMessageBuilder) $this$applyHeaders, (v1) -> {
            return applyHeaders$lambda$0(r1, v1);
        });
    }

    private static final Unit applyHeaders$lambda$0(Map $requestHeaders, HeadersBuilder $this$headers) {
        Intrinsics.checkNotNullParameter($this$headers, "$this$headers");
        for (Map.Entry entry : $requestHeaders.entrySet()) {
            String k = (String) entry.getKey();
            String v = (String) entry.getValue();
            String keyLower = k.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(keyLower, "toLowerCase(...)");
            if (!Intrinsics.areEqual(keyLower, "host") && !Intrinsics.areEqual(keyLower, "connection") && !Intrinsics.areEqual(keyLower, "accept-encoding") && !Intrinsics.areEqual(keyLower, "content-length")) {
                $this$headers.remove(k);
                $this$headers.append(k, v);
            }
        }
        return Unit.INSTANCE;
    }

    public final void release() {
        EmbeddedServer<?, ?> embeddedServer = this.server;
        if (embeddedServer != null) {
            embeddedServer.stop(100L, 500L);
        }
        this.server = null;
        BaseLogger baseLogger = this.log;
        baseLogger.getTag();
        BaseLogger baseLogger2 = baseLogger;
        baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Debug);
        this.httpClient.close();
    }

    public static final /* synthetic */ void access$markServerDead(DesktopHlsProxy $this, String message, SourceSession session) {
        Function1<? super String, Unit> function1;
        Function1<? super String, Unit> function2;
        synchronized ($this) {
            if ($this.source != session || $this.serverDead) {
                function1 = null;
            } else {
                $this.serverDead = true;
                function1 = $this.onSourceFailed;
            }
            function2 = function1;
        }
        if (function2 == null) {
            return;
        }
        BaseLogger baseLogger = $this.log;
        baseLogger.getTag();
        BaseLogger baseLogger2 = baseLogger;
        if (baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
            String str = "HLS source marked as dead: " + message;
        }
        function2.invoke(message);
    }

    public static final /* synthetic */ boolean access$isTimeoutFailure(DesktopHlsProxy $this, Throwable $receiver) {
        Throwable cause = $receiver;
        while (true) {
            Throwable th = cause;
            if (th != null) {
                if (th instanceof SocketTimeoutException) {
                    return true;
                }
                String message = th.getMessage();
                boolean z = message != null && StringsKt.contains(message, "timeout", true);
                if (z) {
                    return true;
                }
                cause = th.getCause();
            } else {
                return false;
            }
        }
    }

    public static final /* synthetic */ boolean access$isDesktopNetworkUnavailable(DesktopHlsProxy $this, Throwable $receiver) {
        Throwable cause = $receiver;
        while (true) {
            Throwable th = cause;
            if (th != null) {
                String lowerCase = (Reflection.getOrCreateKotlinClass(th.getClass()).getSimpleName() + ": " + th.getMessage()).toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (StringsKt.contains$default(lowerCase, "network is unreachable", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "network is down", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "no route to host", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "enetunreach", false, 2, (Object) null) || StringsKt.contains$default(lowerCase, "enetdown", false, 2, (Object) null)) {
                    return true;
                }
                cause = th.getCause();
            } else {
                return false;
            }
        }
    }
}
