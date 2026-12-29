package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.network.StreamingRequestPolicy;
import com.fleeksoft.ksoup.Ksoup;
import com.fleeksoft.ksoup.nodes.Element;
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
import java.net.SocketTimeoutException;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: LuluStreamExtractor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0011"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "M3U8_PACKED_REGEX", "Lkotlin/text/Regex;", "M3U8_DIRECT_REGEX", "USER_AGENT", "", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nLuluStreamExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LuluStreamExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,102:1\n71#2,2:103\n73#2:114\n71#2,2:125\n73#2:136\n71#2,2:137\n73#2:148\n31#3,9:105\n31#3,9:127\n31#3,9:139\n595#4:115\n377#4:116\n596#4,2:117\n598#4:121\n201#4,2:122\n42#4:124\n221#5,2:119\n*S KotlinDebug\n*F\n+ 1 LuluStreamExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor\n*L\n38#1:103,2\n38#1:114\n83#1:125,2\n83#1:136\n93#1:137,2\n93#1:148\n38#1:105,9\n83#1:127,9\n93#1:139,9\n41#1:115\n41#1:116\n41#1:117,2\n41#1:121\n41#1:122,2\n41#1:124\n42#1:119,2\n*E\n"})
public final class LuluStreamExtractor {
    public static final LuluStreamExtractor INSTANCE = new LuluStreamExtractor();
    private static final Logger log = Logger.Companion.withTag("LuluStreamExtractor");
    private static final Regex M3U8_PACKED_REGEX = new Regex("file.\"(.*?m3u8.*?)\"");
    private static final Regex M3U8_DIRECT_REGEX = new Regex("file:\"(https://.*?\\.m3u8[^\"]*)\"");
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.LuluStreamExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: LuluStreamExtractor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor$extract$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "LuluStreamExtractor.kt", l = {124, 63}, nl = {123, 66}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, n = {"embedUrl", "httpClient", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "embedUrl", "httpClient", "response"}, m = "extract", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.LuluStreamExtractor", v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return LuluStreamExtractor.this.extract(null, null, (Continuation) this);
        }
    }

    private LuluStreamExtractor() {
    }

    /* JADX WARN: Code duplicated, block: B:34:0x020a  */
    /* JADX WARN: Code duplicated, block: B:36:0x021a  */
    /* JADX WARN: Code duplicated, block: B:38:0x022a  */
    /* JADX WARN: Code duplicated, block: B:40:0x0244  */
    /* JADX WARN: Code duplicated, block: B:42:0x0295  */
    /* JADX WARN: Code duplicated, block: B:47:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:49:0x02db  */
    /* JADX WARN: Code duplicated, block: B:52:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:54:0x0315  */
    /* JADX WARN: Code duplicated, block: B:56:0x0323  */
    /* JADX WARN: Code duplicated, block: B:73:0x039d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:? A[LOOP:1: B:50:0x02f1->B:74:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v111, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    public final Object extract(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objBodyAsText$default;
        Object objExecute;
        String body;
        Iterator it;
        String data;
        MatchResult directMatch;
        String unpacked;
        MatchResult match;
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
        ?? r0 = anonymousClass1.label;
        try {
            switch (r0) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    BaseLogger baseLogger = log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, embedUrl);
                    ExtractorConstants extractorConstants = ExtractorConstants.INSTANCE;
                    for (Map.Entry entry : ExtractorConstants.legacyExtractorHeaderNames(StreamingRequestPolicy.embedHeaders$default$5b8b2a4(StreamingRequestPolicy.INSTANCE, null, false, null, 4)).entrySet()) {
                        String k = (String) entry.getKey();
                        String v = (String) entry.getValue();
                        UtilsKt.header(httpRequestBuilder, k, v);
                    }
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = embedUrl;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(embedUrl);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    anonymousClass1.label = 1;
                    objExecute = httpStatement.execute(anonymousClass3);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0 = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(r0.getStatus())) {
                        return Intrinsics.areEqual(r0.getStatus(), HttpStatusCode.Companion.getNotFound()) ? new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found") : new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + r0.getStatus().getValue());
                    }
                    anonymousClass1.L$0 = embedUrl;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable((Object) r0);
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) r0, (Charset) null, anonymousClass1, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    body = (String) objBodyAsText$default;
                    if (StringsKt.contains$default(body, "File is no longer", false, 2, (Object) null)) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                    }
                    it = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).select("script").iterator();
                    while (it.hasNext()) {
                        data = ((Element) it.next()).data();
                        JsUnpacker jsUnpacker = JsUnpacker.INSTANCE;
                        if (JsUnpacker.detect(data)) {
                            JsUnpacker jsUnpacker2 = JsUnpacker.INSTANCE;
                            unpacked = JsUnpacker.unpack(data);
                            if (unpacked != null && (match = Regex.find$default(M3U8_PACKED_REGEX, unpacked, 0, 2, (Object) null)) != null) {
                                String url = StringsKt.trim((String) match.getGroupValues().get(1)).toString();
                                BaseLogger baseLogger2 = log;
                                baseLogger2.getTag();
                                BaseLogger this_$iv$iv2 = baseLogger2;
                                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                                return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, embedUrl));
                            }
                        }
                        directMatch = Regex.find$default(M3U8_DIRECT_REGEX, data, 0, 2, (Object) null);
                        if (directMatch != null) {
                            String url2 = (String) directMatch.getGroupValues().get(1);
                            BaseLogger baseLogger3 = log;
                            baseLogger3.getTag();
                            BaseLogger this_$iv$iv3 = baseLogger3;
                            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            return new ExtractionResult.Success(url2, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url2, embedUrl));
                        }
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in page");
                case 1:
                    httpClient = (HttpClient) anonymousClass1.L$1;
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    r0 = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(r0.getStatus())) {
                        if (Intrinsics.areEqual(r0.getStatus(), HttpStatusCode.Companion.getNotFound())) {
                        }
                    }
                    anonymousClass1.L$0 = embedUrl;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable((Object) r0);
                    anonymousClass1.L$3 = null;
                    anonymousClass1.L$4 = null;
                    anonymousClass1.L$5 = null;
                    anonymousClass1.L$6 = null;
                    anonymousClass1.L$7 = null;
                    anonymousClass1.L$8 = null;
                    anonymousClass1.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) r0, (Charset) null, anonymousClass1, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    body = (String) objBodyAsText$default;
                    if (StringsKt.contains$default(body, "File is no longer", false, 2, (Object) null)) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                    }
                    it = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).select("script").iterator();
                    while (it.hasNext()) {
                        data = ((Element) it.next()).data();
                        JsUnpacker jsUnpacker3 = JsUnpacker.INSTANCE;
                        if (JsUnpacker.detect(data)) {
                            JsUnpacker jsUnpacker4 = JsUnpacker.INSTANCE;
                            unpacked = JsUnpacker.unpack(data);
                            if (unpacked != null) {
                                String url3 = StringsKt.trim((String) match.getGroupValues().get(1)).toString();
                                BaseLogger baseLogger4 = log;
                                baseLogger4.getTag();
                                BaseLogger this_$iv$iv4 = baseLogger4;
                                this_$iv$iv4.getConfig().getMinSeverity().compareTo(Severity.Debug);
                                return new ExtractionResult.Success(url3, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url3, embedUrl));
                            }
                        }
                        directMatch = Regex.find$default(M3U8_DIRECT_REGEX, data, 0, 2, (Object) null);
                        if (directMatch != null) {
                            String url4 = (String) directMatch.getGroupValues().get(1);
                            BaseLogger baseLogger5 = log;
                            baseLogger5.getTag();
                            BaseLogger this_$iv$iv5 = baseLogger5;
                            this_$iv$iv5.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            return new ExtractionResult.Success(url4, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url4, embedUrl));
                        }
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in page");
                case 2:
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    body = (String) objBodyAsText$default;
                    if (StringsKt.contains$default(body, "File is no longer", false, 2, (Object) null)) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                    }
                    it = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).select("script").iterator();
                    while (it.hasNext()) {
                        data = ((Element) it.next()).data();
                        JsUnpacker jsUnpacker5 = JsUnpacker.INSTANCE;
                        if (JsUnpacker.detect(data)) {
                            JsUnpacker jsUnpacker6 = JsUnpacker.INSTANCE;
                            unpacked = JsUnpacker.unpack(data);
                            if (unpacked != null) {
                                String url5 = StringsKt.trim((String) match.getGroupValues().get(1)).toString();
                                BaseLogger baseLogger6 = log;
                                baseLogger6.getTag();
                                BaseLogger this_$iv$iv6 = baseLogger6;
                                this_$iv$iv6.getConfig().getMinSeverity().compareTo(Severity.Debug);
                                return new ExtractionResult.Success(url5, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url5, embedUrl));
                            }
                        }
                        directMatch = Regex.find$default(M3U8_DIRECT_REGEX, data, 0, 2, (Object) null);
                        if (directMatch != null) {
                            String url6 = (String) directMatch.getGroupValues().get(1);
                            BaseLogger baseLogger7 = log;
                            baseLogger7.getTag();
                            BaseLogger this_$iv$iv7 = baseLogger7;
                            this_$iv$iv7.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            return new ExtractionResult.Success(url6, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url6, embedUrl));
                        }
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in page");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (SocketTimeoutException e) {
            return new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout: " + e.getMessage());
        } catch (CancellationException e2) {
            throw r0;
        } catch (Exception e3) {
            return ExtractionResultKt.classifyNetworkError(r0);
        }
    }
}
