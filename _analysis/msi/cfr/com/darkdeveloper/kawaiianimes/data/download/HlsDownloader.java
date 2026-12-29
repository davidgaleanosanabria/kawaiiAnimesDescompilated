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
 *  io.ktor.client.request.UtilsKt
 *  io.ktor.client.statement.HttpResponse
 *  io.ktor.client.statement.HttpResponseKt
 *  io.ktor.client.statement.HttpStatement
 *  io.ktor.http.HttpMessageBuilder
 *  io.ktor.http.HttpMethod
 *  io.ktor.http.HttpStatusCode
 *  io.ktor.http.HttpStatusCodeKt
 *  io.ktor.utils.io.ByteReadChannel
 *  io.ktor.utils.io.ByteReadChannelOperationsKt
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.concurrent.ThreadsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.ByteStreamsKt
 *  kotlin.io.CloseableKt
 *  kotlin.io.FilesKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$LongRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.sequences.Sequence
 *  kotlin.sequences.SequencesKt
 *  kotlin.text.Charsets
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.JobKt
 */
package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.download.DesktopAppDirs;
import com.darkdeveloper.kawaiianimes.data.download.HlsDownloader;
import com.darkdeveloper.kawaiianimes.data.download.HlsPlaylistSupport;
import com.darkdeveloper.kawaiianimes.data.download.HlsResumePolicyKt;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import com.darkdeveloper.kawaiianimes.native.DesktopNativeRuntime;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCode;
import io.ktor.http.HttpStatusCodeKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.invoke.LambdaMetafactory;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.JobKt;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 D2\u00020\u0001:\u0006DEGHIJB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005JZ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e2$\b\u0002\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0010j\u0002`\u0014H\u0086@\u00a2\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J,\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0018J2\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@\u00a2\u0006\u0002\u0010$J2\u0010%\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@\u00a2\u0006\u0002\u0010$J\u001e\u0010&\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0002J\u0018\u0010(\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u001fH\u0002J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bH\u0002J\u0018\u0010,\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020#H\u0002J#\u0010.\u001a\b\u0012\u0004\u0012\u00020#0/2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020#\u00a2\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020#H\u0002J\u001e\u00108\u001a\u0002092\u0006\u00105\u001a\u0002062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0002J\u0018\u0010;\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020#H\u0002J\u0018\u0010=\u001a\u00020\u00132\u0006\u0010-\u001a\u00020#2\u0006\u0010>\u001a\u00020#H\u0002J6\u0010?\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010@\u001a\u00020AH\u0082@\u00a2\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000Z=\u0010F\"\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00102\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0010\u00f8\u0001\u0000\u00ca\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000\u0082\u0002\u0004\n\u0002\b\u001a\u00a8\u0006K"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;", "", "httpClient", "Lio/ktor/client/HttpClient;", "<init>", "(Lio/ktor/client/HttpClient;)V", "log", "Lco/touchlab/kermit/Logger;", "download", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "streamUrl", "", "downloadId", "streamHeaders", "", "onProgress", "Lkotlin/Function3;", "", "", "", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$ProgressCallback;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveMediaPlaylist", "url", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseMasterPlaylist", "", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsVariant;", "content", "baseUrl", "parseMediaPlaylist", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsMediaPlaylist;", "downloadSegment", "segmentUrl", "targetFile", "Ljava/io/File;", "(Ljava/lang/String;Ljava/io/File;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadSegmentSafely", "reconcileExistingSegments", "segments", "writeLocalPlaylist", "playlist", "localResourcePath", "resourceUrl", "remuxAndValidate", "source", "migrateLegacyTs", "Lkotlin/Result;", "legacyTs", "migrateLegacyTs-gIAlu-s", "(Ljava/lang/String;Ljava/io/File;)Ljava/lang/Object;", "validateMp4", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$MediaValidation;", "payload", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "file", "runNativeProcess", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult;", "command", "cleanupSuccessfulDownload", "keep", "atomicMove", "target", "fetchPlaylist", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "(Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countDownloadedSegments", "Companion", "DownloadResult", "ProgressCallback", "NativeProcessResult", "MediaValidation", "HlsVariant", "HlsMediaPlaylist", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nHlsDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsDownloader.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsDownloader\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 builders.kt\nio/ktor/client/request/BuildersKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,633:1\n71#2,2:634\n73#2:645\n71#2,2:646\n73#2:657\n71#2,2:658\n73#2:669\n71#2,2:670\n73#2:681\n71#2,2:682\n73#2:693\n164#2,2:694\n166#2:705\n164#2,2:706\n166#2:717\n164#2,2:718\n166#2:729\n71#2,2:730\n73#2:741\n71#2,2:773\n73#2:784\n164#2,2:786\n166#2:797\n133#2,2:846\n135#2:857\n164#2,2:858\n166#2:869\n31#3,9:636\n31#3,9:648\n31#3,9:660\n31#3,9:672\n31#3,9:684\n31#3,9:696\n31#3,9:708\n31#3,9:720\n31#3,9:732\n31#3,9:775\n31#3,9:788\n31#3,9:848\n31#3,9:860\n777#4:742\n873#4,2:743\n2329#4,14:745\n2753#4,14:759\n2199#4,2:811\n1745#4:813\n1820#4,3:814\n1745#4:817\n1820#4,3:818\n2208#4,3:821\n1745#4:824\n1820#4,3:825\n1#5:785\n595#6:798\n377#6:799\n596#6,2:800\n598#6:804\n201#6,2:805\n42#6:807\n595#6:836\n377#6:837\n596#6,2:838\n598#6:842\n201#6,2:843\n42#6:845\n221#7,2:802\n221#7,2:840\n3938#8:808\n4474#8,2:809\n15469#8,3:873\n1644#9,2:828\n1644#9,2:830\n184#9,2:832\n1644#9,2:834\n1599#9,3:870\n*S KotlinDebug\n*F\n+ 1 HlsDownloader.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsDownloader\n*L\n86#1:634,2\n86#1:645\n95#1:646,2\n95#1:657\n132#1:658,2\n132#1:669\n147#1:670,2\n147#1:681\n150#1:682,2\n150#1:693\n153#1:694,2\n153#1:705\n172#1:706,2\n172#1:717\n180#1:718,2\n180#1:729\n187#1:730,2\n187#1:741\n198#1:773,2\n198#1:784\n263#1:786,2\n263#1:797\n585#1:846,2\n585#1:857\n590#1:858,2\n590#1:869\n86#1:636,9\n95#1:648,9\n132#1:660,9\n147#1:672,9\n150#1:684,9\n153#1:696,9\n172#1:708,9\n180#1:720,9\n187#1:732,9\n198#1:775,9\n263#1:788,9\n585#1:848,9\n590#1:860,9\n193#1:742\n193#1:743,2\n194#1:745,14\n195#1:759,14\n337#1:811,2\n338#1:813\n338#1:814,3\n339#1:817\n339#1:818,3\n346#1:821,3\n373#1:824\n373#1:825,3\n279#1:798\n279#1:799\n279#1:800,2\n279#1:804\n279#1:805,2\n279#1:807\n576#1:836\n576#1:837\n576#1:838,2\n576#1:842\n576#1:843,2\n576#1:845\n287#1:802,2\n582#1:840,2\n336#1:808\n336#1:809,2\n627#1:873,3\n376#1:828,2\n381#1:830,2\n489#1:832,2\n532#1:834,2\n626#1:870,3\n*E\n"})
public final class HlsDownloader {
    private static Companion Companion;
    private final HttpClient httpClient;
    private final Logger log;
    @JvmField
    private static int $stable;
    private static final int MAX_VIDEO_HEIGHT = 720;
    private static final int BUFFER_SIZE = 8192;
    private static final long NATIVE_PROCESS_TIMEOUT_MINUTES = 10L;

    /*
     * WARNING - void declaration
     */
    public HlsDownloader(HttpClient httpClient) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.httpClient = var1_1;
        this.log = Logger.Companion.withTag("HlsDownloader");
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final Object download(String streamUrl, String downloadId, Map<String, String> streamHeaders, Function3<? super Integer, ? super Integer, ? super Long, Unit> onProgress, Continuation<? super DownloadResult> $completion) {
        block47: {
            if (!($completion instanceof download.1)) ** GOTO lbl-1000
            var22_6 = $completion;
            if ((var22_6.label & -2147483648) != 0) {
                var22_6.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Function3 L$3$5f790d9c;
                    Object L$4;
                    HlsMediaPlaylist L$5$5f790d9c;
                    Ref.LongRef L$6$5f790d9c;
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    int I$0;
                    int I$1;
                    long J$0;
                    /* synthetic */ Object result;
                    private /* synthetic */ HlsDownloader this$0;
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
                        return this.this$0.download(null, null, null, null, (Continuation<? super DownloadResult>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var23_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)streamUrl);
                    $continuation.L$1 = downloadId;
                    $continuation.L$2 = streamHeaders;
                    $continuation.L$3$5f790d9c = onProgress;
                    $continuation.label = 1;
                    v0 = this.resolveMediaPlaylist(streamUrl, streamHeaders, (Continuation<? super String>)$continuation);
                    ** if (v0 != var23_8) goto lbl21
lbl20:
                    // 1 sources

                    return var23_8;
lbl21:
                    // 1 sources

                    ** GOTO lbl30
                }
                case 1: {
                    onProgress = $continuation.L$3$5f790d9c;
                    streamHeaders = (Map)$continuation.L$2;
                    downloadId = (String)$continuation.L$1;
                    streamUrl = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    v1 = (String)v0;
                    if (v1 == null) {
                        return new DownloadResult.Error("No se pudo resolver el media playlist");
                    }
                    mediaPlaylistUrl = v1;
                    $this$iv = this.log;
                    $this$iv.getTag();
                    var10_12 = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Media playlist URL: " + StringsKt.take((String)mediaPlaylistUrl, (int)80) + "...";
                    }
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)streamUrl);
                    $continuation.L$1 = downloadId;
                    $continuation.L$2 = streamHeaders;
                    $continuation.L$3$5f790d9c = onProgress;
                    $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)mediaPlaylistUrl);
                    $continuation.label = 2;
                    v2 = this.parseMediaPlaylist(mediaPlaylistUrl, streamHeaders, (Continuation<? super HlsMediaPlaylist>)$continuation);
                    ** if (v2 != var23_8) goto lbl51
lbl50:
                    // 1 sources

                    return var23_8;
lbl51:
                    // 1 sources

                    ** GOTO lbl61
                }
                case 2: {
                    mediaPlaylistUrl = (String)$continuation.L$4;
                    onProgress = $continuation.L$3$5f790d9c;
                    streamHeaders = (Map)$continuation.L$2;
                    downloadId = (String)$continuation.L$1;
                    streamUrl = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl61:
                    // 2 sources

                    v3 = (HlsMediaPlaylist)v2;
                    if (v3 == null) {
                        return new DownloadResult.Error("No se pudo leer el media playlist");
                    }
                    mediaPlaylist = v3;
                    if (v3.getSegmentUrls().isEmpty()) {
                        return new DownloadResult.Error("No se encontraron segmentos en el playlist");
                    }
                    $this$iv = this.log;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv /* !! */ .getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Found " + mediaPlaylist.getSegmentUrls().size() + " segments";
                    }
                    var9_19 = mediaPlaylist.getAllResourceUrls();
                    var8_22 = downloadId;
                    $this$iv = this;
                    this_$iv$iv = DesktopAppDirs.INSTANCE.segmentIndexFile((String)var8_22);
                    this_$iv$iv /* !! */  = DesktopAppDirs.INSTANCE.downloadDir((String)var8_22).listFiles();
                    if (this_$iv$iv /* !! */  != null) {
                        var13_23 = this_$iv$iv /* !! */ ;
                        var15_24 = this_$iv$iv /* !! */ ;
                        var16_27 = new ArrayList<E>();
                        for (Object var19_42 : var15_24) {
                            var20_43 = var19_42;
                            v4 = var19_42.getName();
                            Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getName(...)");
                            if (!StringsKt.endsWith$default((String)v4, (String)".part", (boolean)false, (int)2, null)) continue;
                            var16_27.add((File)var19_42);
                        }
                        var13_23 = (List)var16_27;
                        var15_24 = var13_23.iterator();
                        while (var15_24.hasNext()) {
                            var16_27 = var15_24.next();
                            var14_47 = (File)var16_27;
                            var14_47.delete();
                        }
                    }
                    var14_47 = severity$iv$iv = (Iterable)var9_19;
                    var15_24 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)severity$iv$iv, (int)10));
                    var14_47 = var14_47.iterator();
                    while (var14_47.hasNext()) {
                        var17_35 = var14_47.next();
                        var18_38 = (String)var17_35;
                        var13_23 = var15_24;
                        var13_23.add(HlsResumePolicyKt.stableHlsSegmentKey(var18_38));
                    }
                    this_$iv$iv /* !! */  = (List)var15_24;
                    var15_24 = var13_23 = (Iterable)var9_19;
                    var16_27 = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)var13_23, (int)10));
                    var17_36 = var15_24.iterator();
                    while (var17_36.hasNext()) {
                        var18_39 = var17_36.next();
                        var19_42 = (String)var18_39;
                        var13_23 = var16_27;
                        var13_23.add(HlsResumePolicyKt.stableHlsResourceIdentity((String)var19_42));
                    }
                    severity$iv$iv = (List)var16_27;
                    var14_47 = $this$iv;
                    try {
                        (HlsDownloader)var14_47;
                        var15_24 = Result.constructor-impl((Object)(this_$iv$iv.exists() != false ? FilesKt.readLines$default((File)this_$iv$iv, null, (int)1, null) : CollectionsKt.emptyList()));
                    }
                    catch (Throwable var16_28) {
                        var15_24 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var16_28));
                    }
                    var14_47 = var15_24;
                    var15_24 = CollectionsKt.emptyList();
                    var13_23 = (List)(Result.isFailure-impl((Object)var14_47) != false ? var15_24 : var14_47);
                    var14_47 = (Iterable)this_$iv$iv /* !! */ ;
                    var16_29 = 0;
                    var14_47 = var14_47.iterator();
                    while (var14_47.hasNext()) {
                        var17_36 = var14_47.next();
                        if ((var18_37 = var16_29++) < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        var19_42 = (String)var17_36;
                        var20_44 = var18_37;
                        $this$iv = DesktopAppDirs.INSTANCE.segmentFile((String)var8_22, (String)var19_42);
                        if (((Collection)var13_23).isEmpty() == false && !Intrinsics.areEqual((Object)CollectionsKt.getOrNull((List)var13_23, (int)var20_44), severity$iv$iv.get(var20_44))) {
                            $this$iv.delete();
                        }
                        if (!(var9_19 = DesktopAppDirs.INSTANCE.segmentFile((String)var8_22, var20_44)).exists()) continue;
                        var15_25 = var13_23.isEmpty() != false || Intrinsics.areEqual((Object)CollectionsKt.getOrNull((List)var13_23, (int)var20_44), severity$iv$iv.get(var20_44)) != false;
                        if (var15_25) {
                            if (!$this$iv.exists()) {
                                if (var9_19.renameTo((File)$this$iv)) continue;
                                FilesKt.copyTo$default((File)var9_19, (File)$this$iv, (boolean)true, (int)0, (int)4, null);
                                var9_19.delete();
                                continue;
                            }
                            var9_19.delete();
                            continue;
                        }
                        var9_19.delete();
                    }
                    var14_47 = DesktopAppDirs.INSTANCE.segmentsDir((String)var8_22);
                    var17_36 = var16_30 = (Iterable)this_$iv$iv /* !! */ ;
                    var18_40 /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)var16_30, (int)10));
                    var20_45 = var17_36.iterator();
                    while (var20_45.hasNext()) {
                        $this$iv = var20_45.next();
                        $this$iv = (String)$this$iv;
                        var13_23 = var18_40 /* !! */ ;
                        v5 = DesktopAppDirs.INSTANCE.segmentFile((String)var8_22, (String)$this$iv).getAbsoluteFile();
                        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getAbsoluteFile(...)");
                        var13_23.add(FilesKt.normalize((File)v5).getPath());
                    }
                    var15_26 = CollectionsKt.toSet((Iterable)((List)var18_40 /* !! */ ));
                    var16_30 = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkTopDown((File)var14_47)), (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, reconcileExistingSegments$lambda$4(java.io.File ), (Ljava/io/File;)Ljava/lang/Boolean;)());
                    var17_36 = var16_30.iterator();
                    while (var17_36.hasNext()) {
                        var18_40 /* !! */  = var17_36.next();
                        var19_42 = (File)var18_40 /* !! */ ;
                        v6 = var19_42.getAbsoluteFile();
                        Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getAbsoluteFile(...)");
                        if (var15_26.contains(FilesKt.normalize((File)v6).getPath())) continue;
                        var19_42.delete();
                    }
                    var16_30 = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkBottomUp((File)var14_47)), (Function1)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, reconcileExistingSegments$lambda$6(java.io.File java.io.File ), (Ljava/io/File;)Ljava/lang/Boolean;)((File)var14_47));
                    var17_36 = var16_30.iterator();
                    while (var17_36.hasNext()) {
                        var18_40 /* !! */  = var17_36.next();
                        var19_42 = (File)var18_40 /* !! */ ;
                        var19_42.delete();
                    }
                    var16_30 = new File(this_$iv$iv.getParentFile(), this_$iv$iv.getName() + ".tmp");
                    FilesKt.writeText$default((File)var16_30, (String)CollectionsKt.joinToString$default((Iterable)((Iterable)severity$iv$iv), (CharSequence)"\n", null, null, (int)0, null, null, (int)62, null), null, (int)2, null);
                    if (this_$iv$iv.exists()) {
                        this_$iv$iv.delete();
                    }
                    if (!var16_30.renameTo(this_$iv$iv)) {
                        FilesKt.copyTo$default((File)var16_30, (File)this_$iv$iv, (boolean)true, (int)0, (int)4, null);
                        var16_30.delete();
                    }
                    totalBytes /* !! */  = new Ref.LongRef();
                    var8_22 = ((Iterable)mediaPlaylist.getAllResourceUrls()).iterator();
                    var9_20 = 0;
                    break block47;
                }
                case 3: {
                    startTime = $continuation.J$0;
                    resourceIndex = $continuation.I$1;
                    var9_20 = $continuation.I$0;
                    (File)$continuation.L$9;
                    resourceUrl = (String)$continuation.L$8;
                    var8_22 = (Iterator)$continuation.L$7;
                    totalBytes /* !! */  = $continuation.L$6$5f790d9c;
                    mediaPlaylist = $continuation.L$5$5f790d9c;
                    mediaPlaylistUrl = (String)$continuation.L$4;
                    onProgress = $continuation.L$3$5f790d9c;
                    streamHeaders = (Map)$continuation.L$2;
                    downloadId = (String)$continuation.L$1;
                    streamUrl = (String)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)segmentFile);
                        v7 = segmentFile;
                        while (true) {
                            segmentBytes = ((Number)v7).longValue();
                            durationMs = System.currentTimeMillis() - startTime;
                            speedMbps = durationMs > 0L ? (double)segmentBytes * 8.0 / ((double)durationMs * 1000.0) : 0.0;
                            totalBytes /* !! */ .element += segmentBytes;
                            $this$iv = this.log;
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            if (this_$iv$iv /* !! */ .getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                                v8 = mediaPlaylist.getAllResourceUrls().size();
                                v9 = segmentBytes / 1024L;
                                resourceIndex = "%.1f";
                                v10 = new Object[1];
                                this_$iv$iv /* !! */  = v10;
                                v10[0] = Boxing.boxDouble((double)speedMbps);
                                v11 = String.format(resourceIndex, Arrays.copyOf(this_$iv$iv /* !! */ , this_$iv$iv /* !! */ .length));
                                Intrinsics.checkNotNullExpressionValue((Object)v11, (String)"format(...)");
                                "Resource " + (resourceIndex + 1) + "/" + v8 + " (" + v9 + "KB, " + durationMs + "ms, " + v11 + " Mbps)";
                            }
                            v12 = mediaPlaylist.segmentProgress((String)resourceUrl);
                            if (v12 != null) {
                                completedSegments = ((Number)v12).intValue();
                                onProgress.invoke((Object)Boxing.boxInt((int)completedSegments), (Object)Boxing.boxInt((int)mediaPlaylist.getSegmentUrls().size()), (Object)Boxing.boxLong((long)totalBytes /* !! */ .element));
                            }
                            break block47;
                            break;
                        }
                    }
                    catch (CancellationException e) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        resourceUrl = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (this_$iv$iv /* !! */ .getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) > 0) throw e;
                        "Download cancelled: " + downloadId;
                        throw e;
                    }
                    catch (Exception e) {
                        $this$iv = this.log;
                        (Throwable)e;
                        $this$iv.getTag();
                        this_$iv$iv /* !! */  = (File[])$this$iv;
                        severity$iv$iv = Severity.Error;
                        if (this_$iv$iv /* !! */ .getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Download failed: " + (String)var2_2;
                        }
                        v13 = e.getMessage();
                        v14 = v13;
                        if (v13 != null) return new DownloadResult.Error(v14);
                        v14 = "Error desconocido";
                        return new DownloadResult.Error(v14);
                    }
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        while (var8_22.hasNext()) {
            resourceIndex = var9_20++;
            resourceUrl = (String)var8_22.next();
            JobKt.ensureActive((CoroutineContext)$continuation.getContext());
            segmentFile = DesktopAppDirs.INSTANCE.segmentFile(downloadId, HlsResumePolicyKt.stableHlsSegmentKey((String)resourceUrl));
            if (segmentFile.exists() && segmentFile.length() > 0L) {
                totalBytes /* !! */ .element += segmentFile.length();
                v15 = mediaPlaylist.segmentProgress((String)resourceUrl);
                if (v15 == null) continue;
                completedSegments = ((Number)v15).intValue();
                onProgress.invoke((Object)Boxing.boxInt((int)completedSegments), (Object)Boxing.boxInt((int)mediaPlaylist.getSegmentUrls().size()), (Object)Boxing.boxLong((long)totalBytes /* !! */ .element));
                continue;
            }
            startTime = System.currentTimeMillis();
            $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)streamUrl);
            $continuation.L$1 = downloadId;
            $continuation.L$2 = streamHeaders;
            $continuation.L$3$5f790d9c = onProgress;
            $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)mediaPlaylistUrl);
            $continuation.L$5$5f790d9c = mediaPlaylist;
            $continuation.L$6$5f790d9c = totalBytes /* !! */ ;
            $continuation.L$7 = var8_22;
            $continuation.L$8 = resourceUrl;
            $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)segmentFile);
            $continuation.I$0 = var9_20;
            $continuation.I$1 = resourceIndex;
            $continuation.J$0 = startTime;
            $continuation.label = 3;
            if ((v7 = this.downloadSegmentSafely((String)resourceUrl, segmentFile, streamHeaders, (Continuation<? super Long>)$continuation)) != var23_8) ** continue;
            return var23_8;
        }
        var9_21 = mediaPlaylist;
        var8_22 = downloadId;
        totalBytes /* !! */  = this;
        completedSegments = DesktopAppDirs.INSTANCE.downloadDir((String)var8_22);
        resourceUrl = DesktopAppDirs.INSTANCE.playlistFile((String)var8_22);
        this_$iv$iv /* !! */  = HlsPlaylistSupport.rewriteLocalPlaylist(var9_21.getOriginalLines(), var9_21.getSourceUrl(), (Function1<? super String, String>)(Function1)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)Ljava/lang/Object;, writeLocalPlaylist$lambda$0(com.darkdeveloper.kawaiianimes.data.download.HlsDownloader java.lang.String java.lang.String ), (Ljava/lang/String;)Ljava/lang/String;)((HlsDownloader)totalBytes /* !! */ , (String)var8_22));
        var13_23 = new File(completedSegments, resourceUrl.getName() + ".part");
        FilesKt.writeText$default((File)var13_23, (String)CollectionsKt.joinToString$default((Iterable)((Iterable)this_$iv$iv /* !! */ ), (CharSequence)"\n", null, (CharSequence)"\n", (int)0, null, null, (int)58, null), null, (int)2, null);
        HlsDownloader.atomicMove((File)var13_23, (File)resourceUrl);
        localPlaylist = resourceUrl;
        finalFile = this.remuxAndValidate(downloadId, (File)localPlaylist);
        var8_22 = finalFile;
        totalBytes /* !! */  = downloadId;
        completedSegments = DesktopAppDirs.INSTANCE.downloadDir((String)totalBytes /* !! */ );
        resourceUrl = (Sequence)FilesKt.walkBottomUp((File)completedSegments);
        var13_23 = resourceUrl.iterator();
        while (var13_23.hasNext()) {
            var14_49 /* !! */  = var13_23.next();
            var15_26 = (File)var14_49 /* !! */ ;
            if (Intrinsics.areEqual((Object)var15_26, (Object)completedSegments) || Intrinsics.areEqual((Object)var15_26.getAbsoluteFile(), (Object)var8_22.getAbsoluteFile())) continue;
            if (var15_26.isDirectory()) {
                var14_49 /* !! */  = var15_26.listFiles();
                if (!(var14_49 /* !! */  == null || ((E)var14_49 /* !! */ ).length == 0 != false)) continue;
                var15_26.delete();
                continue;
            }
            var15_26.delete();
        }
        $this$iv = this.log;
        $this$iv.getTag();
        var15_26 = (BaseLogger)$this$iv;
        severity$iv$iv = Severity.Debug;
        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
            "Download complete: " + mediaPlaylist.getSegmentUrls().size() + " segments \u2192 " + finalFile.getName();
        }
        v16 = finalFile.getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue((Object)v16, (String)"getAbsolutePath(...)");
        return new DownloadResult.Success(v16, finalFile.length());
    }

    private static /* synthetic */ Object download$default$506aeb11(HlsDownloader hlsDownloader, String string2, String string3, Map map2, Function3 function3, Continuation continuation, int n) {
        if ((n & 4) != 0) {
            map2 = MapsKt.emptyMap();
        }
        if ((n & 8) != 0) {
            function3 = HlsDownloader::download$lambda$0;
        }
        return hlsDownloader.download(string2, string3, map2, (Function3<? super Integer, ? super Integer, ? super Long, Unit>)function3, (Continuation<? super DownloadResult>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object resolveMediaPlaylist(String url, Map<String, String> streamHeaders, Continuation<? super String> $completion) {
        if (!($completion instanceof resolveMediaPlaylist.1)) ** GOTO lbl-1000
        var4_5 = $completion;
        if ((var4_5.label & -2147483648) != 0) {
            var4_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ HlsDownloader this$0;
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
                    return HlsDownloader.access$resolveMediaPlaylist(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_10 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = url;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable(streamHeaders);
                $continuation.label = 1;
                v0 = this.fetchPlaylist((String)url, streamHeaders, StreamingResourceKind.MASTER_PLAYLIST, (Continuation<? super String>)$continuation);
                if (v0 == var5_10) {
                    return var5_10;
                }
                ** GOTO lbl25
            }
            case 1: {
                (Map)$continuation.L$1;
                url = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                if ((content = (String)v0) == null) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Error;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "fetchPlaylist returned null for: " + StringsKt.take((String)url, (int)80);
                    }
                    return null;
                }
                if (!StringsKt.contains$default((CharSequence)content, (CharSequence)"#EXT-X-STREAM-INF", (boolean)false, (int)2, null)) {
                    if (!(StringsKt.contains$default((CharSequence)content, (CharSequence)"#EXTM3U", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)content, (CharSequence)"#EXTINF", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)content, (CharSequence)".ts", (boolean)false, (int)2, null))) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Error;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "Content is NOT a valid M3U8. First 200 chars: " + StringsKt.take((String)content, (int)200);
                        }
                        return null;
                    }
                    return url;
                }
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                v1 = content;
                content = url;
                url = v1;
                this_$iv$iv = new ArrayList<E>();
                url = StringsKt.lines((CharSequence)((CharSequence)url));
                for (severity$iv$iv = 0; severity$iv$iv < url.size(); ++severity$iv$iv) {
                    var5_10 = StringsKt.trim((CharSequence)((String)url.get(severity$iv$iv))).toString();
                    if (!StringsKt.startsWith$default((String)var5_10, (String)"#EXT-X-STREAM-INF:", (boolean)false, (int)2, null)) continue;
                    var5_10 = StringsKt.removePrefix((String)var5_10, (CharSequence)"#EXT-X-STREAM-INF:");
                    v2 = HlsPlaylistSupport.extractAttribute((String)var5_10, "BANDWIDTH");
                    var28_13 = v2 != null && (v2 = StringsKt.toLongOrNull((String)v2)) != null ? v2.longValue() : 0L;
                    v3 = HlsPlaylistSupport.extractAttribute((String)var5_10, "RESOLUTION");
                    if (v3 == null) {
                        v3 = "";
                    }
                    var5_10 = v3;
                    v4 = new String[1];
                    var6_12 /* !! */  = v4;
                    v4[0] = "x";
                    v5 = (String)CollectionsKt.lastOrNull((List)StringsKt.split$default((CharSequence)v3, (String[])var6_12 /* !! */ , (boolean)false, (int)0, (int)6, null));
                    v6 = v5 != null && (v5 = StringsKt.toIntOrNull((String)v5)) != null ? v5.intValue() : (var5_11 = 0);
                    if (severity$iv$iv + 1 >= url.size()) continue;
                    var6_12 /* !! */  = StringsKt.trim((CharSequence)((String)url.get(severity$iv$iv + 1))).toString();
                    if (((CharSequence)var6_12 /* !! */ ).length() > 0 && !StringsKt.startsWith$default((String)var6_12 /* !! */ , (String)"#", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)var6_12 /* !! */ , (String)"<", (boolean)false, (int)2, null)) {
                        var6_12 /* !! */  = StringsKt.substringBefore$default((String)var6_12 /* !! */ , (String)"<", null, (int)2, null);
                        var6_12 /* !! */  = HlsPlaylistSupport.INSTANCE.resolveUrl((String)var6_12 /* !! */ , content);
                        this_$iv$iv.add(new HlsVariant((String)var6_12 /* !! */ , var28_13, var5_11));
                    }
                    ++severity$iv$iv;
                }
                variants = this_$iv$iv;
                if (variants.isEmpty()) {
                    return null;
                }
                url = variants;
                severity$iv$iv = url;
                destination$iv$iv = new ArrayList<E>();
                url = $this$filterTo$iv$iv.iterator();
                while (url.hasNext()) {
                    element$iv$iv = url.next();
                    $this$filterTo$iv$iv = (HlsVariant)element$iv$iv;
                    if (!($this$filterTo$iv$iv.getHeight() <= 720)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                url = (List)destination$iv$iv;
                iterator$iv = url.iterator();
                if (!iterator$iv.hasNext()) {
                    v7 = null;
                } else {
                    maxElem$iv = iterator$iv.next();
                    if (!iterator$iv.hasNext()) {
                        v7 = maxElem$iv;
                    } else {
                        var12_18 = (HlsVariant)maxElem$iv;
                        maxValue$iv = var12_18.getBandwidth();
                        do {
                            if (maxValue$iv >= (v$iv = (element$iv$iv = (HlsVariant)(e$iv /* !! */  = iterator$iv.next())).getBandwidth())) continue;
                            maxElem$iv = e$iv /* !! */ ;
                            maxValue$iv = v$iv;
                        } while (iterator$iv.hasNext());
                        v7 = maxElem$iv;
                    }
                }
                if ((v8 = (HlsVariant)v7) == null) {
                    iterator$iv = (var3_4 = (Iterable)var3_4).iterator();
                    if (!iterator$iv.hasNext()) {
                        v9 = null;
                    } else {
                        minElem$iv = iterator$iv.next();
                        if (!iterator$iv.hasNext()) {
                            v9 = minElem$iv;
                        } else {
                            e$iv /* !! */  = (HlsVariant)minElem$iv;
                            minValue$iv = e$iv /* !! */ .getHeight();
                            do {
                                if (minValue$iv <= (v$iv = (iterator$iv = (HlsVariant)(e$iv = iterator$iv.next())).getHeight())) continue;
                                minElem$iv = e$iv;
                                minValue$iv = v$iv;
                            } while (iterator$iv.hasNext());
                            v9 = minElem$iv;
                        }
                    }
                    if ((v8 = (HlsVariant)v9) == null) {
                        return null;
                    }
                }
                selected = v8;
                $this$iv = this.log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                if (var2_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                    "Selected variant: " + selected.getHeight() + "p, " + selected.getBandwidth() / 1000L + "kbps";
                }
                return var1_1.getUrl();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private static List<HlsVariant> parseMasterPlaylist(String content, String baseUrl) {
        void var2_2;
        List variants = new ArrayList();
        List lines2 = StringsKt.lines((CharSequence)content);
        for (int i = 0; i < lines2.size(); ++i) {
            int height;
            String line = ((Object)StringsKt.trim((CharSequence)((String)lines2.get(i)))).toString();
            if (!StringsKt.startsWith$default((String)line, (String)"#EXT-X-STREAM-INF:", (boolean)false, (int)2, null)) continue;
            String attrs = StringsKt.removePrefix((String)line, (CharSequence)"#EXT-X-STREAM-INF:");
            Object object = HlsPlaylistSupport.extractAttribute(attrs, "BANDWIDTH");
            long bandwidth = object != null && (object = StringsKt.toLongOrNull((String)object)) != null ? (Long)object : 0L;
            String string2 = HlsPlaylistSupport.extractAttribute(attrs, "RESOLUTION");
            if (string2 == null) {
                string2 = "";
            }
            attrs = string2;
            String[] stringArray = new String[1];
            String[] stringArray2 = stringArray;
            stringArray[0] = "x";
            Object object2 = (String)CollectionsKt.lastOrNull((List)StringsKt.split$default((CharSequence)string2, (String[])stringArray2, (boolean)false, (int)0, (int)6, null));
            int n = object2 != null && (object2 = StringsKt.toIntOrNull((String)object2)) != null ? (Integer)object2 : (height = 0);
            if (i + 1 >= lines2.size()) continue;
            String variantUrlRaw = ((Object)StringsKt.trim((CharSequence)((String)lines2.get(i + 1)))).toString();
            if (((CharSequence)variantUrlRaw).length() > 0 && !StringsKt.startsWith$default((String)variantUrlRaw, (String)"#", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)variantUrlRaw, (String)"<", (boolean)false, (int)2, null)) {
                variantUrlRaw = StringsKt.substringBefore$default((String)variantUrlRaw, (String)"<", null, (int)2, null);
                String variantUrl = HlsPlaylistSupport.INSTANCE.resolveUrl(variantUrlRaw, baseUrl);
                variants.add(new HlsVariant(variantUrl, bandwidth, height));
            }
            ++i;
        }
        return var2_2;
    }

    /*
     * Unable to fully structure code
     */
    private final Object parseMediaPlaylist(String url, Map<String, String> streamHeaders, Continuation<? super HlsMediaPlaylist> $completion) {
        if (!($completion instanceof parseMediaPlaylist.1)) ** GOTO lbl-1000
        var4_4 = $completion;
        if ((var4_4.label & -2147483648) != 0) {
            var4_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                private /* synthetic */ HlsDownloader this$0;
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
                    return HlsDownloader.access$parseMediaPlaylist(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = url;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable(streamHeaders);
                $continuation.label = 1;
                v0 = this.fetchPlaylist(url, streamHeaders, StreamingResourceKind.QUALITY_PLAYLIST, (Continuation<? super String>)$continuation);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl25
            }
            case 1: {
                (Map)$continuation.L$1;
                url = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                v1 = (String)v0;
                if (v1 == null) {
                    return null;
                }
                content = v1;
                segments = new ArrayList<E>();
                auxiliaries = new ArrayList<E>();
                lines = SequencesKt.toList((Sequence)SequencesKt.map((Sequence)StringsKt.lineSequence((CharSequence)content), (Function1)parseMediaPlaylist.lines.1.INSTANCE));
                for (String line : lines) {
                    if (((CharSequence)line).length() > 0 && !StringsKt.startsWith$default((String)line, (String)"#", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)line, (String)"<", (boolean)false, (int)2, null)) {
                        cleanUrl = StringsKt.substringBefore$default((String)line, (String)"<", null, (int)2, null);
                        if (!(StringsKt.isBlank((CharSequence)cleanUrl) == false)) continue;
                        segments.add(HlsPlaylistSupport.INSTANCE.resolveUrl(cleanUrl, url));
                        continue;
                    }
                    if (!StringsKt.startsWith$default((String)cleanUrl, (String)"#EXT-X-KEY:", (boolean)false, (int)2, null) && !StringsKt.startsWith$default((String)cleanUrl, (String)"#EXT-X-MAP:", (boolean)false, (int)2, null)) continue;
                    if ((cleanUrl = HlsPlaylistSupport.extractAttribute(StringsKt.substringAfter$default((String)cleanUrl, (char)':', null, (int)2, null), "URI")) == null) continue;
                    it = cleanUrl;
                    if ((it = HlsPlaylistSupport.INSTANCE.resolveUrl(it, url)) == null) continue;
                    p0 = it;
                    Boxing.boxBoolean((boolean)auxiliaries.add(p0));
                }
                if (segments.isEmpty()) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Error;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "No segments found in media playlist. Lines: " + lines.size() + ", first 300 chars: " + StringsKt.take((String)var2_2, (int)300);
                    }
                }
                return new HlsMediaPlaylist((String)var1_1, lines, (List<String>)var3_3, CollectionsKt.distinct((Iterable)auxiliaries));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private final Object downloadSegment(String segmentUrl, File targetFile, Map<String, String> streamHeaders, Continuation<? super Long> $completion) {
        if (!($completion instanceof downloadSegment.1)) ** GOTO lbl-1000
        var13_6 = $completion;
        if ((var13_6.label & -2147483648) != 0) {
            var13_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, (Continuation<? super downloadSegment.1>)$completion){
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
                /* synthetic */ Object result;
                private /* synthetic */ HlsDownloader this$0;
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
                    return HlsDownloader.access$downloadSegment(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_10 = this.httpClient;
                urlString$iv = segmentUrl;
                var10_13 = $this$get$iv$iv = $this$get$iv;
                $completion = new HttpRequestBuilder();
                $this$get_u24lambda_u240$iv = $completion;
                HttpRequestKt.url((HttpRequestBuilder)$completion, (String)urlString$iv);
                $this$downloadSegment_u24lambda_u240 = $this$get_u24lambda_u240$iv;
                var9_15 = StreamingRequestPolicy.INSTANCE.downloadHeaders(segmentUrl, StreamingResourceKind.SEGMENT, streamHeaders, StreamingClientProfile.MOBILE);
                for (Map.Entry v0 : var9_15.entrySet()) {
                    $this$get_u24lambda_u240$iv = v0;
                    $this$get_u24lambda_u240$iv = v0;
                    name = (String)v0.getKey();
                    value = (String)$this$get_u24lambda_u240$iv.getValue();
                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$downloadSegment_u24lambda_u240), (String)name, (Object)value);
                }
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$downloadSegment_u24lambda_u240 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)segmentUrl);
                $continuation.L$1 = targetFile;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)streamHeaders);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                if (v1 == var14_9) {
                    return var14_9;
                }
                ** GOTO lbl65
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                streamHeaders = (Map)$continuation.L$2;
                targetFile = (File)$continuation.L$1;
                segmentUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)value);
                v1 = value;
lbl65:
                // 2 sources

                if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)(response = (HttpResponse)v1).getStatus())) {
                    throw new IOException("HTTP " + response.getStatus().getValue() + " al descargar un segmento");
                }
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)segmentUrl);
                $continuation.L$1 = targetFile;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)streamHeaders);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 2;
                v2 = HttpResponseKt.bodyAsChannel((HttpResponse)response, (Continuation)$continuation);
                if (v2 == var14_9) {
                    return var14_9;
                }
                ** GOTO lbl89
            }
            case 2: {
                response = (HttpResponse)$continuation.L$3;
                streamHeaders = (Map)$continuation.L$2;
                targetFile = (File)$continuation.L$1;
                segmentUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)value);
                v2 = value;
lbl89:
                // 2 sources

                channel = (ByteReadChannel)v2;
                totalBytes = new Ref.LongRef();
                buffer = new byte[8192];
                var8_12 = new FileOutputStream(targetFile);
                var9_15 = null;
                try {
                    out = (FileOutputStream)var8_12;
                }
                catch (Throwable v3) {
                    try {
                        var4_4 = v3;
                        var9_15 = v3;
                        throw var4_4;
                    }
                    catch (Throwable var4_5) {
                        CloseableKt.closeFinally((Closeable)var8_12, (Throwable)var9_15);
                        throw var4_5;
                    }
                }
lbl105:
                // 2 sources

                while (JobKt.isActive((CoroutineContext)$continuation.getContext())) {
                    $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)segmentUrl);
                    $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)targetFile);
                    $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)streamHeaders);
                    $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)response);
                    $continuation.L$4 = channel;
                    $continuation.L$5 = totalBytes;
                    $continuation.L$6 = buffer;
                    $continuation.L$7 = var8_12;
                    $continuation.L$8 = out;
                    $continuation.label = 3;
                    v4 = ByteReadChannelOperationsKt.readAvailable$default((ByteReadChannel)channel, (byte[])buffer, (int)0, (int)0, (Continuation)$continuation, (int)6, null);
                    if (v4 == var14_9) {
                        return var14_9;
                    }
                    ** GOTO lbl134
                }
                break;
            }
            case 3: {
                out = (FileOutputStream)$continuation.L$8;
                var9_15 = null;
                var8_12 = (Closeable)$continuation.L$7;
                buffer = (byte[])$continuation.L$6;
                totalBytes = (Ref.LongRef)$continuation.L$5;
                channel = (ByteReadChannel)$continuation.L$4;
                response = (HttpResponse)$continuation.L$3;
                streamHeaders = (Map)$continuation.L$2;
                targetFile = (File)$continuation.L$1;
                segmentUrl = (String)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)value);
                    v4 = value;
lbl134:
                    // 2 sources

                    if ((bytesRead = ((Number)v4).intValue()) <= 0) break;
                    out.write(buffer, 0, bytesRead);
                    totalBytes.element += (long)bytesRead;
                    ** GOTO lbl105
                }
            }
        }
        CloseableKt.closeFinally((Closeable)var8_12, null);
        return Boxing.boxLong((long)totalBytes.element);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object downloadSegmentSafely(String segmentUrl, File targetFile, Map<String, String> streamHeaders, Continuation<? super Long> $completion) {
        if (!($completion instanceof downloadSegmentSafely.1)) ** GOTO lbl-1000
        var6_6 = $completion;
        if ((var6_6.label & -2147483648) != 0) {
            var6_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                private /* synthetic */ HlsDownloader this$0;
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
                    return HlsDownloader.access$downloadSegmentSafely(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                partialFile = new File(targetFile.getParentFile(), targetFile.getName() + ".part");
                partialFile.delete();
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)segmentUrl);
                $continuation.L$1 = targetFile;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_4);
                $continuation.L$3 = partialFile;
                $continuation.label = 1;
                v0 = this.downloadSegment(segmentUrl, partialFile, streamHeaders, (Continuation<? super Long>)$continuation);
                ** if (v0 != var7_9) goto lbl24
lbl23:
                // 1 sources

                return var7_9;
lbl24:
                // 1 sources

                ** GOTO lbl35
            }
            case 1: {
                partialFile = (File)$continuation.L$3;
                (Map)$continuation.L$2;
                targetFile = (File)$continuation.L$1;
                (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl35:
                    // 2 sources

                    if ((bytes = ((Number)v0).longValue()) <= 0L) {
                        throw new IOException("El segmento descargado est\u00e1 vac\u00edo");
                    }
                    if (targetFile.exists()) {
                        targetFile.delete();
                    }
                    if (!partialFile.renameTo(targetFile)) {
                        FilesKt.copyTo$default((File)partialFile, (File)var2_3, (boolean)true, (int)0, (int)4, null);
                        partialFile.delete();
                    }
                }
                catch (Exception error) {
                    partialFile.delete();
                    throw var1_2;
                }
                return Boxing.boxLong((long)var6_7);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final void reconcileExistingSegments(String downloadId, List<String> segments) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv;
        String p0;
        Object $this$mapTo$iv$iv2;
        Object $this$mapTo$iv$iv3;
        Object object;
        Collection<Object> destination$iv$iv;
        Object object2;
        File indexFile = DesktopAppDirs.INSTANCE.segmentIndexFile(downloadId);
        File[] fileArray = DesktopAppDirs.INSTANCE.downloadDir(downloadId).listFiles();
        if (fileArray != null) {
            Iterator $this$filterTo$iv$iv;
            object2 = fileArray;
            File[] fileArray2 = fileArray;
            destination$iv$iv = new ArrayList();
            for (String element$iv$iv : $this$filterTo$iv$iv) {
                void var13_22 = element$iv$iv;
                String string2 = ((File)((Object)element$iv$iv)).getName();
                Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getName(...)");
                if (!StringsKt.endsWith$default((String)string2, (String)".part", (boolean)false, (int)2, null)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            object2 = (List)destination$iv$iv;
            $this$filterTo$iv$iv = object2.iterator();
            while ($this$filterTo$iv$iv.hasNext()) {
                destination$iv$iv = $this$filterTo$iv$iv.next();
                object = (File)((Object)destination$iv$iv);
                ((File)object).delete();
            }
        }
        Iterable $this$map$iv2 = segments;
        object = $this$map$iv2;
        Collection<Object> destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
        $this$mapTo$iv$iv3 = $this$mapTo$iv$iv3.iterator();
        while ($this$mapTo$iv$iv3.hasNext()) {
            void p02;
            Object item$iv$iv = $this$mapTo$iv$iv3.next();
            String string3 = (String)item$iv$iv;
            object2 = destination$iv$iv2;
            object2.add(HlsResumePolicyKt.stableHlsSegmentKey((String)p02));
        }
        List currentKeys = (List)destination$iv$iv2;
        Collection<Object> $this$map$iv3 = (Collection<Object>)segments;
        destination$iv$iv2 = $this$map$iv3;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv3, (int)10));
        Iterator item$iv$iv = $this$mapTo$iv$iv2.iterator();
        while (item$iv$iv.hasNext()) {
            String element$iv$iv;
            Object item$iv$iv2 = item$iv$iv.next();
            element$iv$iv = (String)item$iv$iv2;
            $this$map$iv3 = destination$iv$iv;
            $this$map$iv3.add(HlsResumePolicyKt.stableHlsResourceIdentity(p0));
        }
        List currentIdentities = (List)destination$iv$iv;
        $this$mapTo$iv$iv3 = this;
        try {
            HlsDownloader cfr_ignored_0 = (HlsDownloader)$this$mapTo$iv$iv3;
            $this$mapTo$iv$iv2 = Result.constructor-impl((Object)(indexFile.exists() ? FilesKt.readLines$default((File)indexFile, null, (int)1, null) : CollectionsKt.emptyList()));
        }
        catch (Throwable destination$iv$iv22) {
            $this$mapTo$iv$iv2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)destination$iv$iv22));
        }
        $this$mapTo$iv$iv3 = $this$mapTo$iv$iv2;
        $this$mapTo$iv$iv2 = CollectionsKt.emptyList();
        List previousIdentities = (List)(Result.isFailure-impl((Object)$this$mapTo$iv$iv3) ? $this$mapTo$iv$iv2 : $this$mapTo$iv$iv3);
        Object $this$forEachIndexed$iv = currentKeys;
        int index$iv = 0;
        $this$forEachIndexed$iv = $this$forEachIndexed$iv.iterator();
        while ($this$forEachIndexed$iv.hasNext()) {
            File legacyFile;
            void currentKey;
            int item$iv$iv2;
            Object item$iv22 = $this$forEachIndexed$iv.next();
            if ((item$iv$iv2 = index$iv++) < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            p0 = (String)item$iv22;
            int index = item$iv$iv2;
            File target = DesktopAppDirs.INSTANCE.segmentFile(downloadId, (String)currentKey);
            if (!((Collection)previousIdentities).isEmpty() && !Intrinsics.areEqual((Object)CollectionsKt.getOrNull((List)previousIdentities, (int)index), currentIdentities.get(index))) {
                target.delete();
            }
            if (!(legacyFile = DesktopAppDirs.INSTANCE.segmentFile(downloadId, index)).exists()) continue;
            boolean item$iv22 = previousIdentities.isEmpty() || Intrinsics.areEqual((Object)CollectionsKt.getOrNull((List)previousIdentities, (int)index), currentIdentities.get(index));
            if (item$iv22) {
                if (!target.exists()) {
                    if (legacyFile.renameTo(target)) continue;
                    FilesKt.copyTo$default((File)legacyFile, (File)target, (boolean)true, (int)0, (int)4, null);
                    legacyFile.delete();
                    continue;
                }
                legacyFile.delete();
                continue;
            }
            legacyFile.delete();
        }
        File segmentsDir = DesktopAppDirs.INSTANCE.segmentsDir(downloadId);
        Iterable item$iv22 = $this$map$iv = (Iterable)currentKeys;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        for (Object item$iv$iv3 : $this$mapTo$iv$iv) {
            void var2_2;
            item$iv$iv3 = (String)item$iv$iv3;
            object2 = destination$iv$iv3;
            File file = DesktopAppDirs.INSTANCE.segmentFile(downloadId, (String)var2_2).getAbsoluteFile();
            Intrinsics.checkNotNullExpressionValue((Object)file, (String)"getAbsoluteFile(...)");
            object2.add(FilesKt.normalize((File)file).getPath());
        }
        Set currentFiles = CollectionsKt.toSet((Iterable)((List)destination$iv$iv3));
        $this$map$iv = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkTopDown((File)segmentsDir)), HlsDownloader::reconcileExistingSegments$lambda$4);
        for (Object e : $this$map$iv) {
            File file = (File)e;
            File file2 = file.getAbsoluteFile();
            Intrinsics.checkNotNullExpressionValue((Object)file2, (String)"getAbsoluteFile(...)");
            if (currentFiles.contains(FilesKt.normalize((File)file2).getPath())) continue;
            file.delete();
        }
        $this$map$iv = SequencesKt.filter((Sequence)((Sequence)FilesKt.walkBottomUp((File)segmentsDir)), arg_0 -> HlsDownloader.reconcileExistingSegments$lambda$6(segmentsDir, arg_0));
        for (Object e : $this$map$iv) {
            File file = (File)e;
            file.delete();
        }
        File temporary = new File(indexFile.getParentFile(), indexFile.getName() + ".tmp");
        FilesKt.writeText$default((File)temporary, (String)CollectionsKt.joinToString$default((Iterable)currentIdentities, (CharSequence)"\n", null, null, (int)0, null, null, (int)62, null), null, (int)2, null);
        if (indexFile.exists()) {
            indexFile.delete();
        }
        if (!temporary.renameTo(indexFile)) {
            void var3_3;
            FilesKt.copyTo$default((File)temporary, (File)var3_3, (boolean)true, (int)0, (int)4, null);
            temporary.delete();
        }
    }

    /*
     * WARNING - void declaration
     */
    private final File writeLocalPlaylist(String downloadId, HlsMediaPlaylist playlist2) {
        void var2_2;
        void var1_1;
        void var3_3;
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        File localPlaylist = DesktopAppDirs.INSTANCE.playlistFile(downloadId);
        List<String> rewritten = HlsPlaylistSupport.rewriteLocalPlaylist(playlist2.getOriginalLines(), playlist2.getSourceUrl(), (Function1<? super String, String>)((Function1)arg_0 -> HlsDownloader.writeLocalPlaylist$lambda$0(this, downloadId, arg_0)));
        File temporary = new File((File)var3_3, localPlaylist.getName() + ".part");
        FilesKt.writeText$default((File)temporary, (String)CollectionsKt.joinToString$default((Iterable)((Iterable)var1_1), (CharSequence)"\n", null, (CharSequence)"\n", (int)0, null, null, (int)58, null), null, (int)2, null);
        HlsDownloader.atomicMove((File)var2_2, localPlaylist);
        return localPlaylist;
    }

    /*
     * WARNING - void declaration
     */
    private static String localResourcePath(String downloadId, String resourceUrl) {
        void var2_2;
        void var1_1;
        String string2;
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        return FilesKt.getInvariantSeparatorsPath((File)FilesKt.relativeTo((File)DesktopAppDirs.INSTANCE.segmentFile(string2, HlsResumePolicyKt.stableHlsSegmentKey((String)var1_1)), (File)var2_2));
    }

    /*
     * WARNING - void declaration
     */
    private final File remuxAndValidate(String downloadId, File source) {
        void var1_1;
        void var3_3;
        void var2_2;
        Object[] objectArray;
        DesktopNativeRuntime.Payload payload = DesktopNativeRuntime.INSTANCE.requirePayload();
        File mp4File = DesktopAppDirs.INSTANCE.mp4File(downloadId);
        if (mp4File.exists() && this.validateMp4(payload, mp4File).isValid()) {
            return mp4File;
        }
        if (mp4File.exists()) {
            mp4File.delete();
        }
        File partialMp4 = new File(mp4File.getParentFile(), "episode.part.mp4");
        partialMp4.delete();
        Object[] objectArray2 = new String[5];
        Object object = objectArray2;
        objectArray2[0] = payload.getFfmpeg().getAbsolutePath();
        object[1] = "-nostdin";
        object[2] = "-hide_banner";
        object[3] = "-loglevel";
        object[4] = "error";
        List command = CollectionsKt.mutableListOf((Object[])object);
        if (StringsKt.equals((String)FilesKt.getExtension((File)source), (String)"m3u8", (boolean)true)) {
            object = command;
            Object[] objectArray3 = new String[4];
            objectArray = objectArray3;
            objectArray3[0] = "-protocol_whitelist";
            objectArray[1] = "file,crypto,data";
            objectArray[2] = "-allowed_extensions";
            objectArray[3] = "ALL";
            CollectionsKt.addAll((Collection)object, (Iterable)CollectionsKt.listOf((Object[])objectArray));
        }
        object = command;
        String[] stringArray = new String[12];
        objectArray = stringArray;
        stringArray[0] = "-i";
        objectArray[1] = var2_2.getAbsolutePath();
        objectArray[2] = "-map";
        objectArray[3] = "0:v:0";
        objectArray[4] = "-map";
        objectArray[5] = "0:a?";
        objectArray[6] = "-c";
        objectArray[7] = "copy";
        objectArray[8] = "-movflags";
        objectArray[9] = "+faststart";
        objectArray[10] = "-y";
        objectArray[11] = partialMp4.getAbsolutePath();
        CollectionsKt.addAll((Collection)object, (Iterable)CollectionsKt.listOf((Object[])objectArray));
        NativeProcessResult remux = HlsDownloader.runNativeProcess(payload, command);
        if (remux.getExitCode() != 0 || !partialMp4.isFile() || partialMp4.length() <= 0L) {
            partialMp4.delete();
            throw new IOException("No se pudo finalizar el MP4: " + remux.userFacingError());
        }
        MediaValidation validation = this.validateMp4((DesktopNativeRuntime.Payload)var3_3, partialMp4);
        if (!validation.isValid()) {
            partialMp4.delete();
            throw new IOException("El MP4 generado no pas\u00f3 la validaci\u00f3n: " + validation.getReason());
        }
        HlsDownloader.atomicMove(partialMp4, mp4File);
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    public final Object migrateLegacyTs-gIAlu-s(String downloadId, File legacyTs) {
        Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
        Intrinsics.checkNotNullParameter((Object)legacyTs, (String)"legacyTs");
        Object object = this;
        try {
            void var1_1;
            HlsDownloader $this$migrateLegacyTs_gIAlu_s_u24lambda_u240 = object;
            if (!(legacyTs.isFile() && legacyTs.length() > 0L)) {
                downloadId = "El archivo TS antiguo no existe o est\u00e1 vac\u00edo";
                throw new IllegalArgumentException(downloadId.toString());
            }
            File mp4 = super.remuxAndValidate(downloadId, legacyTs);
            if (mp4.isFile() && mp4.length() > 0L) {
                void var2_3;
                var2_3.delete();
            }
            object = Result.constructor-impl((Object)var1_1);
        }
        catch (Throwable throwable) {
            object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)throwable));
        }
        return object;
    }

    /*
     * WARNING - void declaration
     */
    private final MediaValidation validateMp4(DesktopNativeRuntime.Payload payload, File file) {
        void var2_2;
        void var1_1;
        Object v1;
        block6: {
            if (!((File)file).isFile() || ((File)file).length() <= 0L) {
                return new MediaValidation(false, "archivo vac\u00edo");
            }
            Object[] objectArray = new String[8];
            Object object = objectArray;
            objectArray[0] = payload.getFfprobe().getAbsolutePath();
            object[1] = "-v";
            object[2] = "error";
            object[3] = "-show_entries";
            object[4] = "format=duration:stream=codec_type";
            object[5] = "-of";
            object[6] = "default=noprint_wrappers=1";
            object[7] = ((File)file).getAbsolutePath();
            NativeProcessResult probe = HlsDownloader.runNativeProcess(payload, CollectionsKt.listOf((Object[])object));
            if (probe.getExitCode() != 0) {
                return new MediaValidation(false, probe.userFacingError());
            }
            file = StringsKt.lineSequence((CharSequence)probe.getOutput());
            file = file.iterator();
            while (file.hasNext()) {
                void var3_5;
                Object element$iv = file.next();
                object = (String)element$iv;
                if (!StringsKt.startsWith$default((String)object, (String)"duration=", (boolean)false, (int)2, null)) continue;
                v1 = var3_5;
                break block6;
            }
            v1 = null;
        }
        file = v1;
        double duration = file != null && (file = StringsKt.substringAfter$default((String)file, (char)'=', null, (int)2, null)) != null && (file = StringsKt.toDoubleOrNull((String)file)) != null ? (Double)file : 0.0;
        Set streamTypes = SequencesKt.toSet((Sequence)SequencesKt.map((Sequence)SequencesKt.filter((Sequence)StringsKt.lineSequence((CharSequence)var1_1.getOutput()), HlsDownloader::validateMp4$lambda$1), HlsDownloader::validateMp4$lambda$2));
        if (duration <= 0.0) {
            return new MediaValidation(false, "duraci\u00f3n inv\u00e1lida");
        }
        if (!streamTypes.contains("video")) {
            return new MediaValidation(false, "no contiene video");
        }
        if (!var2_2.contains("audio")) {
            return new MediaValidation(false, "no contiene audio");
        }
        return new MediaValidation(true, "ok");
    }

    /*
     * WARNING - void declaration
     */
    private static NativeProcessResult runNativeProcess(DesktopNativeRuntime.Payload payload, List<String> command) {
        void var1_1;
        Process process;
        void var2_2;
        ProcessBuilder processBuilder = new ProcessBuilder(command).redirectErrorStream(true);
        Map<String, String> map2 = processBuilder.environment();
        Intrinsics.checkNotNullExpressionValue(map2, (String)"environment(...)");
        payload.configureProcessEnvironment(map2);
        Process process2 = processBuilder.start();
        ByteArrayOutputStream outputBuffer = new ByteArrayOutputStream();
        Thread outputReader = ThreadsKt.thread$default((boolean)true, (boolean)true, null, (String)"kawaii-native-process-output", (int)0, () -> HlsDownloader.runNativeProcess$lambda$0(process2, outputBuffer), (int)20, null);
        if (!process2.waitFor(10L, TimeUnit.MINUTES)) {
            process2.destroyForcibly();
            outputReader.join(5000L);
            throw new IOException("La herramienta multimedia excedi\u00f3 el tiempo m\u00e1ximo");
        }
        var2_2.join(5000L);
        String output = outputBuffer.toString(Charsets.UTF_8);
        int n = process.exitValue();
        Intrinsics.checkNotNull((Object)output);
        return new NativeProcessResult(n, (String)var1_1);
    }

    private static void cleanupSuccessfulDownload(String downloadId, File keep) {
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        Object object = (Sequence)FilesKt.walkBottomUp((File)downloadDir);
        object = object.iterator();
        while (object.hasNext()) {
            Object e = object.next();
            File candidate2 = (File)e;
            if (Intrinsics.areEqual((Object)candidate2, (Object)downloadDir) || Intrinsics.areEqual((Object)candidate2.getAbsoluteFile(), (Object)keep.getAbsoluteFile())) continue;
            if (candidate2.isDirectory()) {
                File[] fileArray = candidate2.listFiles();
                if (!(fileArray == null || fileArray.length == 0)) continue;
                candidate2.delete();
                continue;
            }
            ((File)e).delete();
        }
    }

    /*
     * WARNING - void declaration
     */
    private static void atomicMove(File source, File target) {
        File file = target.getParentFile();
        if (file != null) {
            file.mkdirs();
        }
        try {
            CopyOption[] copyOptionArray = new CopyOption[2];
            CopyOption[] copyOptionArray2 = copyOptionArray;
            copyOptionArray[0] = StandardCopyOption.ATOMIC_MOVE;
            copyOptionArray2[1] = StandardCopyOption.REPLACE_EXISTING;
            Files.move(source.toPath(), target.toPath(), copyOptionArray2);
            return;
        }
        catch (AtomicMoveNotSupportedException atomicMoveNotSupportedException) {
            void var1_1;
            CopyOption[] copyOptionArray;
            Path path = copyOptionArray.toPath();
            CopyOption[] copyOptionArray3 = new CopyOption[1];
            copyOptionArray = copyOptionArray3;
            copyOptionArray3[0] = StandardCopyOption.REPLACE_EXISTING;
            Files.move(path, var1_1.toPath(), copyOptionArray);
            return;
        }
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final Object fetchPlaylist(String url, Map<String, String> streamHeaders, StreamingResourceKind kind, Continuation<? super String> $completion) {
        if (!($completion instanceof fetchPlaylist.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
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
                /* synthetic */ Object result;
                private /* synthetic */ HlsDownloader this$0;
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
                    return HlsDownloader.access$fetchPlaylist(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = this.httpClient;
                urlString$iv = url;
                var7_10 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var8_12 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var8_12, (String)urlString$iv);
                $this$fetchPlaylist_u24lambda_u240 = $this$get_u24lambda_u240$iv;
                var10_15 = StreamingRequestPolicy.INSTANCE.downloadHeaders(url, kind, streamHeaders, StreamingClientProfile.MOBILE);
                for (Map.Entry v0 : var10_15.entrySet()) {
                    var11_16 = v0;
                    var11_16 = v0;
                    name = (String)v0.getKey();
                    value = (String)var11_16.getValue();
                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$fetchPlaylist_u24lambda_u240), (String)name, (Object)value);
                }
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$fetchPlaylist_u24lambda_u240 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = url;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)streamHeaders);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)kind);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                ** if (v1 != var14_6) goto lbl44
lbl43:
                // 1 sources

                return var14_6;
lbl44:
                // 1 sources

                ** GOTO lbl66
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                kind = (StreamingResourceKind)$continuation.L$2;
                streamHeaders = (Map)$continuation.L$1;
                url = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)urlString$iv);
                v1 = urlString$iv;
lbl66:
                // 2 sources

                if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)(response /* !! */  = (HttpResponse)v1).getStatus())) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    streamHeaders = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (var2_2.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Playlist rejected with HTTP " + response /* !! */ .getStatus().getValue();
                    }
                    return null;
                }
                $continuation.L$0 = url;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)response /* !! */ );
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 2;
                v2 /* !! */  = HttpResponseKt.bodyAsText$default((HttpResponse)response /* !! */ , null, (Continuation)$continuation, (int)1, null);
                ** if (v2 /* !! */  != var14_6) goto lbl90
lbl89:
                // 1 sources

                return var14_6;
lbl90:
                // 1 sources

                ** GOTO lbl102
            }
            case 2: {
                (HttpResponse)$continuation.L$3;
                (StreamingResourceKind)$continuation.L$2;
                (Map)$continuation.L$1;
                url = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)response /* !! */ );
                    v2 /* !! */  = response /* !! */ ;
lbl102:
                    // 2 sources

                    response /* !! */  = (String)v2 /* !! */ ;
                }
                catch (Exception e) {
                    response /* !! */  = this.log;
                    (Throwable)e;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Error;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "Failed to fetch playlist: " + StringsKt.take((String)var1_1, (int)80);
                    }
                    var4_4 = null;
                }
                return var4_4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static /* synthetic */ Object fetchPlaylist$default$3de6c8af(HlsDownloader hlsDownloader, String string2, Map map2, StreamingResourceKind streamingResourceKind, Continuation continuation, int n) {
        if ((n & 2) != 0) {
            map2 = MapsKt.emptyMap();
        }
        return hlsDownloader.fetchPlaylist(string2, map2, streamingResourceKind, (Continuation<? super String>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    public static int countDownloadedSegments(String downloadId) {
        block8: {
            block7: {
                Intrinsics.checkNotNullParameter((Object)downloadId, (String)"downloadId");
                dir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
                if (!dir.exists()) {
                    return 0;
                }
                $this$count$iv = (Sequence)FilesKt.walkTopDown((File)DesktopAppDirs.INSTANCE.segmentsDir(downloadId));
                count$iv = 0;
                $this$count$iv = $this$count$iv.iterator();
                while ($this$count$iv.hasNext()) {
                    var3_6 = $this$count$iv.next();
                    it = (File)var3_6;
                    if (!it.isFile()) ** GOTO lbl-1000
                    v0 = it.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"getName(...)");
                    if (!StringsKt.endsWith$default((String)v0, (String)".part", (boolean)false, (int)2, null) && it.length() > 0L) {
                        v1 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v1 = false;
                    }
                    if (!v1 || ++count$iv >= 0) continue;
                    CollectionsKt.throwCountOverflow();
                }
                v2 = var1_2.listFiles();
                if (v2 == null) break block7;
                $this$count$iv = v2;
                count$iv = 0;
                var4_8 = ((Object)$this$count$iv).length;
                for (var1_3 = 0; var1_3 < var4_8; ++var1_3) {
                    it = var5_9 = $this$count$iv[var1_3];
                    v3 = var5_9.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getName(...)");
                    if (!StringsKt.startsWith$default((String)v3, (String)"seg_", (boolean)false, (int)2, null)) ** GOTO lbl-1000
                    v4 = it.getName();
                    Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getName(...)");
                    if (StringsKt.endsWith$default((String)v4, (String)".ts", (boolean)false, (int)2, null) && it.length() > 0L) {
                        v5 = true;
                    } else lbl-1000:
                    // 2 sources

                    {
                        v5 = false;
                    }
                    if (!v5) continue;
                    ++count$iv;
                }
                v6 = var3_7;
                break block8;
            }
            v6 = false;
        }
        legacySegments = v6;
        return (int)(var0_1 + var2_5);
    }

    private static final Unit download$lambda$0(int n, int n2, long l) {
        return Unit.INSTANCE;
    }

    private static final boolean reconcileExistingSegments$lambda$4(File it) {
        File file;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return file.isFile();
    }

    /*
     * WARNING - void declaration
     */
    private static final boolean reconcileExistingSegments$lambda$6(File $segmentsDir, File it) {
        File file;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        if (it.isDirectory() && !Intrinsics.areEqual((Object)it, (Object)file)) {
            void var1_1;
            File[] fileArray = var1_1.listFiles();
            boolean bl = fileArray != null ? fileArray.length == 0 : false;
            if (bl) {
                return true;
            }
        }
        return false;
    }

    /*
     * WARNING - void declaration
     */
    private static final String writeLocalPlaylist$lambda$0(HlsDownloader this$0, String $downloadId, String resourceUrl) {
        File file;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)resourceUrl, (String)"resourceUrl");
        void v0 = var1_1;
        var1_1 = file;
        HlsDownloader hlsDownloader = v0;
        file = DesktopAppDirs.INSTANCE.downloadDir((String)((Object)hlsDownloader));
        return FilesKt.getInvariantSeparatorsPath((File)FilesKt.relativeTo((File)DesktopAppDirs.INSTANCE.segmentFile((String)((Object)hlsDownloader), HlsResumePolicyKt.stableHlsSegmentKey((String)var1_1)), (File)file));
    }

    private static final boolean validateMp4$lambda$1(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.startsWith$default((String)string2, (String)"codec_type=", (boolean)false, (int)2, null);
    }

    private static final String validateMp4$lambda$2(String it) {
        String string2;
        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
        return StringsKt.substringAfter$default((String)string2, (char)'=', null, (int)2, null);
    }

    /*
     * WARNING - void declaration
     */
    private static final Unit runNativeProcess$lambda$0(Process $process, ByteArrayOutputStream $outputBuffer) {
        Throwable throwable;
        Closeable closeable = $process.getInputStream();
        Throwable throwable2 = null;
        try {
            void var3_4;
            InputStream input = (InputStream)closeable;
            Intrinsics.checkNotNull((Object)input);
            ByteStreamsKt.copyTo$default((InputStream)var3_4, (OutputStream)((OutputStream)((Object)throwable)), (int)0, (int)2, null);
        }
        catch (Throwable throwable3) {
            try {
                throwable = throwable3;
                throwable2 = throwable3;
                throw throwable;
            }
            catch (Throwable throwable4) {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable2);
                throw throwable4;
            }
        }
        CloseableKt.closeFinally((Closeable)closeable, null);
        return Unit.INSTANCE;
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$resolveMediaPlaylist(HlsDownloader $this, String url, Map streamHeaders, Continuation $completion) {
        void var3_3;
        return $this.resolveMediaPlaylist(null, null, (Continuation<? super String>)var3_3);
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$parseMediaPlaylist(HlsDownloader $this, String url, Map streamHeaders, Continuation $completion) {
        void var3_3;
        return $this.parseMediaPlaylist(null, null, (Continuation<? super HlsMediaPlaylist>)var3_3);
    }

    public static final /* synthetic */ Object access$downloadSegment(HlsDownloader $this, String segmentUrl, File targetFile, Map streamHeaders, Continuation $completion) {
        return $this.downloadSegment(null, null, null, (Continuation<? super Long>)$completion);
    }

    public static final /* synthetic */ Object access$downloadSegmentSafely(HlsDownloader $this, String segmentUrl, File targetFile, Map streamHeaders, Continuation $completion) {
        return $this.downloadSegmentSafely(null, null, null, (Continuation<? super Long>)$completion);
    }

    public static final /* synthetic */ Object access$fetchPlaylist(HlsDownloader $this, String url, Map streamHeaders, StreamingResourceKind kind, Continuation $completion) {
        return $this.fetchPlaylist(null, null, null, (Continuation<? super String>)$completion);
    }

    static {
        new Companion(0);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$Companion;", "", "<init>", "()V", "MAX_VIDEO_HEIGHT", "", "BUFFER_SIZE", "NATIVE_PROCESS_TIMEOUT_MINUTES", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005\u00a8\u0006\u0006\u00c0\u0006\u0003"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Error;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Success;", "KawaiiAnimesKMP:composeApp"})
    public static sealed interface DownloadResult {

        @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH\u00d6\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fH\u00d6\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Error;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
        @StabilityInferred(parameters=1)
        public static final class Error
        implements DownloadResult {
            private final String message;
            @JvmField
            private static int $stable;

            /*
             * WARNING - void declaration
             */
            public Error(String message) {
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                this.message = var1_1;
            }

            public final String getMessage() {
                return this.message;
            }

            private String component1() {
                return this.message;
            }

            private static Error copy(String message) {
                String string2;
                Intrinsics.checkNotNullParameter((Object)message, (String)"message");
                return new Error(string2);
            }

            private static /* synthetic */ Error copy$default$21f7651a(Error object, String string2, int n) {
                if ((n & 1) != 0) {
                    string2 = ((Error)object).message;
                }
                object = string2;
                Intrinsics.checkNotNullParameter((Object)object, (String)"message");
                return new Error((String)object);
            }

            public final String toString() {
                return "Error(message=" + this.message + ")";
            }

            public final int hashCode() {
                return this.message.hashCode();
            }

            public final boolean equals(Object other) {
                Error error;
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Error)) {
                    return false;
                }
                error = error;
                return Intrinsics.areEqual((Object)this.message, (Object)error.message);
            }
        }

        @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Success;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "localPlaylistPath", "", "totalBytes", "", "<init>", "(Ljava/lang/String;J)V", "getLocalPlaylistPath", "()Ljava/lang/String;", "getTotalBytes", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
        @StabilityInferred(parameters=1)
        public static final class Success
        implements DownloadResult {
            private final String localPlaylistPath;
            private final long totalBytes;
            @JvmField
            private static int $stable;

            /*
             * WARNING - void declaration
             */
            public Success(String localPlaylistPath, long totalBytes) {
                void var2_2;
                void var1_1;
                Intrinsics.checkNotNullParameter((Object)localPlaylistPath, (String)"localPlaylistPath");
                this.localPlaylistPath = var1_1;
                this.totalBytes = var2_2;
            }

            public final String getLocalPlaylistPath() {
                return this.localPlaylistPath;
            }

            public final long getTotalBytes() {
                return this.totalBytes;
            }

            private String component1() {
                return this.localPlaylistPath;
            }

            private long component2() {
                return this.totalBytes;
            }

            /*
             * WARNING - void declaration
             */
            private static Success copy(String localPlaylistPath, long totalBytes) {
                void var1_1;
                String string2;
                Intrinsics.checkNotNullParameter((Object)localPlaylistPath, (String)"localPlaylistPath");
                return new Success(string2, (long)var1_1);
            }

            private static /* synthetic */ Success copy$default$39d860d8(Success object, String string2, long l, int n) {
                if ((n & 1) != 0) {
                    string2 = ((Success)object).localPlaylistPath;
                }
                if ((n & 2) != 0) {
                    l = ((Success)object).totalBytes;
                }
                long l2 = l;
                object = string2;
                Intrinsics.checkNotNullParameter((Object)object, (String)"localPlaylistPath");
                return new Success((String)object, l2);
            }

            public final String toString() {
                return "Success(localPlaylistPath=" + this.localPlaylistPath + ", totalBytes=" + this.totalBytes + ")";
            }

            public final int hashCode() {
                int n = this.localPlaylistPath.hashCode();
                n = n * 31 + Long.hashCode(this.totalBytes);
                return n;
            }

            public final boolean equals(Object other) {
                Success success;
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                success = success;
                if (!Intrinsics.areEqual((Object)this.localPlaylistPath, (Object)success.localPlaylistPath)) {
                    return false;
                }
                return this.totalBytes == success.totalBytes;
            }
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsMediaPlaylist;", "", "sourceUrl", "", "originalLines", "", "segmentUrls", "auxiliaryUrls", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSourceUrl", "()Ljava/lang/String;", "getOriginalLines", "()Ljava/util/List;", "getSegmentUrls", "getAuxiliaryUrls", "allResourceUrls", "getAllResourceUrls", "segmentProgress", "", "resourceUrl", "(Ljava/lang/String;)Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class HlsMediaPlaylist {
        private final String sourceUrl;
        private final List<String> originalLines;
        private final List<String> segmentUrls;
        private final List<String> auxiliaryUrls;
        private final List<String> allResourceUrls;

        /*
         * WARNING - void declaration
         */
        public HlsMediaPlaylist(String sourceUrl, List<String> originalLines, List<String> segmentUrls, List<String> auxiliaryUrls) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)sourceUrl, (String)"sourceUrl");
            Intrinsics.checkNotNullParameter(originalLines, (String)"originalLines");
            Intrinsics.checkNotNullParameter(segmentUrls, (String)"segmentUrls");
            Intrinsics.checkNotNullParameter(auxiliaryUrls, (String)"auxiliaryUrls");
            this.sourceUrl = var1_1;
            this.originalLines = var2_2;
            this.segmentUrls = var3_3;
            this.auxiliaryUrls = auxiliaryUrls;
            this.allResourceUrls = CollectionsKt.distinct((Iterable)CollectionsKt.plus((Collection)this.auxiliaryUrls, (Iterable)this.segmentUrls));
        }

        public final String getSourceUrl() {
            return this.sourceUrl;
        }

        public final List<String> getOriginalLines() {
            return this.originalLines;
        }

        public final List<String> getSegmentUrls() {
            return this.segmentUrls;
        }

        private List<String> getAuxiliaryUrls() {
            return this.auxiliaryUrls;
        }

        public final List<String> getAllResourceUrls() {
            return this.allResourceUrls;
        }

        /*
         * WARNING - void declaration
         */
        public final Integer segmentProgress(String resourceUrl) {
            Intrinsics.checkNotNullParameter((Object)resourceUrl, (String)"resourceUrl");
            int index = this.segmentUrls.indexOf(resourceUrl);
            if (index >= 0) {
                void var1_2;
                return (int)(var1_2 + true);
            }
            return null;
        }

        private String component1() {
            return this.sourceUrl;
        }

        private List<String> component2() {
            return this.originalLines;
        }

        private List<String> component3() {
            return this.segmentUrls;
        }

        private List<String> component4() {
            return this.auxiliaryUrls;
        }

        /*
         * WARNING - void declaration
         */
        private static HlsMediaPlaylist copy(String sourceUrl, List<String> originalLines, List<String> segmentUrls, List<String> auxiliaryUrls) {
            void var3_3;
            void var2_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)sourceUrl, (String)"sourceUrl");
            Intrinsics.checkNotNullParameter(originalLines, (String)"originalLines");
            Intrinsics.checkNotNullParameter(segmentUrls, (String)"segmentUrls");
            Intrinsics.checkNotNullParameter(auxiliaryUrls, (String)"auxiliaryUrls");
            return new HlsMediaPlaylist(string2, (List<String>)var1_1, (List<String>)var2_2, (List<String>)var3_3);
        }

        private static /* synthetic */ HlsMediaPlaylist copy$default$57e6d27(HlsMediaPlaylist object, String object2, List list, List list2, List list3, int n) {
            if ((n & 1) != 0) {
                object2 = ((HlsMediaPlaylist)object).sourceUrl;
            }
            if ((n & 2) != 0) {
                list = ((HlsMediaPlaylist)object).originalLines;
            }
            if ((n & 4) != 0) {
                list2 = ((HlsMediaPlaylist)object).segmentUrls;
            }
            if ((n & 8) != 0) {
                list3 = ((HlsMediaPlaylist)object).auxiliaryUrls;
            }
            String string2 = object2;
            List<String> list4 = list;
            List<String> list5 = list2;
            list2 = list3;
            list = list5;
            object2 = list4;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)string2, (String)"sourceUrl");
            Intrinsics.checkNotNullParameter((Object)object2, (String)"originalLines");
            Intrinsics.checkNotNullParameter(list, (String)"segmentUrls");
            Intrinsics.checkNotNullParameter(list2, (String)"auxiliaryUrls");
            return new HlsMediaPlaylist((String)object, (List<String>)object2, list, list2);
        }

        public final String toString() {
            return "HlsMediaPlaylist(sourceUrl=" + this.sourceUrl + ", originalLines=" + this.originalLines + ", segmentUrls=" + this.segmentUrls + ", auxiliaryUrls=" + this.auxiliaryUrls + ")";
        }

        public final int hashCode() {
            int n = this.sourceUrl.hashCode();
            n = n * 31 + ((Object)this.originalLines).hashCode();
            n = n * 31 + ((Object)this.segmentUrls).hashCode();
            n = n * 31 + ((Object)this.auxiliaryUrls).hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            HlsMediaPlaylist hlsMediaPlaylist;
            if (this == other) {
                return true;
            }
            if (!(other instanceof HlsMediaPlaylist)) {
                return false;
            }
            hlsMediaPlaylist = hlsMediaPlaylist;
            if (!Intrinsics.areEqual((Object)this.sourceUrl, (Object)hlsMediaPlaylist.sourceUrl)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.originalLines, hlsMediaPlaylist.originalLines)) {
                return false;
            }
            if (!Intrinsics.areEqual(this.segmentUrls, hlsMediaPlaylist.segmentUrls)) {
                return false;
            }
            return Intrinsics.areEqual(this.auxiliaryUrls, hlsMediaPlaylist.auxiliaryUrls);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsVariant;", "", "url", "", "bandwidth", "", "height", "", "<init>", "(Ljava/lang/String;JI)V", "getUrl", "()Ljava/lang/String;", "getBandwidth", "()J", "getHeight", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class HlsVariant {
        private final String url;
        private final long bandwidth;
        private final int height;

        /*
         * WARNING - void declaration
         */
        public HlsVariant(String url, long bandwidth, int height) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            this.url = var1_1;
            this.bandwidth = var2_2;
            this.height = height;
        }

        public final String getUrl() {
            return this.url;
        }

        public final long getBandwidth() {
            return this.bandwidth;
        }

        public final int getHeight() {
            return this.height;
        }

        private String component1() {
            return this.url;
        }

        private long component2() {
            return this.bandwidth;
        }

        private int component3() {
            return this.height;
        }

        /*
         * WARNING - void declaration
         */
        private static HlsVariant copy(String url, long bandwidth, int height) {
            void var3_2;
            void var1_1;
            String string2;
            Intrinsics.checkNotNullParameter((Object)url, (String)"url");
            return new HlsVariant(string2, (long)var1_1, (int)var3_2);
        }

        private static /* synthetic */ HlsVariant copy$default$6b6f31e5(HlsVariant object, String string2, long l, int n, int n2) {
            if ((n2 & 1) != 0) {
                string2 = ((HlsVariant)object).url;
            }
            if ((n2 & 2) != 0) {
                l = ((HlsVariant)object).bandwidth;
            }
            if ((n2 & 4) != 0) {
                n = ((HlsVariant)object).height;
            }
            int n3 = n;
            long l2 = l;
            object = string2;
            Intrinsics.checkNotNullParameter((Object)object, (String)"url");
            return new HlsVariant((String)object, l2, n3);
        }

        public final String toString() {
            return "HlsVariant(url=" + this.url + ", bandwidth=" + this.bandwidth + ", height=" + this.height + ")";
        }

        public final int hashCode() {
            int n = this.url.hashCode();
            n = n * 31 + Long.hashCode(this.bandwidth);
            n = n * 31 + Integer.hashCode(this.height);
            return n;
        }

        public final boolean equals(Object other) {
            HlsVariant hlsVariant;
            if (this == other) {
                return true;
            }
            if (!(other instanceof HlsVariant)) {
                return false;
            }
            hlsVariant = hlsVariant;
            if (!Intrinsics.areEqual((Object)this.url, (Object)hlsVariant.url)) {
                return false;
            }
            if (this.bandwidth != hlsVariant.bandwidth) {
                return false;
            }
            return this.height == hlsVariant.height;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0013"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$MediaValidation;", "", "isValid", "", "reason", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class MediaValidation {
        private final boolean isValid;
        private final String reason;

        /*
         * WARNING - void declaration
         */
        public MediaValidation(boolean isValid, String reason) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)reason, (String)"reason");
            this.isValid = var1_1;
            this.reason = var2_2;
        }

        public final boolean isValid() {
            return this.isValid;
        }

        public final String getReason() {
            return this.reason;
        }

        private boolean component1() {
            return this.isValid;
        }

        private String component2() {
            return this.reason;
        }

        /*
         * WARNING - void declaration
         */
        private static MediaValidation copy(boolean isValid, String reason) {
            void var1_1;
            boolean bl;
            Intrinsics.checkNotNullParameter((Object)reason, (String)"reason");
            return new MediaValidation(bl, (String)var1_1);
        }

        private static /* synthetic */ MediaValidation copy$default$2e936700(MediaValidation mediaValidation, boolean bl, String string2, int n) {
            if ((n & 1) != 0) {
                bl = mediaValidation.isValid;
            }
            if ((n & 2) != 0) {
                string2 = mediaValidation.reason;
            }
            String string3 = string2;
            boolean bl2 = bl;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"reason");
            return new MediaValidation(bl2, string3);
        }

        public final String toString() {
            return "MediaValidation(isValid=" + this.isValid + ", reason=" + this.reason + ")";
        }

        public final int hashCode() {
            int n = Boolean.hashCode(this.isValid);
            n = n * 31 + this.reason.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            MediaValidation mediaValidation;
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaValidation)) {
                return false;
            }
            mediaValidation = mediaValidation;
            if (this.isValid != mediaValidation.isValid) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.reason, (Object)mediaValidation.reason);
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\u0005J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult;", "", "exitCode", "", "output", "", "<init>", "(ILjava/lang/String;)V", "getExitCode", "()I", "getOutput", "()Ljava/lang/String;", "userFacingError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class NativeProcessResult {
        private final int exitCode;
        private final String output;

        /*
         * WARNING - void declaration
         */
        public NativeProcessResult(int exitCode, String output) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter((Object)output, (String)"output");
            this.exitCode = var1_1;
            this.output = var2_2;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getOutput() {
            return this.output;
        }

        public final String userFacingError() {
            String string2 = (String)SequencesKt.lastOrNull((Sequence)SequencesKt.filter((Sequence)SequencesKt.map((Sequence)StringsKt.lineSequence((CharSequence)this.output), (Function1)userFacingError.1.INSTANCE), (Function1)userFacingError.2.INSTANCE));
            if (string2 != null && (string2 = StringsKt.take((String)string2, (int)300)) != null) {
                return string2;
            }
            return "FFmpeg termin\u00f3 con c\u00f3digo " + this.exitCode;
        }

        private int component1() {
            return this.exitCode;
        }

        private String component2() {
            return this.output;
        }

        /*
         * WARNING - void declaration
         */
        private static NativeProcessResult copy(int exitCode, String output) {
            void var1_1;
            int n;
            Intrinsics.checkNotNullParameter((Object)output, (String)"output");
            return new NativeProcessResult(n, (String)var1_1);
        }

        private static /* synthetic */ NativeProcessResult copy$default$7269b3d1(NativeProcessResult nativeProcessResult, int n, String string2, int n2) {
            if ((n2 & 1) != 0) {
                n = nativeProcessResult.exitCode;
            }
            if ((n2 & 2) != 0) {
                string2 = nativeProcessResult.output;
            }
            String string3 = string2;
            int n3 = n;
            Intrinsics.checkNotNullParameter((Object)string3, (String)"output");
            return new NativeProcessResult(n3, string3);
        }

        public final String toString() {
            return "NativeProcessResult(exitCode=" + this.exitCode + ", output=" + this.output + ")";
        }

        public final int hashCode() {
            int n = Integer.hashCode(this.exitCode);
            n = n * 31 + this.output.hashCode();
            return n;
        }

        public final boolean equals(Object other) {
            NativeProcessResult nativeProcessResult;
            if (this == other) {
                return true;
            }
            if (!(other instanceof NativeProcessResult)) {
                return false;
            }
            nativeProcessResult = nativeProcessResult;
            if (this.exitCode != nativeProcessResult.exitCode) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.output, (Object)nativeProcessResult.output);
        }
    }
}

