package com.darkdeveloper.kawaiianimes.data.repository;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.domain.model.RemoteProfileFrameIdsKt;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.io.Source;
import kotlinx.io.SourcesKt;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;
import okio.BufferedSink;
import okio.FileSystem;
import okio.Okio;
import okio.Path;

/* JADX INFO: compiled from: RemoteProfileFrames.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 12\u00020\u0001:\u00011B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0080@¢\u0006\u0004\b\u001b\u0010\u001cJ\u000e\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005J\u001a\u0010\u001f\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b \u0010!J\u0018\u0010\"\u001a\u00020\u00162\u0006\u0010\u001e\u001a\u00020\u0005H\u0080@¢\u0006\u0004\b#\u0010!J\u0018\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u0005H\u0002J\u0018\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020+H\u0002J\u001e\u0010,\u001a\u00020+2\u0006\u0010-\u001a\u00020\u00052\u0006\u0010.\u001a\u00020/H\u0082@¢\u0006\u0002\u00100R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R \u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0017\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00160\u00150\u0018X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aÊ\u0001\f\b3\u0012\b\b4\u0012\u0004\b\u0003\u0010\u0000¨\u00062"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames;", "", "client", "Lio/ktor/client/HttpClient;", "directory", "", "files", "Lokio/FileSystem;", "<init>", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Lokio/FileSystem;)V", "folder", "Lokio/Path;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "log", "Lco/touchlab/kermit/Logger;", "catalogue", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameOption;", "available", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "Lcom/darkdeveloper/kawaiianimes/data/repository/LocalProfileFrame;", "cached", "Lkotlinx/coroutines/flow/StateFlow;", "getCached$KawaiiAnimesKMP_composeApp", "()Lkotlinx/coroutines/flow/StateFlow;", "catalogue$KawaiiAnimesKMP_composeApp", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "thumbnail", "id", "loadOrNull", "loadOrNull$KawaiiAnimesKMP_composeApp", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "load", "load$KawaiiAnimesKMP_composeApp", "parseManifest", "Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteFrameManifest;", "raw", "store", "", "target", "bytes", "", "fetch", "url", "limit", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nRemoteProfileFrames.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 Json.kt\nkotlinx/serialization/json/Json\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 Logger.kt\nco/touchlab/kermit/Logger\n+ 7 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 8 FileSystem.kt\nokio/FileSystem\n+ 9 Okio.kt\nokio/Okio__OkioKt\n+ 10 builders.kt\nio/ktor/client/request/BuildersKt\n+ 11 builders.kt\nio/ktor/client/request/BuildersKt$prepareGet$4\n*L\n1#1,148:1\n117#2,7:149\n125#2,2:169\n222#3:156\n222#3:183\n777#4:157\n873#4,2:158\n1855#4,8:160\n1#5:168\n133#6,2:171\n135#6:182\n31#7,9:173\n86#8:184\n191#8:185\n95#8:186\n96#8:191\n59#9,4:187\n67#9,10:192\n63#9,18:202\n718#10,4:220\n497#10:224\n722#10,2:225\n724#10:228\n295#10,2:229\n51#10:231\n720#11:227\n*S KotlinDebug\n*F\n+ 1 RemoteProfileFrames.kt\ncom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames\n*L\n60#1:149,7\n60#1:169,2\n61#1:156\n115#1:183\n63#1:157\n63#1:158,2\n64#1:160,8\n78#1:171,2\n78#1:182\n78#1:173,9\n122#1:184\n122#1:185\n122#1:186\n122#1:191\n122#1:187,4\n122#1:192,10\n122#1:202,18\n130#1:220,4\n130#1:224\n130#1:225,2\n130#1:228\n130#1:229,2\n130#1:231\n130#1:227\n*E\n"})
public final class RemoteProfileFrames {
    private static final Companion Companion = null;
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

    private RemoteProfileFrames(HttpClient client, String directory, FileSystem files) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(directory, "directory");
        Intrinsics.checkNotNullParameter(files, "files");
        this.client = client;
        this.files = files;
        this.folder = Path.Companion.get$default(Path.Companion, directory, false, 1, (Object) null).resolve("v1");
        this.mutex = MutexKt.Mutex$default(false, 1, (Object) null);
        this.log = Logger.Companion.withTag("RemoteProfileFrames");
        this.available = StateFlowKt.MutableStateFlow(MapsKt.emptyMap());
        this.cached = FlowKt.asStateFlow(this.available);
    }

    public /* synthetic */ RemoteProfileFrames(HttpClient httpClient, String str, FileSystem fileSystem, int i) {
        this(httpClient, str, FileSystem.SYSTEM);
    }

    public final StateFlow<Map<String, LocalProfileFrame>> getCached$KawaiiAnimesKMP_composeApp() {
        return this.cached;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0097 A[Catch: all -> 0x01da, TRY_LEAVE, TryCatch #0 {all -> 0x01da, blocks: (B:15:0x008e, B:17:0x0097, B:24:0x00d6, B:25:0x0111, B:27:0x011b, B:29:0x0138, B:34:0x014d, B:39:0x0162, B:40:0x016f, B:41:0x0190, B:43:0x0199, B:45:0x01b6, B:46:0x01c1, B:23:0x00d1), top: B:56:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:27:0x011b A[Catch: all -> 0x01da, TryCatch #0 {all -> 0x01da, blocks: (B:15:0x008e, B:17:0x0097, B:24:0x00d6, B:25:0x0111, B:27:0x011b, B:29:0x0138, B:34:0x014d, B:39:0x0162, B:40:0x016f, B:41:0x0190, B:43:0x0199, B:45:0x01b6, B:46:0x01c1, B:23:0x00d1), top: B:56:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x0138 A[Catch: all -> 0x01da, TryCatch #0 {all -> 0x01da, blocks: (B:15:0x008e, B:17:0x0097, B:24:0x00d6, B:25:0x0111, B:27:0x011b, B:29:0x0138, B:34:0x014d, B:39:0x0162, B:40:0x016f, B:41:0x0190, B:43:0x0199, B:45:0x01b6, B:46:0x01c1, B:23:0x00d1), top: B:56:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0145  */
    /* JADX WARN: Code duplicated, block: B:32:0x0149  */
    /* JADX WARN: Code duplicated, block: B:34:0x014d A[Catch: all -> 0x01da, TryCatch #0 {all -> 0x01da, blocks: (B:15:0x008e, B:17:0x0097, B:24:0x00d6, B:25:0x0111, B:27:0x011b, B:29:0x0138, B:34:0x014d, B:39:0x0162, B:40:0x016f, B:41:0x0190, B:43:0x0199, B:45:0x01b6, B:46:0x01c1, B:23:0x00d1), top: B:56:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x015e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0199 A[Catch: all -> 0x01da, TryCatch #0 {all -> 0x01da, blocks: (B:15:0x008e, B:17:0x0097, B:24:0x00d6, B:25:0x0111, B:27:0x011b, B:29:0x0138, B:34:0x014d, B:39:0x0162, B:40:0x016f, B:41:0x0190, B:43:0x0199, B:45:0x01b6, B:46:0x01c1, B:23:0x00d1), top: B:56:0x0041 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x0111 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object catalogue$KawaiiAnimesKMP_composeApp(Continuation<? super List<RemoteFrameOption>> continuation) {
        RemoteProfileFrames$catalogue$1 remoteProfileFrames$catalogue$1;
        Json this_$iv;
        Object objFetch;
        List<RemoteFrameOption> list;
        Collection destination$iv$iv;
        HashSet set$iv;
        ArrayList list$iv;
        RemoteFrameOption it;
        boolean z;
        boolean z2;
        if (continuation instanceof RemoteProfileFrames$catalogue$1) {
            RemoteProfileFrames$catalogue$1 remoteProfileFrames$catalogue$2 = (RemoteProfileFrames$catalogue$1) continuation;
            remoteProfileFrames$catalogue$1 = remoteProfileFrames$catalogue$2;
            if ((remoteProfileFrames$catalogue$2.label & Integer.MIN_VALUE) != 0) {
                remoteProfileFrames$catalogue$1.label -= Integer.MIN_VALUE;
            } else {
                remoteProfileFrames$catalogue$1 = new RemoteProfileFrames$catalogue$1(this, continuation);
            }
        } else {
            remoteProfileFrames$catalogue$1 = new RemoteProfileFrames$catalogue$1(this, continuation);
        }
        Object $result = remoteProfileFrames$catalogue$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (remoteProfileFrames$catalogue$1.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    Continuation<? super List<RemoteFrameOption>> continuation2 = this.mutex;
                    continuation = continuation2;
                    RemoteProfileFrames$catalogue$1 remoteProfileFrames$catalogue$3 = remoteProfileFrames$catalogue$1;
                    remoteProfileFrames$catalogue$3.L$0$5f790d9c = continuation;
                    remoteProfileFrames$catalogue$1.label = 1;
                    if (continuation2.lock((Object) null, remoteProfileFrames$catalogue$3) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    list = this.catalogue;
                    if (list == null) {
                        this_$iv = json;
                        RemoteProfileFrames$catalogue$1 remoteProfileFrames$catalogue$4 = remoteProfileFrames$catalogue$1;
                        remoteProfileFrames$catalogue$4.L$0$5f790d9c = continuation;
                        remoteProfileFrames$catalogue$1.L$1$5f790d9c = this_$iv;
                        remoteProfileFrames$catalogue$1.label = 2;
                        objFetch = fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/catalog.json", 32768, remoteProfileFrames$catalogue$4);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String string$iv = StringsKt.decodeToString((byte[]) objFetch);
                        Json json2 = this_$iv;
                        json2.getSerializersModule();
                        Iterable $this$filterTo$iv$iv = (Iterable) json2.decodeFromString(new ArrayListSerializer(RemoteFrameOption.INSTANCE.serializer()), string$iv);
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            it = (RemoteFrameOption) element$iv$iv;
                            if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it.getId())) {
                                if (StringsKt.isBlank(it.getTitle())) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (z2 || it.getTitle().length() > 180) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$distinctBy$iv = (List) destination$iv$iv;
                        set$iv = new HashSet();
                        list$iv = new ArrayList();
                        for (Object e$iv : $this$distinctBy$iv) {
                            if (set$iv.add(((RemoteFrameOption) e$iv).getId())) {
                                list$iv.add(e$iv);
                            }
                        }
                        ArrayList arrayList = list$iv;
                        this.catalogue = arrayList;
                        list = arrayList;
                        break;
                    }
                    List<RemoteFrameOption> list2 = list;
                    continuation.unlock((Object) null);
                    return list2;
                case 1:
                    continuation = remoteProfileFrames$catalogue$1.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    list = this.catalogue;
                    if (list == null) {
                        this_$iv = json;
                        RemoteProfileFrames$catalogue$1 remoteProfileFrames$catalogue$5 = remoteProfileFrames$catalogue$1;
                        remoteProfileFrames$catalogue$5.L$0$5f790d9c = continuation;
                        remoteProfileFrames$catalogue$1.L$1$5f790d9c = this_$iv;
                        remoteProfileFrames$catalogue$1.label = 2;
                        objFetch = fetch("https://apiv2.kawaiianimes.app/profile-frames/v1/catalog.json", 32768, remoteProfileFrames$catalogue$5);
                        if (objFetch == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        String string$iv2 = StringsKt.decodeToString((byte[]) objFetch);
                        Json json3 = this_$iv;
                        json3.getSerializersModule();
                        Iterable $this$filterTo$iv$iv2 = (Iterable) json3.decodeFromString(new ArrayListSerializer(RemoteFrameOption.INSTANCE.serializer()), string$iv2);
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            it = (RemoteFrameOption) element$iv$iv;
                            if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it.getId())) {
                                z = false;
                            } else {
                                if (StringsKt.isBlank(it.getTitle())) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    z = false;
                                } else {
                                    z = false;
                                }
                            }
                            if (z) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$distinctBy$iv2 = (List) destination$iv$iv;
                        set$iv = new HashSet();
                        list$iv = new ArrayList();
                        while (r0.hasNext()) {
                            if (set$iv.add(((RemoteFrameOption) e$iv).getId())) {
                                list$iv.add(e$iv);
                            }
                        }
                        ArrayList arrayList2 = list$iv;
                        this.catalogue = arrayList2;
                        list = arrayList2;
                        break;
                    }
                    List<RemoteFrameOption> list3 = list;
                    continuation.unlock((Object) null);
                    return list3;
                case 2:
                    this_$iv = remoteProfileFrames$catalogue$1.L$1$5f790d9c;
                    continuation = remoteProfileFrames$catalogue$1.L$0$5f790d9c;
                    ResultKt.throwOnFailure($result);
                    objFetch = $result;
                    String string$iv3 = StringsKt.decodeToString((byte[]) objFetch);
                    Json json4 = this_$iv;
                    json4.getSerializersModule();
                    Iterable $this$filterTo$iv$iv3 = (Iterable) json4.decodeFromString(new ArrayListSerializer(RemoteFrameOption.INSTANCE.serializer()), string$iv3);
                    destination$iv$iv = new ArrayList();
                    while (r0.hasNext()) {
                        it = (RemoteFrameOption) element$iv$iv;
                        if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(it.getId())) {
                            z = false;
                        } else {
                            if (StringsKt.isBlank(it.getTitle())) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                z = false;
                            } else {
                                z = false;
                            }
                        }
                        if (z) {
                            destination$iv$iv.add(element$iv$iv);
                        }
                    }
                    Iterable $this$distinctBy$iv3 = (List) destination$iv$iv;
                    set$iv = new HashSet();
                    list$iv = new ArrayList();
                    while (r0.hasNext()) {
                        if (set$iv.add(((RemoteFrameOption) e$iv).getId())) {
                            list$iv.add(e$iv);
                        }
                    }
                    ArrayList arrayList3 = list$iv;
                    this.catalogue = arrayList3;
                    list = arrayList3;
                    List<RemoteFrameOption> list4 = list;
                    continuation.unlock((Object) null);
                    return list4;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Throwable th) {
            continuation.unlock((Object) null);
            throw th;
        }
    }

    public static String thumbnail(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        if (RemoteProfileFrameIdsKt.getRemoteProfileFrameIds().contains(id)) {
            return "https://apiv2.kawaiianimes.app/profile-frames/v1/" + id + "/preview.webp";
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v30, types: [com.darkdeveloper.kawaiianimes.data.repository.LocalProfileFrame] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6 */
    public final Object loadOrNull$KawaiiAnimesKMP_composeApp(String id, Continuation<? super LocalProfileFrame> continuation) {
        RemoteProfileFrames$loadOrNull$1 remoteProfileFrames$loadOrNull$1;
        ?? r8;
        Object objLoad$KawaiiAnimesKMP_composeApp$176a1fff;
        if (continuation instanceof RemoteProfileFrames$loadOrNull$1) {
            RemoteProfileFrames$loadOrNull$1 remoteProfileFrames$loadOrNull$2 = (RemoteProfileFrames$loadOrNull$1) continuation;
            remoteProfileFrames$loadOrNull$1 = remoteProfileFrames$loadOrNull$2;
            if ((remoteProfileFrames$loadOrNull$2.label & Integer.MIN_VALUE) != 0) {
                remoteProfileFrames$loadOrNull$1.label -= Integer.MIN_VALUE;
            } else {
                remoteProfileFrames$loadOrNull$1 = new RemoteProfileFrames$loadOrNull$1(this, continuation);
            }
        } else {
            remoteProfileFrames$loadOrNull$1 = new RemoteProfileFrames$loadOrNull$1(this, continuation);
        }
        Object $result = remoteProfileFrames$loadOrNull$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r0 = remoteProfileFrames$loadOrNull$1.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    RemoteProfileFrames$loadOrNull$1 remoteProfileFrames$loadOrNull$3 = remoteProfileFrames$loadOrNull$1;
                    remoteProfileFrames$loadOrNull$3.L$0 = id;
                    remoteProfileFrames$loadOrNull$1.label = 1;
                    objLoad$KawaiiAnimesKMP_composeApp$176a1fff = load$KawaiiAnimesKMP_composeApp$176a1fff(id, remoteProfileFrames$loadOrNull$3);
                    if (objLoad$KawaiiAnimesKMP_composeApp$176a1fff == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    id = (String) remoteProfileFrames$loadOrNull$1.L$0;
                    ResultKt.throwOnFailure($result);
                    objLoad$KawaiiAnimesKMP_composeApp$176a1fff = $result;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r0 = (LocalProfileFrame) objLoad$KawaiiAnimesKMP_composeApp$176a1fff;
            r8 = r0;
        } catch (CancellationException e) {
            throw r0;
        } catch (Exception unused) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                String str = "No se pudo cargar el marco " + id;
            }
            r8 = 0;
        }
        return r8;
    }

    public final Object load$KawaiiAnimesKMP_composeApp$176a1fff(String id, Continuation<? super LocalProfileFrame> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new RemoteProfileFrames$load$2(id, this, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0059  */
    private static RemoteFrameManifest parseManifest(String id, String raw) {
        boolean z;
        Json this_$iv = json;
        this_$iv.getSerializersModule();
        Object objDecodeFromString = this_$iv.decodeFromString(RemoteFrameManifest.INSTANCE.serializer(), raw);
        RemoteFrameManifest it = (RemoteFrameManifest) objDecodeFromString;
        if (Intrinsics.areEqual(it.getId(), id)) {
            int bytes = it.getBytes();
            boolean z2 = bytes > 0 && bytes < 250001;
            if (z2 && sha256.matches(it.getSha256())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return (RemoteFrameManifest) objDecodeFromString;
        }
        throw new IllegalStateException("Check failed.");
    }

    private final void store(Path target, byte[] bytes) {
        Path temporary = this.folder.resolve(target.name() + ".part");
        try {
            FileSystem $this$iv = this.files;
            BufferedSink bufferedSink = (Closeable) Okio.buffer($this$iv.sink(temporary, false));
            BufferedSink bufferedSinkWrite = null;
            BufferedSink bufferedSink2 = null;
            try {
                bufferedSinkWrite = bufferedSink.write(bytes);
                if (bufferedSink != null) {
                    try {
                        bufferedSink.close();
                    } catch (Throwable th) {
                        bufferedSink2 = bufferedSink;
                    }
                }
            } catch (Throwable th2) {
                bufferedSink2 = bufferedSinkWrite;
                if (bufferedSink != null) {
                    try {
                        bufferedSink.close();
                    } catch (Throwable t$iv$iv) {
                        ExceptionsKt.addSuppressed(bufferedSink2, t$iv$iv);
                    }
                }
            }
            BufferedSink bufferedSink3 = bufferedSink2;
            if (bufferedSink3 != null) {
                throw bufferedSink3;
            }
            this.files.atomicMove(temporary, target);
            this.files.delete(temporary, false);
        } catch (Throwable th3) {
            this.files.delete(temporary, false);
            throw th3;
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames$fetch$2, reason: invalid class name */
    /* JADX INFO: compiled from: RemoteProfileFrames.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$fetch$2.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328, d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "response", "Lio/ktor/client/statement/HttpResponse;"})
    @DebugMetadata(f = "RemoteProfileFrames.kt", l = {132, 132}, nl = {132, 133}, i = {0, 1}, s = {"L$0", "L$0"}, n = {"response", "response"}, m = "invokeSuspend", c = "com.darkdeveloper.kawaiianimes.data.repository.RemoteProfileFrames$fetch$2", v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<HttpResponse, Continuation<? super byte[]>, Object> {
        private int label;
        private /* synthetic */ Object L$0;
        private /* synthetic */ int $limit;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(int $limit, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$limit = $limit;
        }

        public final Continuation<Unit> create(Object value, Continuation<?> continuation) {
            Continuation<Unit> anonymousClass2 = new AnonymousClass2(this.$limit, continuation);
            anonymousClass2.L$0 = value;
            return anonymousClass2;
        }

        private Object invoke(HttpResponse p1, Continuation<? super byte[]> continuation) {
            return create(p1, continuation).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0088  */
        /* JADX WARN: Code duplicated, block: B:20:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:21:0x00a7  */
        /* JADX WARN: Code duplicated, block: B:23:0x00ab  */
        /* JADX WARN: Code duplicated, block: B:25:0x00b5  */
        public final Object invokeSuspend(Object $result) {
            Object remaining;
            Object objBodyAsChannel;
            byte[] byteArray;
            boolean z;
            HttpResponse response = (HttpResponse) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch (this.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                        throw new IllegalStateException("Check failed.");
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(response);
                    this.label = 1;
                    objBodyAsChannel = HttpResponseKt.bodyAsChannel(response, (Continuation) this);
                    if (objBodyAsChannel == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(response);
                    this.label = 2;
                    remaining = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) objBodyAsChannel, ((long) this.$limit) + 1, (Continuation) this);
                    if (remaining == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    byteArray = SourcesKt.readByteArray((Source) remaining);
                    if (byteArray.length <= this.$limit) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        return byteArray;
                    }
                    throw new IllegalStateException("Check failed.");
                case 1:
                    ResultKt.throwOnFailure($result);
                    objBodyAsChannel = $result;
                    this.L$0 = SpillingKt.nullOutSpilledVariable(response);
                    this.label = 2;
                    remaining = ByteReadChannelOperationsKt.readRemaining((ByteReadChannel) objBodyAsChannel, ((long) this.$limit) + 1, (Continuation) this);
                    if (remaining == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    byteArray = SourcesKt.readByteArray((Source) remaining);
                    if (byteArray.length <= this.$limit) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        throw new IllegalStateException("Check failed.");
                    }
                    return byteArray;
                case 2:
                    ResultKt.throwOnFailure($result);
                    remaining = $result;
                    byteArray = SourcesKt.readByteArray((Source) remaining);
                    if (byteArray.length <= this.$limit) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        throw new IllegalStateException("Check failed.");
                    }
                    return byteArray;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        public final /* bridge */ /* synthetic */ Object invoke(Object p1, Object p2) {
            return create((HttpResponse) p1, (Continuation) p2).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object fetch(String url, int limit, Continuation<? super byte[]> continuation) {
        HttpClient $this$prepareGet_u24default$iv = this.client;
        HttpRequestBuilder builder$iv$iv$iv = new HttpRequestBuilder();
        HttpRequestKt.url(builder$iv$iv$iv, url);
        builder$iv$iv$iv.setMethod(HttpMethod.Get);
        return new HttpStatement(builder$iv$iv$iv, $this$prepareGet_u24default$iv).execute(new AnonymousClass2(limit, null), continuation);
    }

    /* JADX INFO: compiled from: RemoteProfileFrames.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/repository/RemoteProfileFrames$Companion;", "", "<init>", "()V", "origin", "", "sha256", "Lkotlin/text/Regex;", "getSha256", "()Lkotlin/text/Regex;", "json", "Lkotlinx/serialization/json/Json;", "getJson", "()Lkotlinx/serialization/json/Json;", "KawaiiAnimesKMP:composeApp"})
    private static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }

        private static Regex getSha256() {
            return RemoteProfileFrames.sha256;
        }

        private static Json getJson() {
            return RemoteProfileFrames.json;
        }
    }

    static {
        new Companion((byte) 0);
        $stable = 8;
        sha256 = new Regex("[a-f0-9]{64}");
        json = JsonKt.Json$default((Json) null, RemoteProfileFrames::json$lambda$0, 1, (Object) null);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005d  */
    public static final /* synthetic */ RemoteFrameManifest access$parseManifest(RemoteProfileFrames $this, String id, String raw) {
        boolean z;
        Json json2 = json;
        json2.getSerializersModule();
        Object objDecodeFromString = json2.decodeFromString(RemoteFrameManifest.INSTANCE.serializer(), raw);
        RemoteFrameManifest remoteFrameManifest = (RemoteFrameManifest) objDecodeFromString;
        if (Intrinsics.areEqual(remoteFrameManifest.getId(), id)) {
            int bytes = remoteFrameManifest.getBytes();
            boolean z2 = bytes > 0 && bytes < 250001;
            if (z2 && sha256.matches(remoteFrameManifest.getSha256())) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
        }
        if (z) {
            return (RemoteFrameManifest) objDecodeFromString;
        }
        throw new IllegalStateException("Check failed.");
    }

    public static final /* synthetic */ void access$store(RemoteProfileFrames $this, Path target, byte[] bytes) {
        Path pathResolve = $this.folder.resolve(target.name() + ".part");
        try {
            BufferedSink bufferedSink = (Closeable) Okio.buffer($this.files.sink(pathResolve, false));
            BufferedSink bufferedSinkWrite = null;
            BufferedSink bufferedSink2 = null;
            try {
                try {
                    bufferedSinkWrite = bufferedSink.write(bytes);
                    if (bufferedSink != null) {
                        try {
                            bufferedSink.close();
                        } catch (Throwable th) {
                            bufferedSink2 = bufferedSink;
                        }
                    }
                } catch (Throwable th2) {
                    bufferedSink2 = bufferedSinkWrite;
                    if (bufferedSink != null) {
                        try {
                            bufferedSink.close();
                        } catch (Throwable th3) {
                            ExceptionsKt.addSuppressed(bufferedSink2, th3);
                        }
                    }
                }
                BufferedSink bufferedSink3 = bufferedSink2;
                if (bufferedSink3 != null) {
                    throw bufferedSink3;
                }
                $this.files.atomicMove(pathResolve, target);
                $this.files.delete(pathResolve, false);
            } catch (Throwable th4) {
                if (bufferedSink != null) {
                    try {
                        bufferedSink.close();
                    } catch (Throwable unused) {
                    }
                }
                throw th4;
            }
        } catch (Throwable th5) {
            $this.files.delete(pathResolve, false);
            throw th5;
        }
    }
}
