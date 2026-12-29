/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  io.ktor.client.HttpClient
 *  io.ktor.client.request.HttpRequestBuilder
 *  io.ktor.client.request.HttpRequestKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.http.HttpStatusCodeKt
 *  io.ktor.utils.io.ByteReadChannel
 *  io.ktor.utils.io.ByteReadChannelOperationsKt
 *  kotlin.ExceptionsKt
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.flow.FlowKt
 *  kotlinx.coroutines.flow.MutableStateFlow
 *  kotlinx.coroutines.flow.StateFlow
 *  kotlinx.coroutines.flow.StateFlowKt
 *  kotlinx.coroutines.sync.Mutex
 *  kotlinx.coroutines.sync.MutexKt
 *  kotlinx.io.Source
 *  kotlinx.io.SourcesKt
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.internal.ArrayListSerializer
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonKt
 *  okio.BufferedSink
 *  okio.BufferedSource
 *  okio.ByteString
 *  okio.ByteString$Companion
 *  okio.FileSystem
 *  okio.Okio
 *  okio.Path
 *  okio.Path$Companion
 *  okio.Sink
 *  okio.Source
 */
package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.repository.LocalProfileFrame;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameEffect;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameManifest;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteFrameOption;
import com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.SourcesKt;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okio.BufferedSink;
import okio.BufferedSource;
import okio.ByteString;
import okio.FileSystem;
import okio.Okio;
import okio.Path;
import okio.Sink;
import okio.Source;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0080@\u00a2\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u0005H\u0080@\u00a2\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0005H\u0080@\u00a2\u0006\u0004\b#\u0010!J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+H\u0002J\u001e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H\u0082@\u00a2\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e\u00a2\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u0018X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00ca\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000\u00a8\u00062"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;", "", "client", "Lio/ktor/client/HttpClient;", "directory", "", "files", "Lokio/FileSystem;", "<init>", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Lokio/FileSystem;)V", "folder", "Lokio/Path;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "log", "Lco/touchlab/kermit/Logger;", "catalogue", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameOption;", "available", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "cached", "Lkotlinx/coroutines/flow/StateFlow;", "getCached$KawaiiAnimesKMP_composeApp", "()Lkotlinx/coroutines/flow/StateFlow;", "catalogue$KawaiiAnimesKMP_composeApp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "thumbnail", "id", "loadOrNull", "loadOrNull$KawaiiAnimesKMP_composeApp", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "load$KawaiiAnimesKMP_composeApp", "parseManifest", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "raw", "store", "", "target", "bytes", "", "fetch", "url", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nRemoteProfileFrames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 8 FileSystem.kt\nokio/FileSystem\n+ 9 Okio.kt\nokio/Okio__OkioKt\n+ 10 builders.kt\nio/ktor/client/request/BuildersKt\n+ 11 builders.kt\nio/ktor/client/request/BuildersKt$prepareGet$4\n*L\n1#1,148:1\n117#2,7:149\n125#2,2:169\n222#3:156\n222#3:183\n777#4:157\n873#4,2:158\n1855#4,8:160\n1#5:168\n133#6,2:171\n135#6:182\n31#7,9:173\n86#8:184\n191#8:185\n95#8:186\n96#8:191\n59#9,4:187\n67#9,10:192\n63#9,18:202\n718#10,4:220\n497#10:224\n722#10,2:225\n724#10:228\n295#10,2:229\n51#10:231\n720#11:227\n*S KotlinDebug\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames\n*L\n60#1:149,7\n60#1:169,2\n61#1:156\n115#1:183\n63#1:157\n63#1:158,2\n64#1:160,8\n78#1:171,2\n78#1:182\n78#1:173,9\n122#1:184\n122#1:185\n122#1:186\n122#1:191\n122#1:187,4\n122#1:192,10\n122#1:202,18\n130#1:220,4\n130#1:224\n130#1:225,2\n130#1:228\n130#1:229,2\n130#1:231\n130#1:227\n*E\n"})
public final class RemoteProfileFrames {
    private static final Companion Companion;
    private final HttpClient client;
    private final FileSystem files;
    private final Path folder;
    private final Mutex mutex;
    private final Logger log;
    private List<RemoteFrameOption> catalogue;
    private final MutableStateFlow<Map<String, LocalProfileFrame>> available;
    private final StateFlow<Map<String, LocalProfileFrame>> cached;
    @JvmField
    public static final int $stable;
    @Deprecated
    private static String origin = "https://apiv2.kawaiianimes.app/profile-frames/v1";
    private static final Regex sha256;
    private static final Json json;

