package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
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
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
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
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* JADX INFO: compiled from: FilemoonExtractor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@¢\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0082@¢\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001d"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "", "serverEmbed", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractDeltaApi", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptPlayback", "playbackJson", "Lkotlinx/serialization/json/JsonObject;", "base64UrlDecode", "", "s", "getBaseUrl", "url", "getCodeFromUrl", "classifyHttpError", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "status", "Lio/ktor/http/HttpStatusCode;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nFilemoonExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilemoonExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n71#2,2:201\n73#2:212\n71#2,2:213\n73#2:224\n71#2,2:250\n73#2:261\n71#2,2:262\n73#2:273\n164#2,2:274\n166#2:285\n31#3,9:203\n31#3,9:215\n31#3,9:252\n31#3,9:264\n31#3,9:276\n595#4:225\n377#4:226\n596#4,2:227\n598#4:231\n201#4,2:232\n42#4:234\n221#5,2:229\n1745#6:235\n1820#6,3:236\n1745#6:239\n1820#6,3:240\n1745#6:243\n1820#6,3:244\n2133#6,3:247\n*S KotlinDebug\n*F\n+ 1 FilemoonExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor\n*L\n50#1:201,2\n50#1:212\n57#1:213,2\n57#1:224\n140#1:250,2\n140#1:261\n161#1:262,2\n161#1:273\n165#1:274,2\n165#1:285\n50#1:203,9\n57#1:215,9\n140#1:252,9\n161#1:264,9\n165#1:276,9\n60#1:225\n60#1:226\n60#1:227,2\n60#1:231\n60#1:232,2\n60#1:234\n64#1:229,2\n124#1:235\n124#1:236,3\n127#1:239\n127#1:240,3\n130#1:243\n130#1:244,3\n134#1:247,3\n*E\n"})
public final class FilemoonExtractor {
    public static final FilemoonExtractor INSTANCE = new FilemoonExtractor();
    private static final Logger log = Logger.Companion.withTag("FilemoonExtractor");

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.FilemoonExtractor$extractDeltaApi$1, reason: invalid class name */
    /* JADX INFO: compiled from: FilemoonExtractor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor$extractDeltaApi$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "FilemoonExtractor.kt", l = {234, 82}, nl = {233, 83}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5"}, n = {"embedUrl", "httpClient", "baseUrl", "code", "apiUrl", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "embedUrl", "httpClient", "baseUrl", "code", "apiUrl", "apiResponse"}, m = "extractDeltaApi", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.FilemoonExtractor", v = 2)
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
        Object L$9;
        Object L$10;
        Object L$11;
        /* synthetic */ Object result;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return FilemoonExtractor.access$extractDeltaApi(FilemoonExtractor.this, null, null, (Continuation) this);
        }
    }

    private FilemoonExtractor() {
    }

    public static final /* synthetic */ Object access$extractDeltaApi(FilemoonExtractor $this, String embedUrl, HttpClient httpClient, Continuation $completion) {
        return $this.extractDeltaApi(null, null, $completion);
    }

    public final Object extract$3b97e5(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> continuation) {
        return extractDeltaApi(embedUrl, httpClient, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlinx.serialization.json.JsonObject */
    /* JADX WARN: Code duplicated, block: B:31:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:33:0x02be  */
    /* JADX WARN: Code duplicated, block: B:35:0x02cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:39:0x0350  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v81, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    private final Object extractDeltaApi(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> continuation) throws JsonObject {
        AnonymousClass1 anonymousClass1;
        Object objBodyAsText$default;
        String apiUrl;
        String code;
        String baseUrl;
        Object objExecute;
        JsonObject apiJson;
        HttpStatusCode status;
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
                    baseUrl = getBaseUrl(embedUrl);
                    code = StringsKt.substringAfterLast$default(StringsKt.trimEnd(embedUrl, new char[]{'/'}), '/', (String) null, 2, (Object) null);
                    apiUrl = baseUrl + "/api/videos/" + code;
                    BaseLogger baseLogger2 = log;
                    baseLogger2.getTag();
                    BaseLogger this_$iv$iv2 = baseLogger2;
                    this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                    HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, apiUrl);
                    for (Map.Entry entry : ExtractorConstants.buildApiHeaders$default$1d683e03(ExtractorConstants.INSTANCE, embedUrl, getBaseUrl(embedUrl), null, 4).entrySet()) {
                        String k = (String) entry.getKey();
                        String v = (String) entry.getValue();
                        UtilsKt.header(httpRequestBuilder, k, v);
                    }
                    UtilsKt.header(httpRequestBuilder, "Cache-Control", "no-cache");
                    UtilsKt.header(httpRequestBuilder, "Pragma", "no-cache");
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, httpClient);
                    AnonymousClass1 anonymousClass3 = anonymousClass1;
                    anonymousClass3.L$0 = embedUrl;
                    anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(baseUrl);
                    anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(code);
                    anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(apiUrl);
                    anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$6 = SpillingKt.nullOutSpilledVariable(apiUrl);
                    anonymousClass1.L$7 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$8 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    anonymousClass1.L$10 = SpillingKt.nullOutSpilledVariable(httpClient);
                    anonymousClass1.L$11 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    anonymousClass1.label = 1;
                    objExecute = httpStatement.execute(anonymousClass3);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    r0 = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(r0.getStatus())) {
                        anonymousClass1.L$0 = embedUrl;
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(code);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(apiUrl);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                        anonymousClass1.L$6 = null;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.L$8 = null;
                        anonymousClass1.L$9 = null;
                        anonymousClass1.L$10 = null;
                        anonymousClass1.L$11 = null;
                        anonymousClass1.label = 2;
                        objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) r0, (Charset) null, anonymousClass1, 1, (Object) null);
                        if (objBodyAsText$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        apiJson = (String) objBodyAsText$default;
                        try {
                            apiJson = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(apiJson));
                            return decryptPlayback(apiJson, embedUrl);
                        } catch (CancellationException e) {
                            throw apiJson;
                        } catch (Exception e2) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Invalid API JSON: " + e2.getMessage());
                        }
                    }
                    status = r0.getStatus();
                    if (Intrinsics.areEqual(status, HttpStatusCode.Companion.getNotFound())) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + status.getValue());
                case 1:
                    apiUrl = (String) anonymousClass1.L$4;
                    code = (String) anonymousClass1.L$3;
                    baseUrl = (String) anonymousClass1.L$2;
                    httpClient = (HttpClient) anonymousClass1.L$1;
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    r0 = (HttpResponse) objExecute;
                    if (!HttpStatusCodeKt.isSuccess(r0.getStatus())) {
                        anonymousClass1.L$0 = embedUrl;
                        anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(httpClient);
                        anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(baseUrl);
                        anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(code);
                        anonymousClass1.L$4 = SpillingKt.nullOutSpilledVariable(apiUrl);
                        anonymousClass1.L$5 = SpillingKt.nullOutSpilledVariable((Object) r0);
                        anonymousClass1.L$6 = null;
                        anonymousClass1.L$7 = null;
                        anonymousClass1.L$8 = null;
                        anonymousClass1.L$9 = null;
                        anonymousClass1.L$10 = null;
                        anonymousClass1.L$11 = null;
                        anonymousClass1.label = 2;
                        objBodyAsText$default = HttpResponseKt.bodyAsText$default((HttpResponse) r0, (Charset) null, anonymousClass1, 1, (Object) null);
                        if (objBodyAsText$default == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        apiJson = (String) objBodyAsText$default;
                        apiJson = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(apiJson));
                        return decryptPlayback(apiJson, embedUrl);
                    }
                    status = r0.getStatus();
                    if (Intrinsics.areEqual(status, HttpStatusCode.Companion.getNotFound())) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + status.getValue());
                case 2:
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    apiJson = (String) objBodyAsText$default;
                    apiJson = JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(apiJson));
                    return decryptPlayback(apiJson, embedUrl);
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (CancellationException e3) {
            throw r0;
        } catch (Exception e4) {
            return ExtractionResultKt.classifyNetworkError(r0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x03df  */
    /* JADX WARN: Code duplicated, block: B:32:0x009b  */
    /* JADX WARN: Code duplicated, block: B:78:0x01af A[Catch: Exception -> 0x0459, TryCatch #0 {Exception -> 0x0459, blocks: (B:2:0x0000, B:4:0x000d, B:9:0x0025, B:11:0x0033, B:13:0x003a, B:18:0x0052, B:20:0x0060, B:22:0x0067, B:27:0x007f, B:29:0x008e, B:31:0x0095, B:33:0x009d, B:35:0x00ac, B:40:0x00c4, B:42:0x00cc, B:44:0x00dc, B:46:0x00e7, B:51:0x00f7, B:53:0x010b, B:61:0x012a, B:77:0x0175, B:93:0x02c3, B:94:0x02da, B:96:0x02e3, B:97:0x0304, B:99:0x0340, B:100:0x034f, B:102:0x0370, B:103:0x037e, B:105:0x0397, B:109:0x03a5, B:113:0x03bd, B:115:0x03d2, B:117:0x03d9, B:119:0x03e1, B:121:0x03ed, B:126:0x03ff, B:128:0x040f, B:111:0x03ad, B:78:0x01af, B:79:0x01d3, B:81:0x01dc, B:82:0x0203, B:83:0x020b, B:84:0x0230, B:86:0x023a, B:87:0x0262, B:88:0x026a, B:89:0x028e, B:91:0x0297, B:92:0x02be, B:38:0x00b4, B:25:0x006f, B:16:0x0042, B:7:0x0015), top: B:133:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01dc A[Catch: Exception -> 0x0459, LOOP:1: B:79:0x01d3->B:81:0x01dc, LOOP_END, TryCatch #0 {Exception -> 0x0459, blocks: (B:2:0x0000, B:4:0x000d, B:9:0x0025, B:11:0x0033, B:13:0x003a, B:18:0x0052, B:20:0x0060, B:22:0x0067, B:27:0x007f, B:29:0x008e, B:31:0x0095, B:33:0x009d, B:35:0x00ac, B:40:0x00c4, B:42:0x00cc, B:44:0x00dc, B:46:0x00e7, B:51:0x00f7, B:53:0x010b, B:61:0x012a, B:77:0x0175, B:93:0x02c3, B:94:0x02da, B:96:0x02e3, B:97:0x0304, B:99:0x0340, B:100:0x034f, B:102:0x0370, B:103:0x037e, B:105:0x0397, B:109:0x03a5, B:113:0x03bd, B:115:0x03d2, B:117:0x03d9, B:119:0x03e1, B:121:0x03ed, B:126:0x03ff, B:128:0x040f, B:111:0x03ad, B:78:0x01af, B:79:0x01d3, B:81:0x01dc, B:82:0x0203, B:83:0x020b, B:84:0x0230, B:86:0x023a, B:87:0x0262, B:88:0x026a, B:89:0x028e, B:91:0x0297, B:92:0x02be, B:38:0x00b4, B:25:0x006f, B:16:0x0042, B:7:0x0015), top: B:133:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x020b A[Catch: Exception -> 0x0459, TryCatch #0 {Exception -> 0x0459, blocks: (B:2:0x0000, B:4:0x000d, B:9:0x0025, B:11:0x0033, B:13:0x003a, B:18:0x0052, B:20:0x0060, B:22:0x0067, B:27:0x007f, B:29:0x008e, B:31:0x0095, B:33:0x009d, B:35:0x00ac, B:40:0x00c4, B:42:0x00cc, B:44:0x00dc, B:46:0x00e7, B:51:0x00f7, B:53:0x010b, B:61:0x012a, B:77:0x0175, B:93:0x02c3, B:94:0x02da, B:96:0x02e3, B:97:0x0304, B:99:0x0340, B:100:0x034f, B:102:0x0370, B:103:0x037e, B:105:0x0397, B:109:0x03a5, B:113:0x03bd, B:115:0x03d2, B:117:0x03d9, B:119:0x03e1, B:121:0x03ed, B:126:0x03ff, B:128:0x040f, B:111:0x03ad, B:78:0x01af, B:79:0x01d3, B:81:0x01dc, B:82:0x0203, B:83:0x020b, B:84:0x0230, B:86:0x023a, B:87:0x0262, B:88:0x026a, B:89:0x028e, B:91:0x0297, B:92:0x02be, B:38:0x00b4, B:25:0x006f, B:16:0x0042, B:7:0x0015), top: B:133:0x0000 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x023a A[Catch: Exception -> 0x0459, LOOP:2: B:84:0x0230->B:86:0x023a, LOOP_END, TryCatch #0 {Exception -> 0x0459, blocks: (B:2:0x0000, B:4:0x000d, B:9:0x0025, B:11:0x0033, B:13:0x003a, B:18:0x0052, B:20:0x0060, B:22:0x0067, B:27:0x007f, B:29:0x008e, B:31:0x0095, B:33:0x009d, B:35:0x00ac, B:40:0x00c4, B:42:0x00cc, B:44:0x00dc, B:46:0x00e7, B:51:0x00f7, B:53:0x010b, B:61:0x012a, B:77:0x0175, B:93:0x02c3, B:94:0x02da, B:96:0x02e3, B:97:0x0304, B:99:0x0340, B:100:0x034f, B:102:0x0370, B:103:0x037e, B:105:0x0397, B:109:0x03a5, B:113:0x03bd, B:115:0x03d2, B:117:0x03d9, B:119:0x03e1, B:121:0x03ed, B:126:0x03ff, B:128:0x040f, B:111:0x03ad, B:78:0x01af, B:79:0x01d3, B:81:0x01dc, B:82:0x0203, B:83:0x020b, B:84:0x0230, B:86:0x023a, B:87:0x0262, B:88:0x026a, B:89:0x028e, B:91:0x0297, B:92:0x02be, B:38:0x00b4, B:25:0x006f, B:16:0x0042, B:7:0x0015), top: B:133:0x0000 }] */
    private final ExtractionResult decryptPlayback(JsonObject playbackJson, String embedUrl) {
        ExtractionResult error;
        String ivStr;
        String payloadStr;
        String content;
        Iterable iterableListOf;
        String content2;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        try {
            JsonElement jsonElement = (JsonElement) playbackJson.get("playback");
            if (jsonElement != null) {
                JsonObject playback = JsonElementKt.getJsonObject(jsonElement);
                if (playback != null) {
                    JsonElement jsonElement2 = (JsonElement) playback.get("iv");
                    if (jsonElement2 != null) {
                        JsonPrimitive jsonPrimitive = JsonElementKt.getJsonPrimitive(jsonElement2);
                        if (jsonPrimitive != null && (ivStr = jsonPrimitive.getContent()) != null) {
                            JsonElement jsonElement3 = (JsonElement) playback.get("payload");
                            if (jsonElement3 != null) {
                                JsonPrimitive jsonPrimitive2 = JsonElementKt.getJsonPrimitive(jsonElement3);
                                if (jsonPrimitive2 != null && (payloadStr = jsonPrimitive2.getContent()) != null) {
                                    JsonElement jsonElement4 = (JsonElement) playback.get("version");
                                    if (jsonElement4 != null) {
                                        JsonPrimitive jsonPrimitive3 = JsonElementKt.getJsonPrimitive(jsonElement4);
                                        if (jsonPrimitive3 != null) {
                                            content = jsonPrimitive3.getContent();
                                        } else {
                                            content = null;
                                        }
                                    } else {
                                        content = null;
                                    }
                                    String versionStr = content;
                                    JsonElement jsonElement5 = (JsonElement) playback.get("key_parts");
                                    if (jsonElement5 != null) {
                                        Iterable jsonArray = JsonElementKt.getJsonArray(jsonElement5);
                                        if (jsonArray != null) {
                                            if (jsonArray.isEmpty()) {
                                                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Empty key_parts");
                                            }
                                            String str = versionStr;
                                            if (!(str == null || StringsKt.isBlank(str))) {
                                                Integer vInt = StringsKt.toIntOrNull(StringsKt.trim(versionStr).toString());
                                                if (vInt != null) {
                                                    int iIntValue = vInt.intValue();
                                                    boolean z = iIntValue > 0 && iIntValue < 21;
                                                    if (z) {
                                                        int idx2 = 31 - vInt.intValue();
                                                        int size = jsonArray.size();
                                                        int iIntValue2 = vInt.intValue();
                                                        boolean z2 = iIntValue2 > 0 && iIntValue2 <= size;
                                                        if (z2) {
                                                            boolean z3 = idx2 > 0 && idx2 <= size;
                                                            if (z3) {
                                                                String part1 = JsonElementKt.getJsonPrimitive(jsonArray.get(vInt.intValue() - 1)).getContent();
                                                                String part2 = JsonElementKt.getJsonPrimitive(jsonArray.get(idx2 - 1)).getContent();
                                                                iterableListOf = CollectionsKt.listOf(new String[]{part1, part2});
                                                            } else {
                                                                Iterable $this$map$iv = jsonArray;
                                                                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                                                                for (Object item$iv$iv : $this$map$iv) {
                                                                    JsonElement it = (JsonElement) item$iv$iv;
                                                                    destination$iv$iv2.add(JsonElementKt.getJsonPrimitive(it).getContent());
                                                                }
                                                                iterableListOf = (List) destination$iv$iv2;
                                                            }
                                                        } else {
                                                            Iterable $this$map$iv2 = jsonArray;
                                                            destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                                                            while (r0.hasNext()) {
                                                                JsonElement it2 = (JsonElement) item$iv$iv;
                                                                destination$iv$iv2.add(JsonElementKt.getJsonPrimitive(it2).getContent());
                                                            }
                                                            iterableListOf = (List) destination$iv$iv2;
                                                        }
                                                    } else {
                                                        Iterable $this$map$iv3 = jsonArray;
                                                        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                                                        for (Object item$iv$iv2 : $this$map$iv3) {
                                                            JsonElement it3 = (JsonElement) item$iv$iv2;
                                                            destination$iv$iv.add(JsonElementKt.getJsonPrimitive(it3).getContent());
                                                        }
                                                        iterableListOf = (List) destination$iv$iv;
                                                    }
                                                } else {
                                                    Iterable $this$map$iv4 = jsonArray;
                                                    destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv4, 10));
                                                    while (r0.hasNext()) {
                                                        JsonElement it4 = (JsonElement) item$iv$iv2;
                                                        destination$iv$iv.add(JsonElementKt.getJsonPrimitive(it4).getContent());
                                                    }
                                                    iterableListOf = (List) destination$iv$iv;
                                                }
                                            } else {
                                                Iterable $this$map$iv5 = jsonArray;
                                                Collection destination$iv$iv3 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv5, 10));
                                                for (Object item$iv$iv3 : $this$map$iv5) {
                                                    JsonElement it5 = (JsonElement) item$iv$iv3;
                                                    destination$iv$iv3.add(JsonElementKt.getJsonPrimitive(it5).getContent());
                                                }
                                                iterableListOf = (List) destination$iv$iv3;
                                            }
                                            Iterable $this$fold$iv = iterableListOf;
                                            byte[] bArrPlus = new byte[0];
                                            for (Object element$iv : $this$fold$iv) {
                                                String part = (String) element$iv;
                                                bArrPlus = ArraysKt.plus(bArrPlus, base64UrlDecode(part));
                                            }
                                            byte[] keyBytes = bArrPlus;
                                            byte[] ivBytes = base64UrlDecode(ivStr);
                                            byte[] cipherBytes = base64UrlDecode(payloadStr);
                                            BaseLogger baseLogger = log;
                                            baseLogger.getTag();
                                            BaseLogger this_$iv$iv = baseLogger;
                                            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                                                String str2 = "Decrypting with key(" + keyBytes.length + "B), iv(" + ivBytes.length + "B), cipher(" + cipherBytes.length + "B)";
                                            }
                                            AesCrypto aesCrypto = AesCrypto.INSTANCE;
                                            String strDecodeToString = StringsKt.decodeToString(AesCrypto.decryptAesGcm(keyBytes, ivBytes, cipherBytes));
                                            String jsonStr = strDecodeToString;
                                            if (StringsKt.startsWith$default(strDecodeToString, "\ufeff", false, 2, (Object) null)) {
                                                String strSubstring = jsonStr.substring(1);
                                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                jsonStr = strSubstring;
                                            }
                                            JsonElement jsonElement6 = (JsonElement) JsonElementKt.getJsonObject(Json.Default.parseToJsonElement(jsonStr)).get("sources");
                                            JsonArray jsonArray2 = jsonElement6 != null ? JsonElementKt.getJsonArray(jsonElement6) : null;
                                            JsonArray sources = jsonArray2;
                                            if (jsonArray2 == null || sources.isEmpty()) {
                                                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No sources in decrypted data");
                                            }
                                            JsonElement jsonElement7 = (JsonElement) JsonElementKt.getJsonObject(sources.get(0)).get("url");
                                            if (jsonElement7 != null) {
                                                JsonPrimitive jsonPrimitive4 = JsonElementKt.getJsonPrimitive(jsonElement7);
                                                if (jsonPrimitive4 != null) {
                                                    content2 = jsonPrimitive4.getContent();
                                                } else {
                                                    content2 = null;
                                                }
                                            } else {
                                                content2 = null;
                                            }
                                            String url = content2;
                                            String str3 = content2;
                                            if (str3 == null || str3.length() == 0) {
                                                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Empty source URL");
                                            }
                                            BaseLogger baseLogger2 = log;
                                            baseLogger2.getTag();
                                            BaseLogger this_$iv$iv2 = baseLogger2;
                                            this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                                            String baseReferer = getBaseUrl(embedUrl) + "/";
                                            error = new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, baseReferer));
                                            return error;
                                        }
                                    }
                                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing key_parts");
                                }
                            }
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing payload");
                        }
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing iv");
                }
            }
            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing playback object");
        } catch (Exception e) {
            BaseLogger baseLogger3 = log;
            baseLogger3.getTag();
            BaseLogger this_$iv$iv3 = baseLogger3;
            this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Error);
            error = new ExtractionResult.Error(ExtractionErrorType.DECRYPTION_ERROR, "AES-GCM decryption failed: " + e.getMessage());
        }
    }

    private static byte[] base64UrlDecode(String s) {
        String fixed = StringsKt.replace$default(StringsKt.replace$default(s, '-', '+', false, 4, (Object) null), '_', '/', false, 4, (Object) null);
        int pad = (4 - (fixed.length() % 4)) % 4;
        return Base64.decode$default(Base64.Default, fixed + StringsKt.repeat("=", pad), 0, 0, 6, (Object) null);
    }

    private static String getBaseUrl(String url) {
        int hostEnd;
        int protocolEnd = StringsKt.indexOf$default(url, "://", 0, false, 6, (Object) null);
        if (protocolEnd >= 0 && (hostEnd = StringsKt.indexOf$default(url, '/', protocolEnd + 3, false, 4, (Object) null)) >= 0) {
            String strSubstring = url.substring(0, hostEnd);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return url;
    }

    private static String getCodeFromUrl(String url) {
        return StringsKt.substringAfterLast$default(StringsKt.trimEnd(url, new char[]{'/'}), '/', (String) null, 2, (Object) null);
    }

    private static ExtractionResult.Error classifyHttpError(HttpStatusCode status) {
        if (Intrinsics.areEqual(status, HttpStatusCode.Companion.getNotFound())) {
            return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
        }
        return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + status.getValue());
    }
}
