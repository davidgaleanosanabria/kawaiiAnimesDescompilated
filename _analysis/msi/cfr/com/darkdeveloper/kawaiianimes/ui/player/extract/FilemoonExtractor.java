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
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.ArraysKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.encoding.Base64
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonElement
 *  kotlinx.serialization.json.JsonElementKt
 *  kotlinx.serialization.json.JsonObject
 */
package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.ui.player.extract.AesCrypto;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResultKt;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractorConstants;
import com.darkdeveloper.kawaiianimes.ui.player.extract.FilemoonExtractor;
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
import java.util.ArrayList;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.io.encoding.Base64;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonElementKt;
import kotlinx.serialization.json.JsonObject;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u000e\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\fH\u0082@\u00a2\u0006\u0002\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\tH\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\tH\u0002J\u0010\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0002J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001d"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "", "serverEmbed", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "extractDeltaApi", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptPlayback", "playbackJson", "Lkotlinx/serialization/json/JsonObject;", "base64UrlDecode", "", "s", "getBaseUrl", "url", "getCodeFromUrl", "classifyHttpError", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult$Error;", "status", "Lio/ktor/http/HttpStatusCode;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nFilemoonExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FilemoonExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,200:1\n71#2,2:201\n73#2:212\n71#2,2:213\n73#2:224\n71#2,2:250\n73#2:261\n71#2,2:262\n73#2:273\n164#2,2:274\n166#2:285\n31#3,9:203\n31#3,9:215\n31#3,9:252\n31#3,9:264\n31#3,9:276\n595#4:225\n377#4:226\n596#4,2:227\n598#4:231\n201#4,2:232\n42#4:234\n221#5,2:229\n1745#6:235\n1820#6,3:236\n1745#6:239\n1820#6,3:240\n1745#6:243\n1820#6,3:244\n2133#6,3:247\n*S KotlinDebug\n*F\n+ 1 FilemoonExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/FilemoonExtractor\n*L\n50#1:201,2\n50#1:212\n57#1:213,2\n57#1:224\n140#1:250,2\n140#1:261\n161#1:262,2\n161#1:273\n165#1:274,2\n165#1:285\n50#1:203,9\n57#1:215,9\n140#1:252,9\n161#1:264,9\n165#1:276,9\n60#1:225\n60#1:226\n60#1:227,2\n60#1:231\n60#1:232,2\n60#1:234\n64#1:229,2\n124#1:235\n124#1:236,3\n127#1:239\n127#1:240,3\n130#1:243\n130#1:244,3\n134#1:247,3\n*E\n"})
public final class FilemoonExtractor {
    public static final FilemoonExtractor INSTANCE = new FilemoonExtractor();
    private static final Logger log = Logger.Companion.withTag("FilemoonExtractor");
    @JvmField
    private static int $stable;

    private FilemoonExtractor() {
    }

    /*
     * WARNING - void declaration
     */
    public final Object extract$3b97e5(String embedUrl2, HttpClient httpClient, Continuation<? super ExtractionResult> $completion) {
        void var3_3;
        void var2_2;
        void var1_1;
        return this.extractDeltaApi((String)var1_1, (HttpClient)var2_2, (Continuation<? super ExtractionResult>)var3_3);
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    private final Object extractDeltaApi(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> $completion) {
        if (!($completion instanceof extractDeltaApi.1)) ** GOTO lbl-1000
        var15_4 = $completion;
        if ((var15_4.label & -2147483648) != 0) {
            var15_4.label -= -2147483648;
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
                Object L$10;
                Object L$11;
                /* synthetic */ Object result;
                private /* synthetic */ FilemoonExtractor this$0;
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
                    return FilemoonExtractor.access$extractDeltaApi(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$iv = FilemoonExtractor.log;
                $this$iv.getTag();
                $result = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                baseUrl = FilemoonExtractor.getBaseUrl(embedUrl);
                v0 = embedUrl;
                var4_8 = v0;
                v1 = new char[1];
                var4_8 = v1;
                v1[0] = 47;
                code = StringsKt.substringAfterLast$default((String)StringsKt.trimEnd((String)v0, (char[])var4_8), (char)'/', null, (int)2, null);
                apiUrl = baseUrl + "/api/videos/" + code;
                $this$iv = FilemoonExtractor.log;
                $this$iv.getTag();
                var8_10 = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                severity$iv$iv = httpClient;
                urlString$iv = apiUrl;
                $this$get$iv$iv = $this$get$iv;
                var9_12 = $this$get$iv$iv;
                $this$get_u24lambda_u240$iv = var10_13 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var10_13, (String)urlString$iv);
                $this$extractDeltaApi_u24lambda_u242 = $this$get_u24lambda_u240$iv;
                v2 = embedUrl;
                var12_15 = ExtractorConstants.buildApiHeaders$default$1d683e03(ExtractorConstants.INSTANCE, v2, FilemoonExtractor.getBaseUrl(v2), null, 4);
                for (Map.Entry v3 : var12_15.entrySet()) {
                    var13_16 = v3;
                    var13_16 = v3;
                    k = (String)v3.getKey();
                    v = (String)var13_16.getValue();
                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$extractDeltaApi_u24lambda_u242), (String)k, (Object)v);
                }
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$extractDeltaApi_u24lambda_u242), (String)"Cache-Control", (Object)"no-cache");
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$extractDeltaApi_u24lambda_u242), (String)"Pragma", (Object)"no-cache");
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$extractDeltaApi_u24lambda_u242 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = embedUrl;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)httpClient);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)baseUrl);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)code);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)apiUrl);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$10 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$11 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v4 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                ** if (v4 != var16_6) goto lbl72
lbl71:
                // 1 sources

                return var16_6;