    /*
     * WARNING - void declaration
     */
    private RemoteProfileFrames(HttpClient client, String directory, FileSystem files) {
        void var2_2;
        void var3_3;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        Intrinsics.checkNotNullParameter((Object)directory, (String)"directory");
        Intrinsics.checkNotNullParameter((Object)files, (String)"files");
        this.client = var1_1;
        this.files = var3_3;
        this.folder = Path.Companion.get$default((Path.Companion)Path.Companion, (String)var2_2, (boolean)false, (int)1, null).resolve("v1");
        this.mutex = MutexKt.Mutex$default((boolean)false, (int)1, null);
        this.log = Logger.Companion.withTag("RemoteProfileFrames");
        this.available = StateFlowKt.MutableStateFlow((Object)MapsKt.emptyMap());
        this.cached = FlowKt.asStateFlow(this.available);
    }

    public /* synthetic */ RemoteProfileFrames(HttpClient httpClient, String string2, FileSystem fileSystem, int n) {
        fileSystem = FileSystem.SYSTEM;
        this(httpClient, string2, fileSystem);
    }

    public final StateFlow<Map<String, LocalProfileFrame>> getCached$KawaiiAnimesKMP_composeApp() {
        return this.cached;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final Object catalogue$KawaiiAnimesKMP_composeApp(Continuation<? super List<RemoteFrameOption>> $completion) {
        if (!($completion instanceof catalogue.1)) ** GOTO lbl-1000
        var4_2 = $completion;
        if ((var4_2.label & -2147483648) != 0) {
            var4_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Mutex L$0$5f790d9c;
                Json L$1$5f790d9c;
                /* synthetic */ Object result;
                private /* synthetic */ RemoteProfileFrames this$0;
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
                    return this.this$0.catalogue$KawaiiAnimesKMP_composeApp((Continuation<? super List<RemoteFrameOption>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv = this.mutex;
                $continuation.label = 1;
                if ($this$withLock_u24default$iv.lock(null, (Continuation)$continuation) == var5_4) {
                    return var5_4;
                }
                ** GOTO lbl21
            }
            case 1: {
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                ResultKt.throwOnFailure((Object)$result);
lbl21:
                // 3 sources

                v0 /* !! */  = this.catalogue;
                if (v0 /* !! */  != null) ** GOTO lbl66
                var2_5 = RemoteProfileFrames.json;
                $continuation.L$0$5f790d9c = $this$withLock_u24default$iv;
                $continuation.L$1$5f790d9c = var2_5;
                $continuation.label = 2;
                v1 = this.fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/catalog.json", 32768, (Continuation<? super byte[]>)$continuation);
                ** if (v1 != var5_4) goto lbl30
lbl29:
                // 1 sources

                return var5_4;
lbl30:
                // 1 sources

                ** GOTO lbl37
            }
            case 2: {
                var2_5 = $continuation.L$1$5f790d9c;
                $this$withLock_u24default$iv = $continuation.L$0$5f790d9c;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl37:
                    // 2 sources

                    string$iv = StringsKt.decodeToString((byte[])((byte[])v1));
                    v2 = this_$iv;
                    v2.getSerializersModule();
                    this_$iv = (Iterable)v2.decodeFromString((DeserializationStrategy)new ArrayListSerializer(RemoteFrameOption.Companion.serializer()), (String)string$iv);
                    string$iv = this_$iv;
                    destination$iv$iv = new ArrayList<E>();
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (RemoteFrameOption)element$iv$iv /* !! */ ;
                        if (!(RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it.getId()) != false && StringsKt.isBlank((CharSequence)it.getTitle()) == false != false && it.getTitle().length() <= 180)) continue;
                        destination$iv$iv.add(element$iv$iv /* !! */ );
                    }
                    $this$distinctBy$iv = (List)destination$iv$iv;
                    set$iv = new HashSet<String>();
                    list$iv = new ArrayList<E>();
                    var2_5 = var2_5.iterator();
                    while (var2_5.hasNext()) {
                        e$iv = var2_5.next();
                        element$iv$iv /* !! */  = (RemoteFrameOption)e$iv;
                        key$iv = element$iv$iv /* !! */ .getId();
                        if (!set$iv.add(key$iv)) continue;
                        list$iv.add(e$iv);
                    }
                    var2_5 = list$iv;
                    it = var2_5;
                    this.catalogue = var3_3;
                    v0 /* !! */  = var2_5;
lbl66:
                    // 2 sources

                    var2_5 = v0 /* !! */ ;
                }
                catch (Throwable var2_6) {
                    var1_1.unlock(null);
                    throw var2_6;
                }
                $this$withLock_u24default$iv.unlock(null);
                return var2_5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static String thumbnail(String id) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        if (!RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(id)) {
            id = "Failed requirement.";
            throw new IllegalArgumentException(id.toString());
        }
        return "https://apiv2.kawaiianimes.app/profile-frames/v1/" + string2 + "/preview.webp";
    }

    /*
     * Unable to fully structure code
     */
    public final Object loadOrNull$KawaiiAnimesKMP_composeApp(String id, Continuation<? super LocalProfileFrame> $completion) {
        if (!($completion instanceof loadOrNull.1)) ** GOTO lbl-1000
        var3_3 = $completion;
        if ((var3_3.label & -2147483648) != 0) {
            var3_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                private /* synthetic */ RemoteProfileFrames this$0;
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
                    return this.this$0.loadOrNull$KawaiiAnimesKMP_composeApp(null, (Continuation<? super LocalProfileFrame>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = id;
                $continuation.label = 1;
                v0 = this.load$KawaiiAnimesKMP_composeApp$176a1fff((String)id, $continuation);
                ** if (v0 != var4_4) goto lbl18
lbl17:
                // 1 sources

                return var4_4;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                id = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    $result = (LocalProfileFrame)v0;
                }
                catch (CancellationException v1) {
                    id = v1;
                    throw v1;
                }
                catch (Exception v2) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (var2_2.getConfig().getMinSeverity().compareTo((Enum)var3_3) <= 0) {
                        "No se pudo cargar el marco " + (String)var1_1;
                    }
                    var2_2 = null;
                }
                return var2_2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Ignored method signature, as it can't be verified against descriptor
     * WARNING - void declaration
     */
    public final Object load$KawaiiAnimesKMP_composeApp$176a1fff(String id, ContinuationImpl $completion) {
        void var2_2;
        void var1_1;
        return BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super LocalProfileFrame>, Object>((String)var1_1, this, null){
            private Mutex L$0$5f790d9c;
            private RemoteProfileFrames L$1$5f790d9c;
            private Object L$2;
            private Path L$3$5f790d9c;
            private Path L$4$5f790d9c;
            private Object L$5;
            private Object L$6;
            private RemoteFrameManifest L$7$5f790d9c;
            private int label;
            private /* synthetic */ String $id;
            private /* synthetic */ RemoteProfileFrames this$0;
            {
                void var3_3;
                void var2_2;
                void var1_1;
                this.$id = var1_1;
                this.this$0 = var2_2;
                super(2, (Continuation)var3_3);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object $result) {
                var13_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        if (!RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(this.$id)) {
                            $result = "Failed requirement.";
                            throw new IllegalArgumentException($result.toString());
                        }
                        var2_5 = RemoteProfileFrames.access$getMutex$p(this.this$0);
                        var3_6 = this.this$0;
                        var4_7 = this.$id;
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_6;
                        this.L$2 = var4_7;
                        this.label = 1;
                        if ($this$withLock_u24default$iv.lock(null, (Continuation)this) == var13_4) {
                            return var13_4;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        var4_7 = (String)this.L$2;
                        var3_6 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$result);
lbl24:
                        // 3 sources

                        v0 = (LocalProfileFrame)((Map)RemoteProfileFrames.access$getAvailable$p(var3_6).getValue()).get(var4_7);
                        if (v0 == null) ** GOTO lbl28
                        v1 = var7_8 = v0;
                        ** GOTO lbl219
lbl28:
                        // 1 sources

                        image = RemoteProfileFrames.access$getFolder$p(var3_6).resolve(var4_7 + ".webp");
                        metadata = RemoteProfileFrames.access$getFolder$p(var3_6).resolve(var4_7 + ".json");
                        try {
                            if (RemoteProfileFrames.access$getFiles$p(var3_6).exists(metadata)) ** GOTO lbl34
                            v2 = null;
                            ** GOTO lbl79
lbl34:
                            // 1 sources

                            $result = RemoteProfileFrames.access$getFiles$p(var3_6);
                            var8_11 /* !! */  = metadata;
                            var7_8 = var4_7;
                            var9_12 = var3_6;
                            $this$use$iv$iv = (Closeable)Okio.buffer((Source)this_$iv.source((Path)file$iv));
                            thrown$iv$iv /* !! */  = null;
                            var10_13 = (BufferedSource)$this$use$iv$iv;
                            var12_14 /* !! */  = var10_13;
                            var11_16 = var10_13.readUtf8();
                            try {
                                v3 = $this$use$iv$iv;
                                if (v3 != null) {
                                    v3.close();
                                }
                                ** GOTO lbl73
                            }
                            catch (Throwable v4) {
                                var12_14 /* !! */  = v4;
                                thrown$iv$iv /* !! */  = v4;
                            }
                            ** GOTO lbl73
                            catch (Throwable v5) {
                                var11_16 = v5;
                                thrown$iv$iv /* !! */  = v5;
                                var11_16 = null;
                                try {
                                    v6 = $this$use$iv$iv;
                                    if (v6 != null) {
                                        v6.close();
                                    }
                                }
                                catch (Throwable t$iv$iv) {
                                    ExceptionsKt.addSuppressed((Throwable)thrown$iv$iv /* !! */ , (Throwable)t$iv$iv);
                                }
                            }
                            catch (Throwable var11_17) {
                                try {
                                    v7 = $this$use$iv$iv;
                                    if (v7 != null) {
                                        v7.close();
                                    }
                                }
                                catch (Throwable v8) {}
                                throw var11_17;
                            }
lbl73:
                            // 4 sources

                            result$iv$iv = var11_16;
                            v9 /* !! */  = thrown$iv$iv /* !! */ ;
                            if (v9 /* !! */  != null) {
                                throw v9 /* !! */ ;
                            }
                            $this$use$iv$iv = result$iv$iv;
                            v2 = RemoteProfileFrames.access$parseManifest(var9_12, (String)var7_8, (String)$this$use$iv$iv);
lbl79:
                            // 2 sources

                            $this$use$iv$iv = v2;
                        }
                        catch (Exception v10) {
                            $this$use$iv$iv = null;
                        }
                        previous = $this$use$iv$iv;
                        if (previous == null) ** GOTO lbl138
                        v11 = RemoteProfileFrames.access$getFiles$p(var3_6).metadataOrNull(image);
                        if (v11 != null) {
                            v12 = v11.getSize();
                            var23_19 = previous.getBytes();
                            v13 = v12 != null && v12 == var23_19;
                        } else {
                            v13 = false;
                        }
                        if (!v13) ** GOTO lbl138
                        thrown$iv$iv /* !! */  = RemoteProfileFrames.access$getFiles$p(var3_6);
                        file$iv = image;
                        $this$use$iv$iv = (Closeable)Okio.buffer((Source)this_$iv.source(file$iv));
                        thrown$iv$iv = null;
                        v14 = (BufferedSource)$this$use$iv$iv;
                        var11_16 = v14;
                        var11_16 = v14;
                        t$iv$iv = v14.readByteString();
                        try {
                            v15 = $this$use$iv$iv;
                            if (v15 != null) {
                                v15.close();
                            }
                            ** GOTO lbl131
                        }
                        catch (Throwable v16) {
                            var11_16 = v16;
                            thrown$iv$iv = v16;
                        }
                        ** GOTO lbl131
                        catch (Throwable v17) {
                            $this$use$iv$iv = v17;
                            thrown$iv$iv = v17;
                            t$iv$iv = null;
                            try {
                                v18 = $this$use$iv$iv;
                                if (v18 != null) {
                                    v18.close();
                                }
                            }
                            catch (Throwable t$iv$iv) {
                                ExceptionsKt.addSuppressed((Throwable)thrown$iv$iv, (Throwable)t$iv$iv);
                            }
                        }
                        catch (Throwable $this$use$iv$iv) {
                            try {
                                v19 = $this$use$iv$iv;
                                if (v19 != null) {
                                    v19.close();
                                }
                            }
                            catch (Throwable v20) {}
                            throw $this$use$iv$iv;
                        }
lbl131:
                        // 4 sources

                        result$iv$iv = t$iv$iv;
                        v21 = thrown$iv$iv;
                        if (v21 != null) {
                            throw v21;
                        }
                        if (!Intrinsics.areEqual((Object)result$iv$iv.sha256().hex(), (Object)previous.getSha256())) ** GOTO lbl138
                        v22 = previous;
                        ** GOTO lbl201
lbl138:
                        // 3 sources

                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_6;
                        this.L$2 = var4_7;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)previous);
                        this.label = 2;
                        v23 = RemoteProfileFrames.access$fetch$43ff82e9(var3_6, "https://apiv2.kawaiianimes.app/profile-frames/v1/" + var4_7 + "/frame.json", 8192, this);
                        ** if (v23 != var13_4) goto lbl148
lbl147:
                        // 1 sources

                        return var13_4;
lbl148:
                        // 1 sources

                        ** GOTO lbl159
                    }
                    case 2: {
                        previous = (RemoteFrameManifest)this.L$5;
                        metadata = this.L$4$5f790d9c;
                        image = this.L$3$5f790d9c;
                        var4_7 = (String)this.L$2;
                        var3_6 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        ResultKt.throwOnFailure((Object)$this$use$iv$iv);
                        v23 = $this$use$iv$iv;
lbl159:
                        // 2 sources

                        raw = (byte[])v23;
                        descriptor = RemoteProfileFrames.access$parseManifest(var3_6, var4_7, StringsKt.decodeToString((byte[])raw));
                        this.L$0$5f790d9c = $this$withLock_u24default$iv;
                        this.L$1$5f790d9c = var3_6;
                        this.L$2 = var4_7;
                        this.L$3$5f790d9c = image;
                        this.L$4$5f790d9c = metadata;
                        this.L$5 = SpillingKt.nullOutSpilledVariable((Object)previous);
                        this.L$6 = raw;
                        this.L$7$5f790d9c = descriptor;
                        this.label = 3;
                        v24 = RemoteProfileFrames.access$fetch$43ff82e9(var3_6, "https://apiv2.kawaiianimes.app/profile-frames/v1/" + var4_7 + "/frame.webp", descriptor.getBytes(), this);
                        ** if (v24 != var13_4) goto lbl173
lbl172:
                        // 1 sources

                        return var13_4;
lbl173:
                        // 1 sources

                        ** GOTO lbl187
                    }
                    case 3: {
                        descriptor = this.L$7$5f790d9c;
                        raw = (byte[])this.L$6;
                        (RemoteFrameManifest)this.L$5;
                        metadata = this.L$4$5f790d9c;
                        image = this.L$3$5f790d9c;
                        var4_7 = (String)this.L$2;
                        var3_6 = this.L$1$5f790d9c;
                        $this$withLock_u24default$iv = this.L$0$5f790d9c;
                        try {
                            ResultKt.throwOnFailure((Object)$this$use$iv$iv);
                            v24 = $this$use$iv$iv;
lbl187:
                            // 2 sources

                            if (!((bytes = (byte[])v24).length == descriptor.getBytes() && Intrinsics.areEqual((Object)ByteString.Companion.of$default((ByteString.Companion)ByteString.Companion, (byte[])bytes, (int)0, (int)0, (int)3, null).sha256().hex(), (Object)descriptor.getSha256()) != false)) {
                                throw new IllegalStateException("Check failed.");
                            }
                            RemoteProfileFrames.access$getFiles$p(var3_6).createDirectories(RemoteProfileFrames.access$getFolder$p(var3_6));
                            RemoteProfileFrames.access$store(var3_6, image, bytes);
                            RemoteProfileFrames.access$store(var3_6, metadata, raw);
                            $this$iv /* !! */  = RemoteProfileFrames.access$getLog$p(var3_6);
                            $this$iv /* !! */ .getTag();
                            t$iv$iv = (BaseLogger)$this$iv /* !! */ ;
                            severity$iv$iv = Severity.Info;
                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                "Remote frame downloaded: " + var4_7 + ", " + bytes.length + " bytes";
                            }
                            v22 = descriptor;
lbl201:
                            // 2 sources

                            manifest = v22;
                            $this$iv /* !! */  = CollectionsKt.take((Iterable)manifest.getEffects(), (int)12);
                            var5_9 = image;
                            manifest = $this$filter$iv;
                            destination$iv$iv = new ArrayList<E>();
                            var10_13 = var1_1.iterator();
                            while (var10_13.hasNext()) {
                                element$iv$iv = var10_13.next();
                                var12_14 /* !! */  = (RemoteFrameEffect)element$iv$iv;
                                if (!var12_14 /* !! */ .isSupported()) continue;
                                destination$iv$iv.add(element$iv$iv);
                            }
                            var1_1 = (List)destination$iv$iv;
                            var8_11 /* !! */  = new LocalProfileFrame(var5_9, (List<RemoteFrameEffect>)var1_1);
                            it = var8_11 /* !! */ ;
                            RemoteProfileFrames.access$getAvailable$p(var3_6).setValue((Object)MapsKt.plus((Map)((Map)RemoteProfileFrames.access$getAvailable$p(var3_6).getValue()), (Pair)TuplesKt.to((Object)var4_7, (Object)it)));
                            v1 = var8_11 /* !! */ ;
lbl219:
                            // 2 sources

                            var1_1 = v1;
                        }
                        catch (Throwable var1_3) {
                            var2_5.unlock(null);
                            throw var1_3;
                        }
                        $this$withLock_u24default$iv.unlock(null);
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
            private Object invoke(CoroutineScope p1, Continuation<? super LocalProfileFrame> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (Continuation)var2_2);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private static RemoteFrameManifest parseManifest(String id, String raw) {
        v0 = var2_3 /* !! */  = RemoteProfileFrames.json;
        v0.getSerializersModule();
        var2_3 /* !! */  = v0.decodeFromString((DeserializationStrategy)RemoteFrameManifest.Companion.serializer(), (String)string$iv);
        it = (RemoteFrameManifest)var2_3 /* !! */ ;
        if (!Intrinsics.areEqual((Object)it.getId(), (Object)var0)) ** GOTO lbl-1000
        var0_1 = it.getBytes();
        v1 = var0_1 > 0 ? var0_1 < 250001 : false;
        if (v1 && RemoteProfileFrames.sha256.matches((CharSequence)var1_2.getSha256())) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        if (!v2) {
            throw new IllegalStateException("Check failed.");
        }
        return (RemoteFrameManifest)var2_3 /* !! */ ;
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final void store(Path target, byte[] bytes) {
        Path temporary = this.folder.resolve(target.name() + ".part");
        try {
            void var1_1;
            Throwable thrown$iv$iv;
            block14: {
                void $this$iv;
                FileSystem fileSystem = this.files;
                Path file$iv = temporary;
                Closeable $this$use$iv$iv = (Closeable)Okio.buffer((Sink)$this$iv.sink(file$iv, false));
                thrown$iv$iv = null;
                try {
                    BufferedSink bufferedSink = (BufferedSink)$this$use$iv$iv;
                    BufferedSink bufferedSink2 = bufferedSink;
                    bufferedSink2 = bufferedSink;
                    bufferedSink.write((byte[])bytes);
                }
                catch (Throwable throwable) {
                    Throwable throwable2 = throwable;
                    thrown$iv$iv = throwable;
                    try {
                        Closeable closeable = $this$use$iv$iv;
                        if (closeable != null) {
                            closeable.close();
                        }
                        break block14;
                    }
                    catch (Throwable t$iv$iv) {
                        void var2_3;
                        ExceptionsKt.addSuppressed((Throwable)thrown$iv$iv, (Throwable)var2_3);
                    }
                    break block14;
                }
                catch (Throwable throwable) {
                    try {
                        Closeable closeable = $this$use$iv$iv;
                        if (closeable == null) throw throwable;
                        closeable.close();
                        throw throwable;
                    }
                    catch (Throwable throwable2) {}
                    throw throwable;
                }
                try {
                    Closeable closeable = $this$use$iv$iv;
                    if (closeable != null) {
                        closeable.close();
                    }
                }
                catch (Throwable throwable) {
                    bytes = throwable;
                    thrown$iv$iv = throwable;
                }
            }
            Throwable throwable = thrown$iv$iv;
            if (throwable != null) {
                throw throwable;
            }
            this.files.atomicMove(temporary, (Path)var1_1);
        }
        catch (Throwable throwable) {
            void var3_4;
            this.files.delete((Path)var3_4, false);
            throw throwable;
        }
        this.files.delete(temporary, false);
    }

    /*
     * WARNING - void declaration
     */
    private final Object fetch(String url, int limit, Continuation<? super byte[]> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        void $this$prepareGet$iv$iv$iv;
        void builder$iv$iv$iv;
        void urlString$iv;
        HttpRequestBuilder httpRequestBuilder;
        HttpClient httpClient = this.client;
        HttpRequestBuilder httpRequestBuilder2 = httpRequestBuilder = new HttpRequestBuilder();
        HttpRequestKt.url((HttpRequestBuilder)httpRequestBuilder, (String)urlString$iv);
        builder$iv$iv$iv.setMethod(HttpMethod.Get);
        urlString$iv = $this$prepareGet$iv$iv$iv;
        void builder$iv$iv$iv$iv = builder$iv$iv$iv;
        return new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)var1_1).execute((Function2)new Function2<HttpResponse, Continuation<? super byte[]>, Object>((int)var2_2, null){
            private int label;
            private /* synthetic */ Object L$0;
            private /* synthetic */ int $limit;
            {
                void var2_2;
                void var1_1;
                this.$limit = var1_1;
                super(2, (Continuation)var2_2);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object $result) {
                var2_2 = (HttpResponse)this.L$0;
                var3_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)response.getStatus())) {
                            throw new IllegalStateException("Check failed.");
                        }
                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)response);
                        this.label = 1;
                        v0 = HttpResponseKt.bodyAsChannel((HttpResponse)response, (Continuation)((Continuation)this));
                        if (v0 == var3_4) {
                            return var3_4;
                        }
                        ** GOTO lbl17
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl17:
                        // 2 sources

                        this.L$0 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                        this.label = 2;
                        v1 = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel)((ByteReadChannel)v0), (long)((long)this.$limit + 1L), (Continuation)((Continuation)this));
                        if (v1 == var3_4) {
                            return var3_4;
                        }
                        ** GOTO lbl26
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = var1_1;
lbl26:
                        // 2 sources

                        var1_1 = SourcesKt.readByteArray((kotlinx.io.Source)((kotlinx.io.Source)v1));
                        var2_3 = this.$limit;
                        var3_4 = var1_1;
                        if (!(var1_1.length <= var2_3)) {
                            throw new IllegalStateException("Check failed.");
                        }
                        return var1_1;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            /*
             * WARNING - void declaration
             */
            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                void var1_1;
                fetch.2 var2_2;
                var2_2 = new /* invalid duplicate definition of identical inner class */;
                v0.L$0 = var1_1;
                return (Continuation)var2_2;
            }

            /*
             * WARNING - void declaration
             */
            private Object invoke(HttpResponse p1, Continuation<? super byte[]> p2) {
                void var2_2;
                void var1_1;
                return (this.create(var1_1, (Continuation)var2_2)).invokeSuspend(Unit.INSTANCE);
            }
        }, (Continuation)var3_3);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Mutex access$getMutex$p(RemoteProfileFrames $this) {
        return $this.mutex;
    }

    public static final /* synthetic */ MutableStateFlow access$getAvailable$p(RemoteProfileFrames $this) {
        return $this.available;
    }

    public static final /* synthetic */ Path access$getFolder$p(RemoteProfileFrames $this) {
        return $this.folder;
    }

    public static final /* synthetic */ FileSystem access$getFiles$p(RemoteProfileFrames $this) {
        return $this.files;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static final /* synthetic */ RemoteFrameManifest access$parseManifest(RemoteProfileFrames $this, String id, String raw) {
        var1_2 = var2_3 /* !! */ ;
        var0 = id;
        v0 = var2_3 /* !! */  = RemoteProfileFrames.json;
        v0.getSerializersModule();
        var2_3 /* !! */  = v0.decodeFromString((DeserializationStrategy)RemoteFrameManifest.Companion.serializer(), (String)var1_2);
        var1_2 = (RemoteFrameManifest)var2_3 /* !! */ ;
        if (!Intrinsics.areEqual((Object)var1_2.getId(), (Object)var0)) ** GOTO lbl-1000
        var0_1 = var1_2.getBytes();
        v1 = var0_1 > 0 ? var0_1 < 250001 : false;
        if (v1 && RemoteProfileFrames.sha256.matches((CharSequence)var1_2.getSha256())) {
            v2 = true;
        } else lbl-1000:
        // 2 sources

        {
            v2 = false;
        }
        if (!v2) {
            throw new IllegalStateException("Check failed.");
        }
        return (RemoteFrameManifest)var2_3 /* !! */ ;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$fetch$43ff82e9(RemoteProfileFrames $this, String url, int limit, load.2 $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return $this.fetch((String)var1_1, (int)var2_2, (Continuation<? super byte[]>)var3_3);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static final /* synthetic */ void access$store(RemoteProfileFrames $this, Path target, byte[] bytes) {
        void var1_1;
        RemoteProfileFrames remoteProfileFrames = $this;
        Path path = remoteProfileFrames.folder.resolve(var1_1.name() + ".part");
        try {
            Object object;
            block15: {
                Throwable throwable;
                Object object2 = remoteProfileFrames.files;
                object = path;
                object2 = (Closeable)Okio.buffer((Sink)object2.sink(object, false));
                object = null;
                try {
                    BufferedSink bufferedSink = (BufferedSink)object2;
                    BufferedSink bufferedSink2 = bufferedSink;
                    bufferedSink2 = bufferedSink;
                    bufferedSink.write((byte[])throwable);
                }
                catch (Throwable throwable2) {
                    Throwable throwable4 = throwable2;
                    object = throwable2;
                    try {
                        Object object3 = object2;
                        if (object3 != null) {
                            object3.close();
                        }
                        break block15;
                    }
                    catch (Throwable throwable5) {
                        ExceptionsKt.addSuppressed((Throwable)object, (Throwable)throwable5);
                    }
                    break block15;
                }
                catch (Throwable throwable6) {
                    try {
                        Object object4 = object2;
                        if (object4 == null) throw throwable6;
                        object4.close();
                        throw throwable6;
                    }
                    catch (Throwable throwable3) {}
                    throw throwable6;
                }
                try {
                    Object object5 = object2;
                    if (object5 != null) {
                        object5.close();
                    }
                }
                catch (Throwable throwable4) {
                    throwable = throwable4;
                    object = throwable4;
                }
            }
            Object object6 = object;
            if (object6 != null) {
                throw object6;
            }
            remoteProfileFrames.files.atomicMove(path, (Path)var1_1);
            return;
        }
        finally {
            remoteProfileFrames.files.delete(path, false);
        }
    }

    public static final /* synthetic */ Logger access$getLog$p(RemoteProfileFrames $this) {
        return $this.log;
    }

    static {
        new Companion(0);
        $stable = 8;
        sha256 = new Regex("[a-f0-9]{64}");
        json = JsonKt.Json$default(null, RemoteProfileFrames::json$lambda$0, (int)1, null);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$Companion;", "", "<init>", "()V", "origin", "", "sha256", "Lkotlin/text/Regex;", "getSha256", "()Lkotlin/text/Regex;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        private Companion() {
        }

        private static Regex getSha256() {
            return sha256;
        }

        private static Json getJson() {
            return json;
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

