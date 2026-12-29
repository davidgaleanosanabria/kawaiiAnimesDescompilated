package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.network.StreamingClientProfile;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.darkdeveloper.kawaiianimes.data.network.StreamingResourceKind;
import com.darkdeveloper.kawaiianimes.p000native.DesktopNativeRuntime;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import io.ktor.http.HttpStatusCodeKt;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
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

/* JADX INFO: compiled from: HlsDownloader.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u008c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 D2\u00020\u0001:\u0006DEGHIJB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005JZ\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e2$\b\u0002\u0010\u000f\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0010j\u0002`\u0014H\u0086@¢\u0006\u0002\u0010\u0015J,\u0010\u0016\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@¢\u0006\u0002\u0010\u0018J\u001e\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000bH\u0002J,\u0010\u001e\u001a\u0004\u0018\u00010\u001f2\u0006\u0010\u0017\u001a\u00020\u000b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@¢\u0006\u0002\u0010\u0018J2\u0010 \u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@¢\u0006\u0002\u0010$J2\u0010%\u001a\u00020\u00122\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020#2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000eH\u0082@¢\u0006\u0002\u0010$J\u001e\u0010&\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0002J\u0018\u0010(\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010)\u001a\u00020\u001fH\u0002J\u0018\u0010*\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u000bH\u0002J\u0018\u0010,\u001a\u00020#2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020#H\u0002J#\u0010.\u001a\b\u0012\u0004\u0012\u00020#0/2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u00100\u001a\u00020#¢\u0006\u0004\b1\u00102J\u0018\u00103\u001a\u0002042\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u00020#H\u0002J\u001e\u00108\u001a\u0002092\u0006\u00105\u001a\u0002062\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u000b0\u001aH\u0002J\u0018\u0010;\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020#H\u0002J\u0018\u0010=\u001a\u00020\u00132\u0006\u0010-\u001a\u00020#2\u0006\u0010>\u001a\u00020#H\u0002J6\u0010?\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000b0\u000e2\u0006\u0010@\u001a\u00020AH\u0082@¢\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Z=\u0010F\"\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00102\u001a\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u0010ø\u0001\u0000Ê\u0001\f\bL\u0012\b\bM\u0012\u0004\b\u0003\u0010\u0000\u0082\u0002\u0004\n\u0002\b\u001a¨\u0006K"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader;", "", "httpClient", "Lio/ktor/client/HttpClient;", "<init>", "(Lio/ktor/client/HttpClient;)V", "log", "Lco/touchlab/kermit/Logger;", "download", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "streamUrl", "", "downloadId", "streamHeaders", "", "onProgress", "Lkotlin/Function3;", "", "", "", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$ProgressCallback;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveMediaPlaylist", "url", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "parseMasterPlaylist", "", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsVariant;", "content", "baseUrl", "parseMediaPlaylist", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsMediaPlaylist;", "downloadSegment", "segmentUrl", "targetFile", "Ljava/io/File;", "(Ljava/lang/String;Ljava/io/File;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadSegmentSafely", "reconcileExistingSegments", "segments", "writeLocalPlaylist", "playlist", "localResourcePath", "resourceUrl", "remuxAndValidate", "source", "migrateLegacyTs", "Lkotlin/Result;", "legacyTs", "migrateLegacyTs-gIAlu-s", "(Ljava/lang/String;Ljava/io/File;)Ljava/lang/Object;", "validateMp4", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$MediaValidation;", "payload", "Lcom/darkdeveloper/kawaiianimes/native/DesktopNativeRuntime$Payload;", "file", "runNativeProcess", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult;", "command", "cleanupSuccessfulDownload", "keep", "atomicMove", "target", "fetchPlaylist", "kind", "Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;", "(Ljava/lang/String;Ljava/util/Map;Lcom/darkdeveloper/kawaiianimes/data/network/StreamingResourceKind;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "countDownloadedSegments", "Companion", "DownloadResult", "ProgressCallback", "NativeProcessResult", "MediaValidation", "HlsVariant", "HlsMediaPlaylist", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nHlsDownloader.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HlsDownloader.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsDownloader\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 6 builders.kt\nio/ktor/client/request/BuildersKt\n+ 7 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 8 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 9 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,633:1\n71#2,2:634\n73#2:645\n71#2,2:646\n73#2:657\n71#2,2:658\n73#2:669\n71#2,2:670\n73#2:681\n71#2,2:682\n73#2:693\n164#2,2:694\n166#2:705\n164#2,2:706\n166#2:717\n164#2,2:718\n166#2:729\n71#2,2:730\n73#2:741\n71#2,2:773\n73#2:784\n164#2,2:786\n166#2:797\n133#2,2:846\n135#2:857\n164#2,2:858\n166#2:869\n31#3,9:636\n31#3,9:648\n31#3,9:660\n31#3,9:672\n31#3,9:684\n31#3,9:696\n31#3,9:708\n31#3,9:720\n31#3,9:732\n31#3,9:775\n31#3,9:788\n31#3,9:848\n31#3,9:860\n777#4:742\n873#4,2:743\n2329#4,14:745\n2753#4,14:759\n2199#4,2:811\n1745#4:813\n1820#4,3:814\n1745#4:817\n1820#4,3:818\n2208#4,3:821\n1745#4:824\n1820#4,3:825\n1#5:785\n595#6:798\n377#6:799\n596#6,2:800\n598#6:804\n201#6,2:805\n42#6:807\n595#6:836\n377#6:837\n596#6,2:838\n598#6:842\n201#6,2:843\n42#6:845\n221#7,2:802\n221#7,2:840\n3938#8:808\n4474#8,2:809\n15469#8,3:873\n1644#9,2:828\n1644#9,2:830\n184#9,2:832\n1644#9,2:834\n1599#9,3:870\n*S KotlinDebug\n*F\n+ 1 HlsDownloader.kt\ncom/darkdeveloper/kawaiianimes/data/download/HlsDownloader\n*L\n86#1:634,2\n86#1:645\n95#1:646,2\n95#1:657\n132#1:658,2\n132#1:669\n147#1:670,2\n147#1:681\n150#1:682,2\n150#1:693\n153#1:694,2\n153#1:705\n172#1:706,2\n172#1:717\n180#1:718,2\n180#1:729\n187#1:730,2\n187#1:741\n198#1:773,2\n198#1:784\n263#1:786,2\n263#1:797\n585#1:846,2\n585#1:857\n590#1:858,2\n590#1:869\n86#1:636,9\n95#1:648,9\n132#1:660,9\n147#1:672,9\n150#1:684,9\n153#1:696,9\n172#1:708,9\n180#1:720,9\n187#1:732,9\n198#1:775,9\n263#1:788,9\n585#1:848,9\n590#1:860,9\n193#1:742\n193#1:743,2\n194#1:745,14\n195#1:759,14\n337#1:811,2\n338#1:813\n338#1:814,3\n339#1:817\n339#1:818,3\n346#1:821,3\n373#1:824\n373#1:825,3\n279#1:798\n279#1:799\n279#1:800,2\n279#1:804\n279#1:805,2\n279#1:807\n576#1:836\n576#1:837\n576#1:838,2\n576#1:842\n576#1:843,2\n576#1:845\n287#1:802,2\n582#1:840,2\n336#1:808\n336#1:809,2\n627#1:873,3\n376#1:828,2\n381#1:830,2\n489#1:832,2\n532#1:834,2\n626#1:870,3\n*E\n"})
public final class HlsDownloader {
    private static Companion Companion;
    private final HttpClient httpClient;
    private final Logger log;

    @JvmField
    private static int $stable;
    private static final int MAX_VIDEO_HEIGHT = 720;
    private static final int BUFFER_SIZE = 8192;
    private static final long NATIVE_PROCESS_TIMEOUT_MINUTES = 10;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$download$1, reason: invalid class name */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$download$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {83, 90, 124}, nl = {84, 91, 129}, i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8", "L$9", "I$1", "J$0"}, n = {"streamUrl", "downloadId", "streamHeaders", "onProgress", "streamUrl", "downloadId", "streamHeaders", "onProgress", "mediaPlaylistUrl", "streamUrl", "downloadId", "streamHeaders", "onProgress", "mediaPlaylistUrl", "mediaPlaylist", "totalBytes", "resourceUrl", "segmentFile", "resourceIndex", "startTime"}, m = "download", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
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
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.this.download(null, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$downloadSegment$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$downloadSegment$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {643, 294, 300}, nl = {642, 295, 301}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$8"}, n = {"segmentUrl", "targetFile", "streamHeaders", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "segmentUrl", "targetFile", "streamHeaders", "response", "segmentUrl", "targetFile", "streamHeaders", "response", "channel", "totalBytes", "buffer", "out"}, m = "downloadSegment", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class C00921 extends ContinuationImpl {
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
        int label;

        C00921(Continuation<? super C00921> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.access$downloadSegment(HlsDownloader.this, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$downloadSegmentSafely$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$downloadSegmentSafely$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {319}, nl = {320}, i = {0, 0, 0, 0}, s = {"L$0", "L$1", "L$2", "L$3"}, n = {"segmentUrl", "targetFile", "streamHeaders", "partialFile"}, m = "downloadSegmentSafely", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class C00931 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        /* synthetic */ Object result;
        int label;

        C00931(Continuation<? super C00931> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.access$downloadSegmentSafely(HlsDownloader.this, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$fetchPlaylist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$fetchPlaylist$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {643, 588}, nl = {642, 589}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3"}, n = {"url", "streamHeaders", "kind", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "url", "streamHeaders", "kind", "response"}, m = "fetchPlaylist", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class C00941 extends ContinuationImpl {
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
        int label;

        C00941(Continuation<? super C00941> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.access$fetchPlaylist(HlsDownloader.this, null, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$parseMediaPlaylist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$parseMediaPlaylist$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {239}, nl = {243}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"url", "streamHeaders"}, m = "parseMediaPlaylist", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class C00951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C00951(Continuation<? super C00951> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.access$parseMediaPlaylist(HlsDownloader.this, null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader$resolveMediaPlaylist$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$resolveMediaPlaylist$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "HlsDownloader.kt", l = {166}, nl = {171}, i = {0, 0}, s = {"L$0", "L$1"}, n = {"url", "streamHeaders"}, m = "resolveMediaPlaylist", c = "com.darkdeveloper.kawaiianimes.data.download.HlsDownloader", v = 2)
    static final class C00961 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C00961(Continuation<? super C00961> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return HlsDownloader.access$resolveMediaPlaylist(HlsDownloader.this, null, null, (Continuation) this);
        }
    }

    static {
        new Companion((byte) 0);
    }

    public HlsDownloader(HttpClient httpClient) {
        Intrinsics.checkNotNullParameter(httpClient, "httpClient");
        this.httpClient = httpClient;
        this.log = Logger.Companion.withTag("HlsDownloader");
    }

    public static final /* synthetic */ Object access$resolveMediaPlaylist(HlsDownloader $this, String url, Map streamHeaders, Continuation $completion) {
        return $this.resolveMediaPlaylist(null, null, $completion);
    }

    public static final /* synthetic */ Object access$parseMediaPlaylist(HlsDownloader $this, String url, Map streamHeaders, Continuation $completion) {
        return $this.parseMediaPlaylist(null, null, $completion);
    }

    public static final /* synthetic */ Object access$downloadSegment(HlsDownloader $this, String segmentUrl, File targetFile, Map streamHeaders, Continuation $completion) {
        return $this.downloadSegment(null, null, null, $completion);
    }

    public static final /* synthetic */ Object access$downloadSegmentSafely(HlsDownloader $this, String segmentUrl, File targetFile, Map streamHeaders, Continuation $completion) {
        return $this.downloadSegmentSafely(null, null, null, $completion);
    }

    public static final /* synthetic */ Object access$fetchPlaylist(HlsDownloader $this, String url, Map streamHeaders, StreamingResourceKind kind, Continuation $completion) {
        return $this.fetchPlaylist(null, null, null, $completion);
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$Companion;", "", "<init>", "()V", "MAX_VIDEO_HEIGHT", "", "BUFFER_SIZE", "NATIVE_PROCESS_TIMEOUT_MINUTES", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006À\u0006\u0003"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "", "Success", "Error", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Error;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Success;", "KawaiiAnimesKMP:composeApp"})
    public interface DownloadResult {

        /* JADX INFO: compiled from: HlsDownloader.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Success.class */
        @StabilityInferred(parameters = 1)
        @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Success;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "localPlaylistPath", "", "totalBytes", "", "<init>", "(Ljava/lang/String;J)V", "getLocalPlaylistPath", "()Ljava/lang/String;", "getTotalBytes", "()J", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
        public static final /* data */ class Success implements DownloadResult {
            private final String localPlaylistPath;
            private final long totalBytes;

            @JvmField
            private static int $stable;

            private String component1() {
                return this.localPlaylistPath;
            }

            private long component2() {
                return this.totalBytes;
            }

            private static Success copy(String localPlaylistPath, long totalBytes) {
                Intrinsics.checkNotNullParameter(localPlaylistPath, "localPlaylistPath");
                return new Success(localPlaylistPath, totalBytes);
            }

            public final String toString() {
                return "Success(localPlaylistPath=" + this.localPlaylistPath + ", totalBytes=" + this.totalBytes + ")";
            }

            public final int hashCode() {
                return (this.localPlaylistPath.hashCode() * 31) + Long.hashCode(this.totalBytes);
            }

            public final boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Success)) {
                    return false;
                }
                Success success = (Success) other;
                return Intrinsics.areEqual(this.localPlaylistPath, success.localPlaylistPath) && this.totalBytes == success.totalBytes;
            }

            public Success(String localPlaylistPath, long totalBytes) {
                Intrinsics.checkNotNullParameter(localPlaylistPath, "localPlaylistPath");
                this.localPlaylistPath = localPlaylistPath;
                this.totalBytes = totalBytes;
            }

            public final String getLocalPlaylistPath() {
                return this.localPlaylistPath;
            }

            public final long getTotalBytes() {
                return this.totalBytes;
            }

            private static /* synthetic */ Success copy$default$39d860d8(Success success, String str, long j, int i) {
                if ((i & 1) != 0) {
                    str = success.localPlaylistPath;
                }
                if ((i & 2) != 0) {
                    j = success.totalBytes;
                }
                String str2 = str;
                Intrinsics.checkNotNullParameter(str2, "localPlaylistPath");
                return new Success(str2, j);
            }
        }

        /* JADX INFO: compiled from: HlsDownloader.kt */
        /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Error.class */
        @StabilityInferred(parameters = 1)
        @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0083\u0004J\n\u0010\u000e\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010\u0010\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult$Error;", "Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$DownloadResult;", "message", "", "<init>", "(Ljava/lang/String;)V", "getMessage", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
        public static final /* data */ class Error implements DownloadResult {
            private final String message;

            @JvmField
            private static int $stable;

            private String component1() {
                return this.message;
            }

            private static Error copy(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                return new Error(message);
            }

            public final String toString() {
                return "Error(message=" + this.message + ")";
            }

            public final int hashCode() {
                return this.message.hashCode();
            }

            public final boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Error) && Intrinsics.areEqual(this.message, ((Error) other).message);
            }

            public Error(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
                this.message = message;
            }

            public final String getMessage() {
                return this.message;
            }

            private static /* synthetic */ Error copy$default$21f7651a(Error error, String str, int i) {
                if ((i & 1) != 0) {
                    str = error.message;
                }
                String str2 = str;
                Intrinsics.checkNotNullParameter(str2, "message");
                return new Error(str2);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object download$default$506aeb11(HlsDownloader hlsDownloader, String str, String str2, Map map, Function3 function3, Continuation continuation, int i) {
        if ((i & 4) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 8) != 0) {
            function3 = (v0, v1, v2) -> {
                return download$lambda$0(v0, v1, v2);
            };
        }
        return hlsDownloader.download(str, str2, map, function3, continuation);
    }

    private static final Unit download$lambda$0(int i, int i2, long j) {
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:132:0x0634 A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x0669 A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x073a  */
    /* JADX WARN: Code duplicated, block: B:149:0x07cf A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x07e1  */
    /* JADX WARN: Code duplicated, block: B:153:0x081c A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:156:0x086b A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:157:0x0898  */
    /* JADX WARN: Code duplicated, block: B:161:0x094b A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:163:0x0963 A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x0994  */
    /* JADX WARN: Code duplicated, block: B:182:0x09da A[Catch: CancellationException -> 0x0a0e, Exception -> 0x0a46, TryCatch #3 {CancellationException -> 0x0a0e, Exception -> 0x0a46, blocks: (B:11:0x0069, B:18:0x00c7, B:20:0x00cf, B:22:0x00d9, B:24:0x0107, B:25:0x0114, B:32:0x0187, B:34:0x018f, B:36:0x0199, B:38:0x01a7, B:40:0x01b1, B:42:0x01dd, B:43:0x01ed, B:45:0x0215, B:48:0x0237, B:50:0x0256, B:51:0x0260, B:52:0x0266, B:53:0x0278, B:55:0x0282, B:56:0x0299, B:57:0x02bf, B:59:0x02c9, B:60:0x02ee, B:61:0x031b, B:63:0x0325, B:64:0x034a, B:65:0x0355, B:67:0x0367, B:69:0x0375, B:72:0x038d, B:76:0x03a5, B:77:0x03bd, B:79:0x03c7, B:81:0x03db, B:82:0x03de, B:87:0x040a, B:89:0x0420, B:90:0x0426, B:92:0x0439, B:94:0x0443, B:100:0x0464, B:102:0x046c, B:104:0x0476, B:105:0x048b, B:106:0x0494, B:108:0x049d, B:109:0x04cd, B:111:0x04d7, B:112:0x0510, B:113:0x0537, B:115:0x0541, B:117:0x056b, B:119:0x0574, B:120:0x0590, B:122:0x059a, B:123:0x05b1, B:125:0x05ed, B:126:0x05f3, B:128:0x05fd, B:129:0x060f, B:130:0x062a, B:132:0x0634, B:134:0x0669, B:136:0x0673, B:138:0x068d, B:140:0x06be, B:147:0x07b9, B:149:0x07cf, B:151:0x07e2, B:153:0x081c, B:154:0x0860, B:156:0x086b, B:158:0x089c, B:159:0x0941, B:161:0x094b, B:163:0x0963, B:165:0x0973, B:167:0x097b, B:169:0x0986, B:177:0x099c, B:178:0x09a5, B:180:0x09ae, B:182:0x09da, B:183:0x09ef, B:68:0x0372, B:71:0x037f, B:17:0x00c0, B:31:0x0180, B:146:0x07b2), top: B:204:0x0045, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x089c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x06be A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x09ab A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:156:0x086b -> B:130:0x062a). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:157:0x0898 -> B:130:0x062a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:143:0x073a
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object download(java.lang.String r12, java.lang.String r13, java.util.Map<java.lang.String, java.lang.String> r14, kotlin.jvm.functions.Function3<? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Long, kotlin.Unit> r15, kotlin.coroutines.Continuation<? super com.darkdeveloper.kawaiianimes.data.download.HlsDownloader.DownloadResult> r16) {
        /*
            Method dump skipped, instruction units count: 2727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader.download(java.lang.String, java.lang.String, java.util.Map, kotlin.jvm.functions.Function3, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:47:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:56:0x0237  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object resolveMediaPlaylist(String url, Map<String, String> map, Continuation<? super String> continuation) {
        C00961 c00961;
        Object objFetchPlaylist;
        Object obj;
        Object obj2;
        long jLongValue;
        int iIntValue;
        if (continuation instanceof C00961) {
            C00961 c00962 = (C00961) continuation;
            c00961 = c00962;
            if ((c00962.label & Integer.MIN_VALUE) != 0) {
                c00961.label -= Integer.MIN_VALUE;
            } else {
                c00961 = new C00961(continuation);
            }
        } else {
            c00961 = new C00961(continuation);
        }
        Object $result = c00961.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00961.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                StreamingResourceKind streamingResourceKind = StreamingResourceKind.MASTER_PLAYLIST;
                C00961 c00963 = c00961;
                c00963.L$0 = url;
                c00961.L$1 = SpillingKt.nullOutSpilledVariable(map);
                c00961.label = 1;
                objFetchPlaylist = fetchPlaylist(url, map, streamingResourceKind, c00963);
                if (objFetchPlaylist == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                url = (String) c00961.L$0;
                ResultKt.throwOnFailure($result);
                objFetchPlaylist = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String content = (String) objFetchPlaylist;
        if (content == null) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str = "fetchPlaylist returned null for: " + StringsKt.take(url, 80);
                return null;
            }
            return null;
        }
        if (!StringsKt.contains$default(content, "#EXT-X-STREAM-INF", false, 2, (Object) null)) {
            if (StringsKt.contains$default(content, "#EXTM3U", false, 2, (Object) null) || StringsKt.contains$default(content, "#EXTINF", false, 2, (Object) null) || StringsKt.contains$default(content, ".ts", false, 2, (Object) null)) {
                return url;
            }
            BaseLogger baseLogger2 = this.log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str2 = "Content is NOT a valid M3U8. First 200 chars: " + StringsKt.take(content, 200);
                return null;
            }
            return null;
        }
        BaseLogger baseLogger3 = this.log;
        baseLogger3.getTag();
        BaseLogger this_$iv$iv3 = baseLogger3;
        this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
        String str3 = url;
        List variants = new ArrayList();
        List listLines = StringsKt.lines(content);
        int i = 0;
        while (i < listLines.size()) {
            String string = StringsKt.trim((String) listLines.get(i)).toString();
            if (StringsKt.startsWith$default(string, "#EXT-X-STREAM-INF:", false, 2, (Object) null)) {
                String strRemovePrefix = StringsKt.removePrefix(string, "#EXT-X-STREAM-INF:");
                HlsPlaylistSupport hlsPlaylistSupport = HlsPlaylistSupport.INSTANCE;
                String strExtractAttribute = HlsPlaylistSupport.extractAttribute(strRemovePrefix, "BANDWIDTH");
                if (strExtractAttribute != null) {
                    Long longOrNull = StringsKt.toLongOrNull(strExtractAttribute);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                } else {
                    jLongValue = 0;
                }
                long j = jLongValue;
                HlsPlaylistSupport hlsPlaylistSupport2 = HlsPlaylistSupport.INSTANCE;
                String strExtractAttribute2 = HlsPlaylistSupport.extractAttribute(strRemovePrefix, "RESOLUTION");
                if (strExtractAttribute2 == null) {
                    strExtractAttribute2 = "";
                }
                String str4 = (String) CollectionsKt.lastOrNull(StringsKt.split$default(strExtractAttribute2, new String[]{"x"}, false, 0, 6, (Object) null));
                if (str4 != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(str4);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                int i2 = iIntValue;
                if (i + 1 < listLines.size()) {
                    String string2 = StringsKt.trim((String) listLines.get(i + 1)).toString();
                    if ((string2.length() > 0) && !StringsKt.startsWith$default(string2, "#", false, 2, (Object) null) && !StringsKt.startsWith$default(string2, "<", false, 2, (Object) null)) {
                        variants.add(new HlsVariant(HlsPlaylistSupport.INSTANCE.resolveUrl(StringsKt.substringBefore$default(string2, "<", (String) null, 2, (Object) null), str3), j, i2));
                    }
                    i++;
                }
            }
            i++;
        }
        if (variants.isEmpty()) {
            return null;
        }
        List $this$filterTo$iv$iv = variants;
        Collection destination$iv$iv = new ArrayList();
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            if (((HlsVariant) element$iv$iv).getHeight() <= MAX_VIDEO_HEIGHT) {
                destination$iv$iv.add(element$iv$iv);
            }
        }
        Iterator iterator$iv = ((List) destination$iv$iv).iterator();
        if (iterator$iv.hasNext()) {
            Object maxElem$iv = iterator$iv.next();
            if (iterator$iv.hasNext()) {
                long maxValue$iv = ((HlsVariant) maxElem$iv).getBandwidth();
                do {
                    Object e$iv = iterator$iv.next();
                    long v$iv = ((HlsVariant) e$iv).getBandwidth();
                    if (maxValue$iv < v$iv) {
                        maxElem$iv = e$iv;
                        maxValue$iv = v$iv;
                    }
                } while (iterator$iv.hasNext());
                obj = maxElem$iv;
            } else {
                obj = maxElem$iv;
            }
        } else {
            obj = null;
        }
        HlsVariant hlsVariant = (HlsVariant) obj;
        if (hlsVariant == null) {
            Iterator iterator$iv2 = variants.iterator();
            if (iterator$iv2.hasNext()) {
                Object minElem$iv = iterator$iv2.next();
                if (iterator$iv2.hasNext()) {
                    int minValue$iv = ((HlsVariant) minElem$iv).getHeight();
                    do {
                        Object e$iv2 = iterator$iv2.next();
                        int v$iv2 = ((HlsVariant) e$iv2).getHeight();
                        if (minValue$iv > v$iv2) {
                            minElem$iv = e$iv2;
                            minValue$iv = v$iv2;
                        }
                    } while (iterator$iv2.hasNext());
                    obj2 = minElem$iv;
                } else {
                    obj2 = minElem$iv;
                }
            } else {
                obj2 = null;
            }
            hlsVariant = (HlsVariant) obj2;
            if (hlsVariant == null) {
                return null;
            }
        }
        HlsVariant selected = hlsVariant;
        BaseLogger baseLogger4 = this.log;
        baseLogger4.getTag();
        BaseLogger this_$iv$iv4 = baseLogger4;
        if (this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
            String str5 = "Selected variant: " + selected.getHeight() + "p, " + (selected.getBandwidth() / 1000) + "kbps";
        }
        return selected.getUrl();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0068  */
    /* JADX WARN: Code duplicated, block: B:21:0x00b0  */
    private static List<HlsVariant> parseMasterPlaylist(String content, String baseUrl) {
        long jLongValue;
        int iIntValue;
        List variants = new ArrayList();
        List lines = StringsKt.lines(content);
        int i = 0;
        while (i < lines.size()) {
            String line = StringsKt.trim((String) lines.get(i)).toString();
            if (StringsKt.startsWith$default(line, "#EXT-X-STREAM-INF:", false, 2, (Object) null)) {
                String attrs = StringsKt.removePrefix(line, "#EXT-X-STREAM-INF:");
                HlsPlaylistSupport hlsPlaylistSupport = HlsPlaylistSupport.INSTANCE;
                String strExtractAttribute = HlsPlaylistSupport.extractAttribute(attrs, "BANDWIDTH");
                if (strExtractAttribute != null) {
                    Long longOrNull = StringsKt.toLongOrNull(strExtractAttribute);
                    if (longOrNull != null) {
                        jLongValue = longOrNull.longValue();
                    } else {
                        jLongValue = 0;
                    }
                } else {
                    jLongValue = 0;
                }
                long bandwidth = jLongValue;
                HlsPlaylistSupport hlsPlaylistSupport2 = HlsPlaylistSupport.INSTANCE;
                String strExtractAttribute2 = HlsPlaylistSupport.extractAttribute(attrs, "RESOLUTION");
                if (strExtractAttribute2 == null) {
                    strExtractAttribute2 = "";
                }
                String str = (String) CollectionsKt.lastOrNull(StringsKt.split$default(strExtractAttribute2, new String[]{"x"}, false, 0, 6, (Object) null));
                if (str != null) {
                    Integer intOrNull = StringsKt.toIntOrNull(str);
                    if (intOrNull != null) {
                        iIntValue = intOrNull.intValue();
                    } else {
                        iIntValue = 0;
                    }
                } else {
                    iIntValue = 0;
                }
                int height = iIntValue;
                if (i + 1 < lines.size()) {
                    String variantUrlRaw = StringsKt.trim((String) lines.get(i + 1)).toString();
                    if ((variantUrlRaw.length() > 0) && !StringsKt.startsWith$default(variantUrlRaw, "#", false, 2, (Object) null) && !StringsKt.startsWith$default(variantUrlRaw, "<", false, 2, (Object) null)) {
                        String variantUrl = HlsPlaylistSupport.INSTANCE.resolveUrl(StringsKt.substringBefore$default(variantUrlRaw, "<", (String) null, 2, (Object) null), baseUrl);
                        variants.add(new HlsVariant(variantUrl, bandwidth, height));
                    }
                    i++;
                }
            }
            i++;
        }
        return variants;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Object parseMediaPlaylist(String url, Map<String, String> map, Continuation<? super HlsMediaPlaylist> continuation) {
        C00951 c00951;
        Object objFetchPlaylist;
        String p0;
        if (continuation instanceof C00951) {
            C00951 c00952 = (C00951) continuation;
            c00951 = c00952;
            if ((c00952.label & Integer.MIN_VALUE) != 0) {
                c00951.label -= Integer.MIN_VALUE;
            } else {
                c00951 = new C00951(continuation);
            }
        } else {
            c00951 = new C00951(continuation);
        }
        Object $result = c00951.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c00951.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                StreamingResourceKind streamingResourceKind = StreamingResourceKind.QUALITY_PLAYLIST;
                C00951 c00953 = c00951;
                c00953.L$0 = url;
                c00951.L$1 = SpillingKt.nullOutSpilledVariable(map);
                c00951.label = 1;
                objFetchPlaylist = fetchPlaylist(url, map, streamingResourceKind, c00953);
                if (objFetchPlaylist == coroutine_suspended) {
                    return coroutine_suspended;
                }
                break;
            case 1:
                url = (String) c00951.L$0;
                ResultKt.throwOnFailure($result);
                objFetchPlaylist = $result;
                break;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        String content = (String) objFetchPlaylist;
        if (content == null) {
            return null;
        }
        List segments = new ArrayList();
        List auxiliaries = new ArrayList();
        List<String> lines = SequencesKt.toList(SequencesKt.map(StringsKt.lineSequence(content), HlsDownloader$parseMediaPlaylist$lines$1.INSTANCE));
        for (String line : lines) {
            if ((line.length() > 0) && !StringsKt.startsWith$default(line, "#", false, 2, (Object) null) && !StringsKt.startsWith$default(line, "<", false, 2, (Object) null)) {
                String cleanUrl = StringsKt.substringBefore$default(line, "<", (String) null, 2, (Object) null);
                if (!StringsKt.isBlank(cleanUrl)) {
                    segments.add(HlsPlaylistSupport.INSTANCE.resolveUrl(cleanUrl, url));
                }
            } else if (StringsKt.startsWith$default(line, "#EXT-X-KEY:", false, 2, (Object) null) || StringsKt.startsWith$default(line, "#EXT-X-MAP:", false, 2, (Object) null)) {
                HlsPlaylistSupport hlsPlaylistSupport = HlsPlaylistSupport.INSTANCE;
                String it = HlsPlaylistSupport.extractAttribute(StringsKt.substringAfter$default(line, ':', (String) null, 2, (Object) null), "URI");
                if (it != null && (p0 = HlsPlaylistSupport.INSTANCE.resolveUrl(it, url)) != null) {
                    Boxing.boxBoolean(auxiliaries.add(p0));
                }
            }
        }
        if (segments.isEmpty()) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str = "No segments found in media playlist. Lines: " + lines.size() + ", first 300 chars: " + StringsKt.take(content, 300);
            }
        }
        return new HlsMediaPlaylist(url, lines, segments, CollectionsKt.distinct(auxiliaries));
    }

    /* JADX WARN: Code duplicated, block: B:32:0x02bc A[Catch: Throwable -> 0x03b5, all -> 0x03bd, TRY_LEAVE, TryCatch #0 {Throwable -> 0x03b5, blocks: (B:29:0x02a8, B:30:0x02af, B:32:0x02bc, B:39:0x0382, B:41:0x038e, B:42:0x03a8, B:38:0x037b), top: B:54:0x0045, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:35:0x031e  */
    /* JADX WARN: Code duplicated, block: B:41:0x038e A[Catch: Throwable -> 0x03b5, all -> 0x03bd, TryCatch #0 {Throwable -> 0x03b5, blocks: (B:29:0x02a8, B:30:0x02af, B:32:0x02bc, B:39:0x0382, B:41:0x038e, B:42:0x03a8, B:38:0x037b), top: B:54:0x0045, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Throwable] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x038e -> B:30:0x02af). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    private final java.lang.Object downloadSegment(java.lang.String r11, java.io.File r12, java.util.Map<java.lang.String, java.lang.String> r13, kotlin.coroutines.Continuation<? super java.lang.Long> r14) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 988
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.darkdeveloper.kawaiianimes.data.download.HlsDownloader.downloadSegment(java.lang.String, java.io.File, java.util.Map, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object downloadSegmentSafely(String str, File file, Map<String, String> map, Continuation<? super Long> continuation) throws Exception {
        Continuation<? super Long> continuation2;
        C00931 c00931;
        File file2;
        Object objDownloadSegment;
        Continuation<? super Long> continuation3;
        if (continuation instanceof C00931) {
            C00931 c00932 = (C00931) continuation;
            c00931 = c00932;
            if ((c00932.label & Integer.MIN_VALUE) != 0) {
                c00931.label -= Integer.MIN_VALUE;
            } else {
                continuation2 = continuation;
                c00931 = new C00931(continuation2);
            }
        } else {
            continuation2 = continuation;
            c00931 = new C00931(continuation2);
        }
        Object obj = c00931.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00931.label) {
                case 0:
                    ResultKt.throwOnFailure(obj);
                    File file3 = new File(file.getParentFile(), file.getName() + ".part");
                    file2 = file3;
                    file3.delete();
                    Map<String, String> map2 = map;
                    C00931 c00933 = c00931;
                    c00933.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    c00931.L$1 = file;
                    c00931.L$2 = SpillingKt.nullOutSpilledVariable(map);
                    c00931.L$3 = file2;
                    c00931.label = 1;
                    objDownloadSegment = downloadSegment(str, file2, map2, c00933);
                    continuation3 = map2;
                    if (objDownloadSegment == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    break;
                case 1:
                    file2 = (File) c00931.L$3;
                    file = (File) c00931.L$1;
                    ResultKt.throwOnFailure(obj);
                    objDownloadSegment = obj;
                    continuation3 = continuation2;
                    break;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            long jLongValue = ((Number) objDownloadSegment).longValue();
            if (jLongValue <= 0) {
                throw new IOException("El segmento descargado está vacío");
            }
            if (file.exists()) {
                file.delete();
            }
            if (!file2.renameTo(file)) {
                FilesKt.copyTo$default(file2, file, true, 0, 4, (Object) null);
                file2.delete();
            }
            return Boxing.boxLong(jLongValue);
        } catch (Exception e) {
            continuation.delete();
            throw e;
        }
    }

    private final void reconcileExistingSegments(String downloadId, List<String> segments) {
        Object obj;
        File indexFile = DesktopAppDirs.INSTANCE.segmentIndexFile(downloadId);
        File[] fileArrListFiles = DesktopAppDirs.INSTANCE.downloadDir(downloadId).listFiles();
        if (fileArrListFiles != null) {
            Collection destination$iv$iv = new ArrayList();
            for (File file : fileArrListFiles) {
                String name = file.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, ".part", false, 2, (Object) null)) {
                    destination$iv$iv.add(file);
                }
            }
            Iterator it = ((List) destination$iv$iv).iterator();
            while (it.hasNext()) {
                ((File) it.next()).delete();
            }
        }
        List<String> $this$map$iv = segments;
        Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String p0 = (String) item$iv$iv;
            destination$iv$iv2.add(HlsResumePolicyKt.stableHlsSegmentKey(p0));
        }
        Iterable currentKeys = (List) destination$iv$iv2;
        List<String> $this$map$iv2 = segments;
        Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
        for (Object item$iv$iv2 : $this$map$iv2) {
            String p1 = (String) item$iv$iv2;
            destination$iv$iv3.add(HlsResumePolicyKt.stableHlsResourceIdentity(p1));
        }
        List currentIdentities = (List) destination$iv$iv3;
        try {
            Result.Companion companion = Result.Companion;
            HlsDownloader hlsDownloader = this;
            obj = Result.constructor-impl(indexFile.exists() ? FilesKt.readLines$default(indexFile, (Charset) null, 1, (Object) null) : CollectionsKt.emptyList());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        Object obj2 = obj;
        List previousIdentities = (List) (Result.isFailure-impl(obj2) ? CollectionsKt.emptyList() : obj2);
        Iterable $this$forEachIndexed$iv = currentKeys;
        int index$iv = 0;
        for (Object item$iv : $this$forEachIndexed$iv) {
            int index = index$iv;
            index$iv++;
            if (index < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            String currentKey = (String) item$iv;
            File target = DesktopAppDirs.INSTANCE.segmentFile(downloadId, currentKey);
            if ((!previousIdentities.isEmpty()) && !Intrinsics.areEqual(CollectionsKt.getOrNull(previousIdentities, index), currentIdentities.get(index))) {
                target.delete();
            }
            File legacyFile = DesktopAppDirs.INSTANCE.segmentFile(downloadId, index);
            if (legacyFile.exists()) {
                if (previousIdentities.isEmpty() || Intrinsics.areEqual(CollectionsKt.getOrNull(previousIdentities, index), currentIdentities.get(index))) {
                    if (!target.exists()) {
                        if (!legacyFile.renameTo(target)) {
                            FilesKt.copyTo$default(legacyFile, target, true, 0, 4, (Object) null);
                            legacyFile.delete();
                        }
                    } else {
                        legacyFile.delete();
                    }
                } else {
                    legacyFile.delete();
                }
            }
        }
        File segmentsDir = DesktopAppDirs.INSTANCE.segmentsDir(downloadId);
        Iterable $this$map$iv3 = currentKeys;
        Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
        for (Object item$iv$iv3 : $this$map$iv3) {
            String it2 = (String) item$iv$iv3;
            File absoluteFile = DesktopAppDirs.INSTANCE.segmentFile(downloadId, it2).getAbsoluteFile();
            Intrinsics.checkNotNullExpressionValue(absoluteFile, "getAbsoluteFile(...)");
            destination$iv$iv4.add(FilesKt.normalize(absoluteFile).getPath());
        }
        Set currentFiles = CollectionsKt.toSet((List) destination$iv$iv4);
        for (File file2 : SequencesKt.filter(FilesKt.walkTopDown(segmentsDir), HlsDownloader::reconcileExistingSegments$lambda$4)) {
            File absoluteFile2 = file2.getAbsoluteFile();
            Intrinsics.checkNotNullExpressionValue(absoluteFile2, "getAbsoluteFile(...)");
            if (!currentFiles.contains(FilesKt.normalize(absoluteFile2).getPath())) {
                file2.delete();
            }
        }
        Iterator it3 = SequencesKt.filter(FilesKt.walkBottomUp(segmentsDir), (v1) -> {
            return reconcileExistingSegments$lambda$6(r1, v1);
        }).iterator();
        while (it3.hasNext()) {
            ((File) it3.next()).delete();
        }
        File temporary = new File(indexFile.getParentFile(), indexFile.getName() + ".tmp");
        FilesKt.writeText$default(temporary, CollectionsKt.joinToString$default(currentIdentities, "\n", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null), (Charset) null, 2, (Object) null);
        if (indexFile.exists()) {
            indexFile.delete();
        }
        if (!temporary.renameTo(indexFile)) {
            FilesKt.copyTo$default(temporary, indexFile, true, 0, 4, (Object) null);
            temporary.delete();
        }
    }

    private static final boolean reconcileExistingSegments$lambda$4(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.isFile();
    }

    private static final boolean reconcileExistingSegments$lambda$6(File $segmentsDir, File it) {
        boolean z;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.isDirectory() || Intrinsics.areEqual(it, $segmentsDir)) {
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

    private final File writeLocalPlaylist(String downloadId, HlsMediaPlaylist playlist) throws IOException {
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        File localPlaylist = DesktopAppDirs.INSTANCE.playlistFile(downloadId);
        HlsPlaylistSupport hlsPlaylistSupport = HlsPlaylistSupport.INSTANCE;
        List<String> listRewriteLocalPlaylist = HlsPlaylistSupport.rewriteLocalPlaylist(playlist.getOriginalLines(), playlist.getSourceUrl(), (v2) -> {
            return writeLocalPlaylist$lambda$0(r2, r3, v2);
        });
        File temporary = new File(downloadDir, localPlaylist.getName() + ".part");
        FilesKt.writeText$default(temporary, CollectionsKt.joinToString$default(listRewriteLocalPlaylist, "\n", (CharSequence) null, "\n", 0, (CharSequence) null, (Function1) null, 58, (Object) null), (Charset) null, 2, (Object) null);
        atomicMove(temporary, localPlaylist);
        return localPlaylist;
    }

    private static String localResourcePath(String downloadId, String resourceUrl) {
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        return FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(DesktopAppDirs.INSTANCE.segmentFile(downloadId, HlsResumePolicyKt.stableHlsSegmentKey(resourceUrl)), downloadDir));
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final File remuxAndValidate(String downloadId, File source) throws NoWhenBranchMatchedException, InterruptedException, IOException {
        DesktopNativeRuntime.Payload payload = DesktopNativeRuntime.INSTANCE.requirePayload();
        File mp4File = DesktopAppDirs.INSTANCE.mp4File(downloadId);
        if (mp4File.exists() && validateMp4(payload, mp4File).isValid()) {
            return mp4File;
        }
        if (mp4File.exists()) {
            mp4File.delete();
        }
        File partialMp4 = new File(mp4File.getParentFile(), "episode.part.mp4");
        partialMp4.delete();
        List command = CollectionsKt.mutableListOf(new String[]{payload.getFfmpeg().getAbsolutePath(), "-nostdin", "-hide_banner", "-loglevel", "error"});
        if (StringsKt.equals(FilesKt.getExtension(source), "m3u8", true)) {
            CollectionsKt.addAll(command, CollectionsKt.listOf(new String[]{"-protocol_whitelist", "file,crypto,data", "-allowed_extensions", "ALL"}));
        }
        CollectionsKt.addAll(command, CollectionsKt.listOf(new String[]{"-i", source.getAbsolutePath(), "-map", "0:v:0", "-map", "0:a?", "-c", "copy", "-movflags", "+faststart", "-y", partialMp4.getAbsolutePath()}));
        NativeProcessResult remux = runNativeProcess(payload, command);
        if (remux.getExitCode() != 0 || !partialMp4.isFile() || partialMp4.length() <= 0) {
            partialMp4.delete();
            throw new IOException("No se pudo finalizar el MP4: " + remux.userFacingError());
        }
        MediaValidation validation = validateMp4(payload, partialMp4);
        if (validation.isValid()) {
            atomicMove(partialMp4, mp4File);
            return mp4File;
        }
        partialMp4.delete();
        throw new IOException("El MP4 generado no pasó la validación: " + validation.getReason());
    }

    /* JADX INFO: renamed from: migrateLegacyTs-gIAlu-s, reason: not valid java name */
    public final Object m57migrateLegacyTsgIAlus(String downloadId, File legacyTs) {
        Object obj;
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        Intrinsics.checkNotNullParameter(legacyTs, "legacyTs");
        try {
            Result.Companion companion = Result.Companion;
            HlsDownloader $this$migrateLegacyTs_gIAlu_s_u24lambda_u240 = this;
            if (!(legacyTs.isFile() && legacyTs.length() > 0)) {
                throw new IllegalArgumentException("El archivo TS antiguo no existe o está vacío".toString());
            }
            File mp4 = $this$migrateLegacyTs_gIAlu_s_u24lambda_u240.remuxAndValidate(downloadId, legacyTs);
            if (mp4.isFile() && mp4.length() > 0) {
                legacyTs.delete();
            }
            obj = Result.constructor-impl(mp4);
            return obj;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final MediaValidation validateMp4(DesktopNativeRuntime.Payload payload, File file) throws NoWhenBranchMatchedException, InterruptedException, IOException {
        Object obj;
        String strSubstringAfter$default;
        Double doubleOrNull;
        if (!file.isFile() || file.length() <= 0) {
            return new MediaValidation(false, "archivo vacío");
        }
        NativeProcessResult probe = runNativeProcess(payload, CollectionsKt.listOf(new String[]{payload.getFfprobe().getAbsolutePath(), "-v", "error", "-show_entries", "format=duration:stream=codec_type", "-of", "default=noprint_wrappers=1", file.getAbsolutePath()}));
        if (probe.getExitCode() != 0) {
            return new MediaValidation(false, probe.userFacingError());
        }
        Iterator it = StringsKt.lineSequence(probe.getOutput()).iterator();
        while (true) {
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            Object element$iv = it.next();
            if (StringsKt.startsWith$default((String) element$iv, "duration=", false, 2, (Object) null)) {
                obj = element$iv;
                break;
            }
        }
        String str = (String) obj;
        double duration = (str == null || (strSubstringAfter$default = StringsKt.substringAfter$default(str, '=', (String) null, 2, (Object) null)) == null || (doubleOrNull = StringsKt.toDoubleOrNull(strSubstringAfter$default)) == null) ? 0.0d : doubleOrNull.doubleValue();
        Set streamTypes = SequencesKt.toSet(SequencesKt.map(SequencesKt.filter(StringsKt.lineSequence(probe.getOutput()), HlsDownloader::validateMp4$lambda$1), HlsDownloader::validateMp4$lambda$2));
        if (duration <= 0.0d) {
            return new MediaValidation(false, "duración inválida");
        }
        if (streamTypes.contains("video")) {
            return !streamTypes.contains("audio") ? new MediaValidation(false, "no contiene audio") : new MediaValidation(true, "ok");
        }
        return new MediaValidation(false, "no contiene video");
    }

    private static final boolean validateMp4$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.startsWith$default(it, "codec_type=", false, 2, (Object) null);
    }

    private static final String validateMp4$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return StringsKt.substringAfter$default(it, '=', (String) null, 2, (Object) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private static NativeProcessResult runNativeProcess(DesktopNativeRuntime.Payload payload, List<String> command) throws NoWhenBranchMatchedException, InterruptedException, IOException {
        ProcessBuilder processBuilder = new ProcessBuilder(command).redirectErrorStream(true);
        Map<String, String> mapEnvironment = processBuilder.environment();
        Intrinsics.checkNotNullExpressionValue(mapEnvironment, "environment(...)");
        payload.configureProcessEnvironment(mapEnvironment);
        Process process = processBuilder.start();
        ByteArrayOutputStream outputBuffer = new ByteArrayOutputStream();
        Thread outputReader = ThreadsKt.thread$default(true, true, (ClassLoader) null, "kawaii-native-process-output", 0, () -> {
            return runNativeProcess$lambda$0(r5, r6);
        }, 20, (Object) null);
        if (!process.waitFor(NATIVE_PROCESS_TIMEOUT_MINUTES, TimeUnit.MINUTES)) {
            process.destroyForcibly();
            outputReader.join(5000L);
            throw new IOException("La herramienta multimedia excedió el tiempo máximo");
        }
        outputReader.join(5000L);
        String output = outputBuffer.toString(Charsets.UTF_8);
        int iExitValue = process.exitValue();
        Intrinsics.checkNotNull(output);
        return new NativeProcessResult(iExitValue, output);
    }

    private static final Unit runNativeProcess$lambda$0(Process $process, ByteArrayOutputStream $outputBuffer) {
        InputStream inputStream = $process.getInputStream();
        try {
            InputStream input = inputStream;
            Intrinsics.checkNotNull(input);
            ByteStreamsKt.copyTo$default(input, $outputBuffer, 0, 2, (Object) null);
            Unit unit = Unit.INSTANCE;
            CloseableKt.closeFinally(inputStream, (Throwable) null);
            return Unit.INSTANCE;
        } catch (Throwable th) {
            CloseableKt.closeFinally(inputStream, (Throwable) null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0061  */
    private static void cleanupSuccessfulDownload(String downloadId, File keep) {
        boolean z;
        File downloadDir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        for (File candidate : FilesKt.walkBottomUp(downloadDir)) {
            if (!Intrinsics.areEqual(candidate, downloadDir) && !Intrinsics.areEqual(candidate.getAbsoluteFile(), keep.getAbsoluteFile())) {
                if (candidate.isDirectory()) {
                    File[] fileArrListFiles = candidate.listFiles();
                    if (fileArrListFiles == null) {
                        z = true;
                    } else if (fileArrListFiles.length == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        candidate.delete();
                    }
                } else {
                    candidate.delete();
                }
            }
        }
    }

    private static void atomicMove(File source, File target) throws IOException {
        File parentFile = target.getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
        }
        try {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (AtomicMoveNotSupportedException unused) {
            Files.move(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);
        }
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\u0005J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$NativeProcessResult;", "", "exitCode", "", "output", "", "<init>", "(ILjava/lang/String;)V", "getExitCode", "()I", "getOutput", "()Ljava/lang/String;", "userFacingError", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class NativeProcessResult {
        private final int exitCode;
        private final String output;

        private int component1() {
            return this.exitCode;
        }

        private String component2() {
            return this.output;
        }

        private static NativeProcessResult copy(int exitCode, String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            return new NativeProcessResult(exitCode, output);
        }

        public final String toString() {
            return "NativeProcessResult(exitCode=" + this.exitCode + ", output=" + this.output + ")";
        }

        public final int hashCode() {
            return (Integer.hashCode(this.exitCode) * 31) + this.output.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof NativeProcessResult)) {
                return false;
            }
            NativeProcessResult nativeProcessResult = (NativeProcessResult) other;
            return this.exitCode == nativeProcessResult.exitCode && Intrinsics.areEqual(this.output, nativeProcessResult.output);
        }

        public NativeProcessResult(int exitCode, String output) {
            Intrinsics.checkNotNullParameter(output, "output");
            this.exitCode = exitCode;
            this.output = output;
        }

        public final int getExitCode() {
            return this.exitCode;
        }

        public final String getOutput() {
            return this.output;
        }

        public final String userFacingError() {
            String strTake;
            String str = (String) SequencesKt.lastOrNull(SequencesKt.filter(SequencesKt.map(StringsKt.lineSequence(this.output), HlsDownloader$NativeProcessResult$userFacingError$1.INSTANCE), HlsDownloader$NativeProcessResult$userFacingError$2.INSTANCE));
            if (str != null && (strTake = StringsKt.take(str, 300)) != null) {
                return strTake;
            }
            return "FFmpeg terminó con código " + this.exitCode;
        }

        private static /* synthetic */ NativeProcessResult copy$default$7269b3d1(NativeProcessResult nativeProcessResult, int i, String str, int i2) {
            if ((i2 & 1) != 0) {
                i = nativeProcessResult.exitCode;
            }
            if ((i2 & 2) != 0) {
                str = nativeProcessResult.output;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "output");
            return new NativeProcessResult(i, str2);
        }
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$MediaValidation.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000e\u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0013"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$MediaValidation;", "", "isValid", "", "reason", "", "<init>", "(ZLjava/lang/String;)V", "()Z", "getReason", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class MediaValidation {
        private final boolean isValid;
        private final String reason;

        private boolean component1() {
            return this.isValid;
        }

        private String component2() {
            return this.reason;
        }

        private static MediaValidation copy(boolean isValid, String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            return new MediaValidation(isValid, reason);
        }

        public final String toString() {
            return "MediaValidation(isValid=" + this.isValid + ", reason=" + this.reason + ")";
        }

        public final int hashCode() {
            return (Boolean.hashCode(this.isValid) * 31) + this.reason.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof MediaValidation)) {
                return false;
            }
            MediaValidation mediaValidation = (MediaValidation) other;
            return this.isValid == mediaValidation.isValid && Intrinsics.areEqual(this.reason, mediaValidation.reason);
        }

        public MediaValidation(boolean isValid, String reason) {
            Intrinsics.checkNotNullParameter(reason, "reason");
            this.isValid = isValid;
            this.reason = reason;
        }

        public final boolean isValid() {
            return this.isValid;
        }

        public final String getReason() {
            return this.reason;
        }

        private static /* synthetic */ MediaValidation copy$default$2e936700(MediaValidation mediaValidation, boolean z, String str, int i) {
            if ((i & 1) != 0) {
                z = mediaValidation.isValid;
            }
            if ((i & 2) != 0) {
                str = mediaValidation.reason;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "reason");
            return new MediaValidation(z, str2);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x01e1 A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:11:0x0065, B:12:0x00a6, B:14:0x00b0, B:15:0x00e5, B:22:0x01d2, B:24:0x01e1, B:26:0x020b, B:29:0x021b, B:36:0x02a5, B:21:0x01cb, B:35:0x029e), top: B:46:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x020b A[Catch: Exception -> 0x02ad, TryCatch #0 {Exception -> 0x02ad, blocks: (B:11:0x0065, B:12:0x00a6, B:14:0x00b0, B:15:0x00e5, B:22:0x01d2, B:24:0x01e1, B:26:0x020b, B:29:0x021b, B:36:0x02a5, B:21:0x01cb, B:35:0x029e), top: B:46:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x021b A[Catch: Exception -> 0x02ad, TRY_LEAVE, TryCatch #0 {Exception -> 0x02ad, blocks: (B:11:0x0065, B:12:0x00a6, B:14:0x00b0, B:15:0x00e5, B:22:0x01d2, B:24:0x01e1, B:26:0x020b, B:29:0x021b, B:36:0x02a5, B:21:0x01cb, B:35:0x029e), top: B:46:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0277  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object fetchPlaylist(String url, Map<String, String> map, StreamingResourceKind kind, Continuation<? super String> continuation) {
        C00941 c00941;
        String str;
        Object objBodyAsText$default;
        Object objExecute;
        HttpResponse response;
        BaseLogger this_$iv$iv;
        if (continuation instanceof C00941) {
            C00941 c00942 = (C00941) continuation;
            c00941 = c00942;
            if ((c00942.label & Integer.MIN_VALUE) != 0) {
                c00941.label -= Integer.MIN_VALUE;
            } else {
                c00941 = new C00941(continuation);
            }
        } else {
            c00941 = new C00941(continuation);
        }
        Object $result = c00941.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c00941.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpClient $this$get$iv = this.httpClient;
                    HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, url);
                    for (Map.Entry<String, String> entry : StreamingRequestPolicy.INSTANCE.downloadHeaders(url, kind, map, StreamingClientProfile.MOBILE).entrySet()) {
                        String name = entry.getKey();
                        String value = entry.getValue();
                        UtilsKt.header(httpRequestBuilder, name, value);
                    }
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, $this$get$iv);
                    C00941 c00943 = c00941;
                    c00943.L$0 = url;
                    c00941.L$1 = SpillingKt.nullOutSpilledVariable(map);
                    c00941.L$2 = SpillingKt.nullOutSpilledVariable(kind);
                    c00941.L$3 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00941.L$4 = SpillingKt.nullOutSpilledVariable(url);
                    c00941.L$5 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00941.L$6 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00941.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c00941.L$8 = SpillingKt.nullOutSpilledVariable($this$get$iv);
                    c00941.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c00941.label = 1;
                    objExecute = httpStatement.execute(c00943);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    response = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        this_$iv$iv = baseLogger;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            return null;
                        }
                        String str2 = "Playlist rejected with HTTP " + response.getStatus().getValue();
                        return null;
                    }
                    c00941.L$0 = url;
                    c00941.L$1 = SpillingKt.nullOutSpilledVariable(map);
                    c00941.L$2 = SpillingKt.nullOutSpilledVariable(kind);
                    c00941.L$3 = SpillingKt.nullOutSpilledVariable(response);
                    c00941.L$4 = null;
                    c00941.L$5 = null;
                    c00941.L$6 = null;
                    c00941.L$7 = null;
                    c00941.L$8 = null;
                    c00941.L$9 = null;
                    c00941.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, c00941, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objBodyAsText$default;
                    return str;
                case 1:
                    kind = (StreamingResourceKind) c00941.L$2;
                    map = (Map) c00941.L$1;
                    url = (String) c00941.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    response = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(response.getStatus())) {
                        BaseLogger baseLogger2 = this.log;
                        baseLogger2.getTag();
                        this_$iv$iv = baseLogger2;
                        if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                            return null;
                        }
                        String str3 = "Playlist rejected with HTTP " + response.getStatus().getValue();
                        return null;
                    }
                    c00941.L$0 = url;
                    c00941.L$1 = SpillingKt.nullOutSpilledVariable(map);
                    c00941.L$2 = SpillingKt.nullOutSpilledVariable(kind);
                    c00941.L$3 = SpillingKt.nullOutSpilledVariable(response);
                    c00941.L$4 = null;
                    c00941.L$5 = null;
                    c00941.L$6 = null;
                    c00941.L$7 = null;
                    c00941.L$8 = null;
                    c00941.L$9 = null;
                    c00941.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, c00941, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = (String) objBodyAsText$default;
                    return str;
                case 2:
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    str = (String) objBodyAsText$default;
                    return str;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            BaseLogger baseLogger3 = this.log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv2 = baseLogger3;
            if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Error) <= 0) {
                String str4 = "Failed to fetch playlist: " + StringsKt.take(url, 80);
            }
            str = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static /* synthetic */ Object fetchPlaylist$default$3de6c8af(HlsDownloader hlsDownloader, String str, Map map, StreamingResourceKind streamingResourceKind, Continuation continuation, int i) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        return hlsDownloader.fetchPlaylist(str, map, streamingResourceKind, continuation);
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsVariant.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0007HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsVariant;", "", "url", "", "bandwidth", "", "height", "", "<init>", "(Ljava/lang/String;JI)V", "getUrl", "()Ljava/lang/String;", "getBandwidth", "()J", "getHeight", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class HlsVariant {
        private final String url;
        private final long bandwidth;
        private final int height;

        private String component1() {
            return this.url;
        }

        private long component2() {
            return this.bandwidth;
        }

        private int component3() {
            return this.height;
        }

        private static HlsVariant copy(String url, long bandwidth, int height) {
            Intrinsics.checkNotNullParameter(url, "url");
            return new HlsVariant(url, bandwidth, height);
        }

        public final String toString() {
            String str = this.url;
            long j = this.bandwidth;
            int i = this.height;
            return "HlsVariant(url=" + str + ", bandwidth=" + j + ", height=" + str + ")";
        }

        public final int hashCode() {
            return (((this.url.hashCode() * 31) + Long.hashCode(this.bandwidth)) * 31) + Integer.hashCode(this.height);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HlsVariant)) {
                return false;
            }
            HlsVariant hlsVariant = (HlsVariant) other;
            return Intrinsics.areEqual(this.url, hlsVariant.url) && this.bandwidth == hlsVariant.bandwidth && this.height == hlsVariant.height;
        }

        public HlsVariant(String url, long bandwidth, int height) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.url = url;
            this.bandwidth = bandwidth;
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

        private static /* synthetic */ HlsVariant copy$default$6b6f31e5(HlsVariant hlsVariant, String str, long j, int i, int i2) {
            if ((i2 & 1) != 0) {
                str = hlsVariant.url;
            }
            if ((i2 & 2) != 0) {
                j = hlsVariant.bandwidth;
            }
            if ((i2 & 4) != 0) {
                i = hlsVariant.height;
            }
            String str2 = str;
            Intrinsics.checkNotNullParameter(str2, "url");
            return new HlsVariant(str2, j, i);
        }
    }

    /* JADX INFO: compiled from: HlsDownloader.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsMediaPlaylist.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0003¢\u0006\u0002\u0010\u0015J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\u000f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003JC\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\r¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/HlsDownloader$HlsMediaPlaylist;", "", "sourceUrl", "", "originalLines", "", "segmentUrls", "auxiliaryUrls", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getSourceUrl", "()Ljava/lang/String;", "getOriginalLines", "()Ljava/util/List;", "getSegmentUrls", "getAuxiliaryUrls", "allResourceUrls", "getAllResourceUrls", "segmentProgress", "", "resourceUrl", "(Ljava/lang/String;)Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class HlsMediaPlaylist {
        private final String sourceUrl;
        private final List<String> originalLines;
        private final List<String> segmentUrls;
        private final List<String> auxiliaryUrls;
        private final List<String> allResourceUrls;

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

        private static HlsMediaPlaylist copy(String sourceUrl, List<String> originalLines, List<String> segmentUrls, List<String> auxiliaryUrls) {
            Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
            Intrinsics.checkNotNullParameter(originalLines, "originalLines");
            Intrinsics.checkNotNullParameter(segmentUrls, "segmentUrls");
            Intrinsics.checkNotNullParameter(auxiliaryUrls, "auxiliaryUrls");
            return new HlsMediaPlaylist(sourceUrl, originalLines, segmentUrls, auxiliaryUrls);
        }

        public final String toString() {
            return "HlsMediaPlaylist(sourceUrl=" + this.sourceUrl + ", originalLines=" + this.originalLines + ", segmentUrls=" + this.segmentUrls + ", auxiliaryUrls=" + this.auxiliaryUrls + ")";
        }

        public final int hashCode() {
            return (((((this.sourceUrl.hashCode() * 31) + this.originalLines.hashCode()) * 31) + this.segmentUrls.hashCode()) * 31) + this.auxiliaryUrls.hashCode();
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HlsMediaPlaylist)) {
                return false;
            }
            HlsMediaPlaylist hlsMediaPlaylist = (HlsMediaPlaylist) other;
            return Intrinsics.areEqual(this.sourceUrl, hlsMediaPlaylist.sourceUrl) && Intrinsics.areEqual(this.originalLines, hlsMediaPlaylist.originalLines) && Intrinsics.areEqual(this.segmentUrls, hlsMediaPlaylist.segmentUrls) && Intrinsics.areEqual(this.auxiliaryUrls, hlsMediaPlaylist.auxiliaryUrls);
        }

        public HlsMediaPlaylist(String sourceUrl, List<String> list, List<String> list2, List<String> list3) {
            Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
            Intrinsics.checkNotNullParameter(list, "originalLines");
            Intrinsics.checkNotNullParameter(list2, "segmentUrls");
            Intrinsics.checkNotNullParameter(list3, "auxiliaryUrls");
            this.sourceUrl = sourceUrl;
            this.originalLines = list;
            this.segmentUrls = list2;
            this.auxiliaryUrls = list3;
            this.allResourceUrls = CollectionsKt.distinct(CollectionsKt.plus(this.auxiliaryUrls, this.segmentUrls));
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

        public final Integer segmentProgress(String resourceUrl) {
            Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
            int index = this.segmentUrls.indexOf(resourceUrl);
            if (index >= 0) {
                return Integer.valueOf(index + 1);
            }
            return null;
        }

        private static /* synthetic */ HlsMediaPlaylist copy$default$57e6d27(HlsMediaPlaylist hlsMediaPlaylist, String str, List list, List list2, List list3, int i) {
            if ((i & 1) != 0) {
                str = hlsMediaPlaylist.sourceUrl;
            }
            if ((i & 2) != 0) {
                list = hlsMediaPlaylist.originalLines;
            }
            if ((i & 4) != 0) {
                list2 = hlsMediaPlaylist.segmentUrls;
            }
            if ((i & 8) != 0) {
                list3 = hlsMediaPlaylist.auxiliaryUrls;
            }
            String str2 = str;
            List list4 = list;
            List list5 = list2;
            List list6 = list3;
            Intrinsics.checkNotNullParameter(str2, "sourceUrl");
            Intrinsics.checkNotNullParameter(list4, "originalLines");
            Intrinsics.checkNotNullParameter(list5, "segmentUrls");
            Intrinsics.checkNotNullParameter(list6, "auxiliaryUrls");
            return new HlsMediaPlaylist(str2, list4, list5, list6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x006c  */
    /* JADX WARN: Code duplicated, block: B:33:0x00d7  */
    public static int countDownloadedSegments(String downloadId) {
        int i;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(downloadId, "downloadId");
        File dir = DesktopAppDirs.INSTANCE.downloadDir(downloadId);
        if (!dir.exists()) {
            return 0;
        }
        Sequence<File> $this$count$iv = FilesKt.walkTopDown(DesktopAppDirs.INSTANCE.segmentsDir(downloadId));
        int count$iv = 0;
        for (File it : $this$count$iv) {
            if (it.isFile()) {
                String name = it.getName();
                Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                if (StringsKt.endsWith$default(name, ".part", false, 2, (Object) null) || it.length() <= 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            if (z2) {
                count$iv++;
                if (count$iv < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
        }
        int stableSegments = count$iv;
        File[] fileArrListFiles = dir.listFiles();
        if (fileArrListFiles == null) {
            i = 0;
        } else {
            int count$iv2 = 0;
            for (File it2 : fileArrListFiles) {
                String name2 = it2.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt.startsWith$default(name2, "seg_", false, 2, (Object) null)) {
                    String name3 = it2.getName();
                    Intrinsics.checkNotNullExpressionValue(name3, "getName(...)");
                    if (!StringsKt.endsWith$default(name3, ".ts", false, 2, (Object) null) || it2.length() <= 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                } else {
                    z = false;
                }
                if (z) {
                    count$iv2++;
                }
            }
            i = count$iv2;
        }
        int legacySegments = i;
        return stableSegments + legacySegments;
    }

    private static final String writeLocalPlaylist$lambda$0(HlsDownloader this$0, String $downloadId, String resourceUrl) {
        Intrinsics.checkNotNullParameter(resourceUrl, "resourceUrl");
        return FilesKt.getInvariantSeparatorsPath(FilesKt.relativeTo(DesktopAppDirs.INSTANCE.segmentFile($downloadId, HlsResumePolicyKt.stableHlsSegmentKey(resourceUrl)), DesktopAppDirs.INSTANCE.downloadDir($downloadId)));
    }
}