lbl72:
                // 1 sources

                ** GOTO lbl96
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$11;
                (HttpClient)$continuation.L$10;
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (String)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                apiUrl = (String)$continuation.L$4;
                code = (String)$continuation.L$3;
                baseUrl = (String)$continuation.L$2;
                httpClient = (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$this$get$iv);
                    v4 = $this$get$iv;
lbl96:
                    // 2 sources

                    $this$get$iv = (HttpResponse)v4;
                }
                catch (CancellationException v5) {
                    urlString$iv = v5;
                    throw v5;
                }
                catch (Exception v6) {
                    urlString$iv = v6;
                    return ExtractionResultKt.classifyNetworkError(v6);
                }
                apiResponse = $this$get$iv;
                if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)apiResponse.getStatus())) {
                    code = apiResponse.getStatus();
                    if (Intrinsics.areEqual((Object)code, (Object)HttpStatusCode.Companion.getNotFound())) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + code.getValue());
                }
                $continuation.L$0 = embedUrl;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)var3_3);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)code);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)apiUrl);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)apiResponse);
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10 = null;
                $continuation.L$11 = null;
                $continuation.label = 2;
                v7 = HttpResponseKt.bodyAsText$default((HttpResponse)apiResponse, null, (Continuation)$continuation, (int)1, null);
                if (v7 == var16_6) {
                    return var16_6;
                }
                ** GOTO lbl141
            }
            case 2: {
                (HttpResponse)$continuation.L$5;
                (String)$continuation.L$4;
                (String)$continuation.L$3;
                (String)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)apiResponse);
                v7 = apiResponse;
