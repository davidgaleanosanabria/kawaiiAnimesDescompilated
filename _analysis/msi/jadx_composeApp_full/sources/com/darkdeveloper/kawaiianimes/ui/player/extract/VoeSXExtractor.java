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
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: VoeSXExtractor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002¨\u0006\""}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "MASKS", "", "", "M3U8_URL_REGEX", "Lkotlin/text/Regex;", "USER_AGENT", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryExtractFromSources", "body", "tryExtractFromJsonScript", "tryExtractFromVarSource", "tryExtractFromMKGMa", "decodeConfig", "Lkotlinx/serialization/json/JsonObject;", "obfuscated", "rot13", "s", "applyMask", "shiftCharacters", "offset", "", "decodeBase64String", "encoded", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nVoeSXExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoeSXExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,257:1\n71#2,2:258\n73#2:269\n71#2,2:280\n73#2:291\n71#2,2:292\n73#2:303\n133#2,2:304\n135#2:315\n71#2,2:316\n73#2:327\n133#2,2:328\n135#2:339\n71#2,2:340\n73#2:351\n71#2,2:352\n73#2:363\n133#2,2:364\n135#2:375\n31#3,9:260\n31#3,9:282\n31#3,9:294\n31#3,9:306\n31#3,9:318\n31#3,9:330\n31#3,9:342\n31#3,9:354\n31#3,9:366\n595#4:270\n377#4:271\n596#4,2:272\n598#4:276\n201#4,2:277\n42#4:279\n221#5,2:274\n*S KotlinDebug\n*F\n+ 1 VoeSXExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor\n*L\n47#1:258,2\n47#1:269\n110#1:280,2\n110#1:291\n113#1:292,2\n113#1:303\n119#1:304,2\n119#1:315\n149#1:316,2\n149#1:327\n155#1:328,2\n155#1:339\n167#1:340,2\n167#1:351\n192#1:352,2\n192#1:363\n198#1:364,2\n198#1:375\n47#1:260,9\n110#1:282,9\n113#1:294,9\n119#1:306,9\n149#1:318,9\n155#1:330,9\n167#1:342,9\n192#1:354,9\n198#1:366,9\n50#1:270\n50#1:271\n50#1:272,2\n50#1:276\n50#1:277,2\n50#1:279\n51#1:274,2\n*E\n"})
public final class VoeSXExtractor {
    public static final VoeSXExtractor INSTANCE = new VoeSXExtractor();
    private static final Logger log = Logger.Companion.withTag("VoeSXExtractor");
    private static final List<String> MASKS = CollectionsKt.listOf(new String[]{"@$", "^^", "~@", "%?", "*~", "!!", "#&"});
    private static final Regex M3U8_URL_REGEX = new Regex("https?://[^\\s\"']+\\.m3u8[^\\s\"']*");
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.VoeSXExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: VoeSXExtractor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor$extract$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "VoeSXExtractor.kt", l = {279, 70}, nl = {278, 73}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, n = {"embedUrl", "httpClient", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "embedUrl", "httpClient", "response"}, m = "extract", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.VoeSXExtractor", v = 2)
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
            return VoeSXExtractor.this.extract(null, null, (Continuation) this);
        }
    }

    private VoeSXExtractor() {
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0206  */
    /* JADX WARN: Code duplicated, block: B:33:0x0216  */
    /* JADX WARN: Code duplicated, block: B:35:0x0226  */
    /* JADX WARN: Code duplicated, block: B:37:0x0240  */
    /* JADX WARN: Code duplicated, block: B:39:0x0291  */
    /* JADX WARN: Code duplicated, block: B:44:0x02c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:45:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x02d3 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:48:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:50:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:51:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:53:0x0314  */
    /* JADX WARN: Code duplicated, block: B:55:0x0326  */
    /* JADX WARN: Code duplicated, block: B:59:0x036e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:60:0x036f  */
    /* JADX WARN: Code duplicated, block: B:62:0x037c A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x037d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v87, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    public final Object extract(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objBodyAsText$default;
        Object objExecute;
        String body;
        ExtractionResult extractionResultTryExtractFromSources;
        ExtractionResult extractionResultTryExtractFromJsonScript;
        MatchResult matchResultFind$default;
        String str;
        ExtractionResult.Success success;
        ExtractionResult extractionResultTryExtractFromMKGMa;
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
                    extractionResultTryExtractFromSources = tryExtractFromSources(body, embedUrl);
                    if (extractionResultTryExtractFromSources != null) {
                        return extractionResultTryExtractFromSources;
                    }
                    extractionResultTryExtractFromJsonScript = tryExtractFromJsonScript(body, embedUrl);
                    if (extractionResultTryExtractFromJsonScript != null) {
                        return extractionResultTryExtractFromJsonScript;
                    }
                    String str2 = embedUrl;
                    matchResultFind$default = Regex.find$default(new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'"), body, 0, 2, (Object) null);
                    if (matchResultFind$default == null) {
                        success = null;
                    } else {
                        str = (String) matchResultFind$default.getGroupValues().get(1);
                        if (!StringsKt.isBlank(str) || StringsKt.contains$default(str, "test-videos.co.uk", false, 2, (Object) null)) {
                            success = null;
                        } else {
                            BaseLogger baseLogger2 = log;
                            baseLogger2.getTag();
                            baseLogger2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                            success = new ExtractionResult.Success(str, ExtractorConstants.INSTANCE.buildPlaybackHeaders(str, str2));
                        }
                    }
                    if (success != null) {
                        return success;
                    }
                    extractionResultTryExtractFromMKGMa = tryExtractFromMKGMa(body, embedUrl);
                    if (extractionResultTryExtractFromMKGMa != null) {
                        return extractionResultTryExtractFromMKGMa;
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No se encontró stream URL en la página");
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
                    extractionResultTryExtractFromSources = tryExtractFromSources(body, embedUrl);
                    if (extractionResultTryExtractFromSources != null) {
                        return extractionResultTryExtractFromSources;
                    }
                    extractionResultTryExtractFromJsonScript = tryExtractFromJsonScript(body, embedUrl);
                    if (extractionResultTryExtractFromJsonScript != null) {
                        return extractionResultTryExtractFromJsonScript;
                    }
                    String str3 = embedUrl;
                    matchResultFind$default = Regex.find$default(new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'"), body, 0, 2, (Object) null);
                    if (matchResultFind$default == null) {
                        success = null;
                    } else {
                        str = (String) matchResultFind$default.getGroupValues().get(1);
                        if (StringsKt.isBlank(str)) {
                            success = null;
                        } else {
                            success = null;
                        }
                    }
                    if (success != null) {
                        return success;
                    }
                    extractionResultTryExtractFromMKGMa = tryExtractFromMKGMa(body, embedUrl);
                    if (extractionResultTryExtractFromMKGMa != null) {
                        return extractionResultTryExtractFromMKGMa;
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No se encontró stream URL en la página");
                case 2:
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    body = (String) objBodyAsText$default;
                    extractionResultTryExtractFromSources = tryExtractFromSources(body, embedUrl);
                    if (extractionResultTryExtractFromSources != null) {
                        return extractionResultTryExtractFromSources;
                    }
                    extractionResultTryExtractFromJsonScript = tryExtractFromJsonScript(body, embedUrl);
                    if (extractionResultTryExtractFromJsonScript != null) {
                        return extractionResultTryExtractFromJsonScript;
                    }
                    String str4 = embedUrl;
                    matchResultFind$default = Regex.find$default(new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'"), body, 0, 2, (Object) null);
                    if (matchResultFind$default == null) {
                        success = null;
                    } else {
                        str = (String) matchResultFind$default.getGroupValues().get(1);
                        if (StringsKt.isBlank(str)) {
                            success = null;
                        } else {
                            success = null;
                        }
                    }
                    if (success != null) {
                        return success;
                    }
                    extractionResultTryExtractFromMKGMa = tryExtractFromMKGMa(body, embedUrl);
                    if (extractionResultTryExtractFromMKGMa != null) {
                        return extractionResultTryExtractFromMKGMa;
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No se encontró stream URL en la página");
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (SocketTimeoutException e) {
            return new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout: " + e.getMessage());
        } catch (Exception e2) {
            return ExtractionResultKt.classifyNetworkError(r0);
        }
    }

    private final ExtractionResult tryExtractFromSources(String body, String embedUrl) {
        ExtractionResult.Success success;
        String hls;
        ExtractionResult.Success success2;
        int idx = StringsKt.indexOf$default(body, "var sources =", 0, false, 6, (Object) null);
        if (idx < 0) {
            return null;
        }
        try {
            int jsonStart = idx + "var sources =".length();
            int jsonEnd = StringsKt.indexOf$default(body, ';', jsonStart, false, 4, (Object) null);
            if (jsonEnd < 0) {
                return null;
            }
            String strSubstring = body.substring(jsonStart, jsonEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String jsonStr = StringsKt.trim(strSubstring).toString();
            JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(jsonStr)).get("hls");
            if (jsonElement == null) {
                return null;
            }
            JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
            if (jsonPrimitive == null || (hls = jsonPrimitive.getContent()) == null) {
                return null;
            }
            if (hls.length() == 0) {
                return null;
            }
            String decoded = decodeBase64String(hls);
            if (!(decoded.length() > 0) || !M3U8_URL_REGEX.containsMatchIn(decoded)) {
                if (M3U8_URL_REGEX.containsMatchIn(hls)) {
                    BaseLogger baseLogger = log;
                    baseLogger.getTag();
                    BaseLogger this_$iv$iv = baseLogger;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    success2 = new ExtractionResult.Success(hls, ExtractorConstants.INSTANCE.buildPlaybackHeaders(hls, embedUrl));
                } else {
                    success2 = null;
                }
            } else {
                BaseLogger baseLogger2 = log;
                baseLogger2.getTag();
                BaseLogger this_$iv$iv2 = baseLogger2;
                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                success2 = new ExtractionResult.Success(decoded, ExtractorConstants.INSTANCE.buildPlaybackHeaders(decoded, embedUrl));
            }
            success = success2;
        } catch (Exception e) {
            BaseLogger baseLogger3 = log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Warn);
            success = null;
        }
        return success;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0052  */
    /* JADX WARN: Code duplicated, block: B:33:0x00fa  */
    private final ExtractionResult tryExtractFromJsonScript(String body, String embedUrl) {
        ExtractionResult.Success success;
        String str;
        String content;
        ExtractionResult.Success success2;
        String content2;
        try {
            Element elementSelectFirst = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).selectFirst("script[type=application/json]");
            if (elementSelectFirst == null) {
                return null;
            }
            String rawData = elementSelectFirst.data();
            if (StringsKt.isBlank(rawData)) {
                return null;
            }
            try {
                JsonElement jsonElement = (JsonElement) CollectionsKt.firstOrNull(JsonElementKt.getJsonArray(Json.Default.parseToJsonElement(rawData)));
                if (jsonElement != null) {
                    JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                    if (jsonPrimitive != null) {
                        content2 = jsonPrimitive.getContent();
                        if (content2 == null) {
                            content2 = rawData;
                        }
                    } else {
                        content2 = rawData;
                    }
                } else {
                    content2 = rawData;
                }
                str = content2;
            } catch (Exception unused) {
                str = rawData;
            }
            String obfuscated = str;
            if (StringsKt.isBlank(obfuscated)) {
                return null;
            }
            String strRot13 = rot13(StringsKt.trim(obfuscated).toString());
            Iterator<String> it = MASKS.iterator();
            while (it.hasNext()) {
                strRot13 = StringsKt.replace$default(strRot13, it.next(), "_", false, 4, (Object) null);
            }
            JsonElement jsonElement2 = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(decodeBase64String(StringsKt.reversed(shiftCharacters(decodeBase64String(StringsKt.replace$default(strRot13, "_", "", false, 4, (Object) null)), 3)).toString()))).get("source");
            if (jsonElement2 != null) {
                JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement2);
                if (jsonPrimitive2 != null) {
                    content = jsonPrimitive2.getContent();
                } else {
                    content = null;
                }
            } else {
                content = null;
            }
            String source = content;
            String str2 = content;
            if (str2 == null || str2.length() == 0) {
                success2 = null;
            } else {
                BaseLogger baseLogger = log;
                baseLogger.getTag();
                BaseLogger this_$iv$iv = baseLogger;
                this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                success2 = new ExtractionResult.Success(source, ExtractorConstants.INSTANCE.buildPlaybackHeaders(source, embedUrl));
            }
            success = success2;
        } catch (Exception e) {
            BaseLogger baseLogger2 = log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
            success = null;
        }
        return success;
    }

    private static ExtractionResult tryExtractFromVarSource(String body, String embedUrl) {
        MatchResult matchResultFind$default = Regex.find$default(new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'"), body, 0, 2, (Object) null);
        if (matchResultFind$default == null) {
            return null;
        }
        String url = (String) matchResultFind$default.getGroupValues().get(1);
        if (StringsKt.isBlank(url) || StringsKt.contains$default(url, "test-videos.co.uk", false, 2, (Object) null)) {
            return null;
        }
        BaseLogger baseLogger = log;
        baseLogger.getTag();
        BaseLogger this_$iv$iv = baseLogger;
        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
        return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, embedUrl));
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00b9  */
    private final ExtractionResult tryExtractFromMKGMa(String body, String embedUrl) {
        String content;
        Regex mkgmaRegex = new Regex("MKGMa=\"(.*?)\"");
        try {
            Iterator it = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).select("script").iterator();
            while (it.hasNext()) {
                String data = ((Element) it.next()).data();
                MatchResult matchResultFind$default = Regex.find$default(mkgmaRegex, data, 0, 2, (Object) null);
                if (matchResultFind$default != null) {
                    String decoded = decodeBase64String(StringsKt.reversed(shiftCharacters(decodeBase64String(StringsKt.replace$default(rot13((String) matchResultFind$default.getGroupValues().get(1)), "_", "", false, 4, (Object) null)), 3)).toString());
                    JsonElement jsonElement = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(decoded)).get("source");
                    if (jsonElement != null) {
                        JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement);
                        if (jsonPrimitive != null) {
                            content = jsonPrimitive.getContent();
                        } else {
                            content = null;
                        }
                    } else {
                        content = null;
                    }
                    String source = content;
                    String str = content;
                    if (!(str == null || str.length() == 0)) {
                        BaseLogger baseLogger = log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv = baseLogger;
                        this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug);
                        return new ExtractionResult.Success(source, ExtractorConstants.INSTANCE.buildPlaybackHeaders(source, embedUrl));
                    }
                }
            }
            return null;
        } catch (Exception e) {
            BaseLogger baseLogger2 = log;
            baseLogger2.getTag();
            BaseLogger this_$iv$iv2 = baseLogger2;
            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Warn);
            return null;
        }
    }

    private final JsonObject decodeConfig(String obfuscated) {
        String t8 = decodeBase64String(StringsKt.reversed(shiftCharacters(decodeBase64String(StringsKt.replace$default(applyMask(rot13(StringsKt.trim(obfuscated).toString())), "_", "", false, 4, (Object) null)), 3)).toString());
        return JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(t8));
    }

    private static String rot13(String s) {
        StringBuilder $this$rot13_u24lambda_u240 = new StringBuilder(s.length());
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            boolean z = 'A' <= c && c < '[';
            if (z) {
                $this$rot13_u24lambda_u240.append((char) ((((c - 'A') + 13) % 26) + 65));
            } else {
                boolean z2 = 'a' <= c && c < '{';
                if (z2) {
                    $this$rot13_u24lambda_u240.append((char) ((((c - 'a') + 13) % 26) + 97));
                } else {
                    $this$rot13_u24lambda_u240.append(c);
                }
            }
        }
        return $this$rot13_u24lambda_u240.toString();
    }

    private static String applyMask(String s) {
        String result = s;
        for (String mask : MASKS) {
            result = StringsKt.replace$default(result, mask, "_", false, 4, (Object) null);
        }
        return result;
    }

    private static String shiftCharacters(String s, int offset) {
        StringBuilder $this$shiftCharacters_u24lambda_u240 = new StringBuilder(s.length());
        int length = s.length();
        for (int i = 0; i < length; i++) {
            char c = s.charAt(i);
            $this$shiftCharacters_u24lambda_u240.append((char) (c - 3));
        }
        return $this$shiftCharacters_u24lambda_u240.toString();
    }

    private static String decodeBase64String(String encoded) {
        String strDecodeToString;
        try {
            strDecodeToString = StringsKt.decodeToString(Base64.decode$default(Base64.Default, encoded, 0, 0, 6, (Object) null));
        } catch (Exception unused) {
            strDecodeToString = "";
        }
        return strDecodeToString;
    }
}