lbl141:
                // 2 sources

                apiBody = (String)v7;
                try {
                    var2_2 = JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(apiBody));
                }
                catch (CancellationException v8) {
                    $this$get$iv$iv = v8;
                    throw v8;
                }
                catch (Exception e) {
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Invalid API JSON: " + e.getMessage());
                }
                apiJson = var2_2;
                return this.decryptPlayback(apiJson, (String)var1_1);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final ExtractionResult decryptPlayback(JsonObject playbackJson, String embedUrl) {
        try {
            block19: {
                block17: {
                    block18: {
                        v0 = (JsonElement)playbackJson.get((Object)"playback");
                        if (v0 == null || (v0 = JsonElementKt.getJsonObject((JsonElement)v0)) == null) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing playback object");
                        }
                        playback = v0;
                        v1 /* !! */  = (JsonElement)v0.get((Object)"iv");
                        if (v1 /* !! */  == null || (v1 /* !! */  = JsonElementKt.getJsonPrimitive((JsonElement)v1 /* !! */ )) == null || (v1 /* !! */  = v1 /* !! */ .getContent()) == null) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing iv");
                        }
                        ivStr /* !! */  = v1 /* !! */ ;
                        v2 /* !! */  = (JsonElement)playback.get((Object)"payload");
                        if (v2 /* !! */  == null || (v2 /* !! */  = JsonElementKt.getJsonPrimitive((JsonElement)v2 /* !! */ )) == null || (v2 /* !! */  = v2 /* !! */ .getContent()) == null) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing payload");
                        }
                        payloadStr /* !! */  = v2 /* !! */ ;
                        v3 = (JsonElement)playback.get((Object)"version");
                        v4 = versionStr = v3 != null && (v3 = JsonElementKt.getJsonPrimitive((JsonElement)v3)) != null ? v3.getContent() : null;
                        v5 = (JsonElement)playback.get((Object)"key_parts");
                        if (v5 == null || (v5 = JsonElementKt.getJsonArray((JsonElement)v5)) == null) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Missing key_parts");
                        }
                        keyPartsArray = v5;
                        if (v5.isEmpty()) {
                            return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Empty key_parts");
                        }
                        var6_10 = versionStr;
                        if (var6_10 == null || StringsKt.isBlank((CharSequence)var6_10) != false) break block17;
                        vInt = StringsKt.toIntOrNull((String)StringsKt.trim((CharSequence)versionStr).toString());
                        if (vInt == null) break block18;
                        versionStr = vInt;
                        v6 = versionStr > 0 ? versionStr < 21 : false;
                        if (!v6) break block18;
                        idx1 = vInt;
                        idx2 = 31 - vInt;
                        size = keyPartsArray.size();
                        vInt = idx1.intValue();
                        v7 = vInt > 0 ? vInt <= size : false;
                        if (!v7) ** GOTO lbl-1000
                        v8 = idx2 > 0 ? idx2 <= size : false;
                        if (v8) {
                            part1 = JsonElementKt.getJsonPrimitive((JsonElement)keyPartsArray.get(idx1.intValue() - 1)).getContent();
                            part2 = JsonElementKt.getJsonPrimitive((JsonElement)keyPartsArray.get(idx2 - 1)).getContent();
                            v9 = new String[2];
                            idx1 = v9;
                            v9[0] = part1;
                            idx1[1] = part2;
                            v10 = CollectionsKt.listOf((Object[])idx1);
                        } else lbl-1000:
                        // 2 sources

                        {
                            $this$map$iv = (Iterable)part2;
                            idx1 = $this$map$iv;
                            destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                            for (T item$iv$iv : $this$mapTo$iv$iv) {
                                item$iv$iv /* !! */  = (JsonElement)item$iv$iv /* !! */ ;
                                idx2 = destination$iv$iv;
                                idx2.add(JsonElementKt.getJsonPrimitive((JsonElement)it).getContent());
                            }
                            v10 = (List)destination$iv$iv;
                        }
                        break block19;
                    }
                    $this$map$iv = (Iterable)part2;
                    size = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $this$map$iv = $this$mapTo$iv$iv /* !! */ .iterator();
                    while ($this$map$iv.hasNext()) {
                        $this$mapTo$iv$iv /* !! */  = item$iv$iv /* !! */  = $this$map$iv.next();
                        idx2 = destination$iv$iv;
                        idx2.add(JsonElementKt.getJsonPrimitive((JsonElement)it).getContent());
                    }
                    v10 = (List)destination$iv$iv;
                    break block19;
                }
                idx2 = $this$map$iv = (Iterable)part2;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    item$iv$iv /* !! */  = (JsonElement)item$iv$iv /* !! */ ;
                    $this$mapTo$iv$iv = destination$iv$iv;
                    $this$mapTo$iv$iv.add(JsonElementKt.getJsonPrimitive((JsonElement)it).getContent());
                }
                v10 = (List)destination$iv$iv;
            }
            part2 = v10;
            item$iv$iv /* !! */  = v10;
            accumulator$iv = $this$mapTo$iv$iv = new byte[0];
            for (T element$iv : $this$fold$iv) {
                it = (String)element$iv;
                destination$iv$iv = accumulator$iv;
                accumulator$iv = ArraysKt.plus((byte[])accumulator$iv, (byte[])FilemoonExtractor.base64UrlDecode((String)part));
            }
            keyBytes = accumulator$iv;
            ivBytes = FilemoonExtractor.base64UrlDecode((String)ivStr /* !! */ );
            cipherBytes = FilemoonExtractor.base64UrlDecode((String)payloadStr /* !! */ );
            $this$iv = FilemoonExtractor.log;
            $this$iv.getTag();
            part = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                "Decrypting with key(" + keyBytes.length + "B), iv(" + ivBytes.length + "B), cipher(" + cipherBytes.length + "B)";
            }
            v11 = AesCrypto.decryptAesGcm(keyBytes, ivBytes, cipherBytes);
            severity$iv$iv = v11;
            jsonStr = StringsKt.decodeToString((byte[])v11);
            if (StringsKt.startsWith$default((String)jsonStr, (String)"\ufeff", (boolean)false, (int)2, null)) {
                v12 = jsonStr.substring(1);
                Intrinsics.checkNotNullExpressionValue((Object)v12, (String)"substring(...)");
                jsonStr = v12;
            }
            part2 = JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(jsonStr));
            v13 = (JsonElement)part2.get((Object)"sources");
            sources /* !! */  = v13 != null ? JsonElementKt.getJsonArray((JsonElement)v13) : null;
            if (sources /* !! */  == null || sources /* !! */ .isEmpty()) {
                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No sources in decrypted data");
            }
            v14 = (JsonElement)JsonElementKt.getJsonObject((JsonElement)sources /* !! */ .get(0)).get((Object)"url");
            url = v14 != null && (v14 = JsonElementKt.getJsonPrimitive((JsonElement)v14)) != null ? v14.getContent() : null;
            severity$iv$iv = url;
            if (severity$iv$iv == null || severity$iv$iv.length() == 0) {
                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "Empty source URL");
            }
            $this$iv = FilemoonExtractor.log;
            $this$iv.getTag();
            part2 = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Debug;
            var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            baseReferer = FilemoonExtractor.getBaseUrl((String)var2_2) + "/";
            var1_1 = new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, baseReferer));
        }
        catch (Exception e) {
            payloadStr = FilemoonExtractor.log;
            (Throwable)e;
            $this$iv.getTag();
            jsonStr = (BaseLogger)$this$iv;
            severity$iv$iv = Severity.Error;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
            var1_1 = new ExtractionResult.Error(ExtractionErrorType.DECRYPTION_ERROR, "AES-GCM decryption failed: " + var3_4.getMessage());
        }
        return var1_1;
    }

    /*
     * WARNING - void declaration
     */
    private static byte[] base64UrlDecode(String s) {
        void var1_1;
        String string2;
        String fixed = StringsKt.replace$default((String)StringsKt.replace$default((String)s, (char)'-', (char)'+', (boolean)false, (int)4, null), (char)'_', (char)'/', (boolean)false, (int)4, null);
        int pad = (4 - fixed.length() % 4) % 4;
        return Base64.decode$default((Base64)((Base64)Base64.Default), (CharSequence)(string2 + StringsKt.repeat((CharSequence)"=", (int)var1_1)), (int)0, (int)0, (int)6, null);
    }

    /*
     * WARNING - void declaration
     */
    private static String getBaseUrl(String url) {
        void var1_1;
        String string2;
        int protocolEnd = StringsKt.indexOf$default((CharSequence)url, (String)"://", (int)0, (boolean)false, (int)6, null);
        if (protocolEnd < 0) {
            return url;
        }
        int hostEnd = StringsKt.indexOf$default((CharSequence)url, (char)'/', (int)(protocolEnd + 3), (boolean)false, (int)4, null);
        if (hostEnd < 0) {
            return url;
        }
        String string3 = string2.substring(0, (int)var1_1);
        Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"substring(...)");
        return string3;
    }

    private static String getCodeFromUrl(String url) {
        char[] cArray = new char[1];
        Object object = cArray;
        cArray[0] = 47;
        return StringsKt.substringAfterLast$default((String)StringsKt.trimEnd((String)url, (char[])object), (char)'/', null, (int)2, null);
    }

    private static ExtractionResult.Error classifyHttpError(HttpStatusCode status) {
        HttpStatusCode httpStatusCode;
        if (Intrinsics.areEqual((Object)status, (Object)HttpStatusCode.Companion.getNotFound())) {
            return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
        }
        return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + httpStatusCode.getValue());
    }

    /*
     * WARNING - void declaration
     */
    public static final /* synthetic */ Object access$extractDeltaApi(FilemoonExtractor $this, String embedUrl2, HttpClient httpClient, Continuation $completion) {
        void var3_3;
        return $this.extractDeltaApi(null, null, (Continuation<? super ExtractionResult>)var3_3);
    }
}

