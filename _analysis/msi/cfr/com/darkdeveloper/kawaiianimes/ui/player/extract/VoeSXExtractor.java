/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.fleeksoft.ksoup.Ksoup
 *  com.fleeksoft.ksoup.nodes.Element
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
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.io.encoding.Base64
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.MatchResult
 *  kotlin.text.Regex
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
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionErrorType;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResult;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractionResultKt;
import com.darkdeveloper.kawaiianimes.ui.player.extract.ExtractorConstants;
import com.darkdeveloper.kawaiianimes.ui.player.extract.VoeSXExtractor;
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
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J\u001a\u0010\u0012\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0014\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0015\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u001a\u0010\u0016\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\bH\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\bH\u0002J\u0010\u0010\u001a\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0010\u0010\u001c\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\bH\u0002J\u0018\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001fH\u0002J\u0010\u0010 \u001a\u00020\b2\u0006\u0010!\u001a\u00020\bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b#\u0012\b\b$\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\""}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "MASKS", "", "", "M3U8_URL_REGEX", "Lkotlin/text/Regex;", "USER_AGENT", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tryExtractFromSources", "body", "tryExtractFromJsonScript", "tryExtractFromVarSource", "tryExtractFromMKGMa", "decodeConfig", "Lkotlinx/serialization/json/JsonObject;", "obfuscated", "rot13", "s", "applyMask", "shiftCharacters", "offset", "", "decodeBase64String", "encoded", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nVoeSXExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VoeSXExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,257:1\n71#2,2:258\n73#2:269\n71#2,2:280\n73#2:291\n71#2,2:292\n73#2:303\n133#2,2:304\n135#2:315\n71#2,2:316\n73#2:327\n133#2,2:328\n135#2:339\n71#2,2:340\n73#2:351\n71#2,2:352\n73#2:363\n133#2,2:364\n135#2:375\n31#3,9:260\n31#3,9:282\n31#3,9:294\n31#3,9:306\n31#3,9:318\n31#3,9:330\n31#3,9:342\n31#3,9:354\n31#3,9:366\n595#4:270\n377#4:271\n596#4,2:272\n598#4:276\n201#4,2:277\n42#4:279\n221#5,2:274\n*S KotlinDebug\n*F\n+ 1 VoeSXExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/VoeSXExtractor\n*L\n47#1:258,2\n47#1:269\n110#1:280,2\n110#1:291\n113#1:292,2\n113#1:303\n119#1:304,2\n119#1:315\n149#1:316,2\n149#1:327\n155#1:328,2\n155#1:339\n167#1:340,2\n167#1:351\n192#1:352,2\n192#1:363\n198#1:364,2\n198#1:375\n47#1:260,9\n110#1:282,9\n113#1:294,9\n119#1:306,9\n149#1:318,9\n155#1:330,9\n167#1:342,9\n192#1:354,9\n198#1:366,9\n50#1:270\n50#1:271\n50#1:272,2\n50#1:276\n50#1:277,2\n50#1:279\n51#1:274,2\n*E\n"})
public final class VoeSXExtractor {
    public static final VoeSXExtractor INSTANCE = new VoeSXExtractor();
    private static final Logger log = Logger.Companion.withTag("VoeSXExtractor");
    private static final List<String> MASKS;
    private static final Regex M3U8_URL_REGEX;
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    @JvmField
    private static int $stable;

    private VoeSXExtractor() {
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    public final Object extract(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> $completion) {
        if (!($completion instanceof extract.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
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
                /* synthetic */ Object result;
                private /* synthetic */ VoeSXExtractor this$0;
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
                    return this.this$0.extract(null, null, (Continuation<? super ExtractionResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$iv = VoeSXExtractor.log;
                $this$iv.getTag();
                var5_6 = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                severity$iv$iv = httpClient;
                urlString$iv = embedUrl;
                $this$get$iv$iv = $this$get$iv;
                var6_10 = $this$get$iv$iv;
                $this$get_u24lambda_u240$iv = var7_11 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var7_11, (String)urlString$iv);
                $this$extract_u24lambda_u241 = $this$get_u24lambda_u240$iv;
                var9_13 = ExtractorConstants.buildExtractorHeaders$default$1f664863(ExtractorConstants.INSTANCE, null, false, 1);
                for (Map.Entry v0 : var9_13.entrySet()) {
                    var10_14 = v0;
                    var10_14 = v0;
                    k = (String)v0.getKey();
                    v = (String)var10_14.getValue();
                    UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$extract_u24lambda_u241), (String)k, (Object)v);
                }
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$extract_u24lambda_u241 = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = embedUrl;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)httpClient);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v1 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                ** if (v1 != var13_5) goto lbl51
lbl50:
                // 1 sources

                return var13_5;
lbl51:
                // 1 sources

                ** GOTO lbl72
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$8;
                (HttpClient)$continuation.L$7;
                (HttpRequestBuilder)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (HttpClient)$continuation.L$4;
                (String)$continuation.L$3;
                (HttpClient)$continuation.L$2;
                httpClient = (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$this$get$iv);
                    v1 = $this$get$iv;
lbl72:
                    // 2 sources

                    $this$get$iv = (HttpResponse)v1;
                }
                catch (SocketTimeoutException e) {
                    return new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout: " + e.getMessage());
                }
                catch (Exception v2) {
                    var4_9 = v2;
                    return ExtractionResultKt.classifyNetworkError(v2);
                }
                response = $this$get$iv;
                if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)response.getStatus())) {
                    if (Intrinsics.areEqual((Object)response.getStatus(), (Object)HttpStatusCode.Companion.getNotFound())) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + response.getStatus().getValue());
                }
                $continuation.L$0 = embedUrl;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)var2_2);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v3 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)$continuation, (int)1, null);
                if (v3 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl106
            }
            case 2: {
                (HttpResponse)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)response);
                v3 = response;
lbl106:
                // 2 sources

                if ((var4_7 = this.tryExtractFromSources(body = (String)v3, embedUrl)) != null) {
                    return var4_7;
                }
                var2_2 = this.tryExtractFromJsonScript(body, embedUrl);
                if (var2_2 != null) {
                    return var2_2;
                }
                var4_7 = embedUrl;
                var2_2 = body;
                var5_6 = new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'");
                v4 = Regex.find$default((Regex)var5_6, (CharSequence)((CharSequence)var2_2), (int)0, (int)2, null);
                if (v4 == null) {
                    v5 = null;
                } else {
                    var2_2 = v4;
                    var2_2 = (String)v4.getGroupValues().get(1);
                    if (StringsKt.isBlank((CharSequence)((CharSequence)var2_2)) || StringsKt.contains$default((CharSequence)((CharSequence)var2_2), (CharSequence)"test-videos.co.uk", (boolean)false, (int)2, null)) {
                        v5 = null;
                    } else {
                        var5_6 = VoeSXExtractor.log;
                        var5_6.getTag();
                        var6_10 = Severity.Debug;
                        var5_6.getConfig().getMinSeverity().compareTo((Enum)var6_10);
                        v5 = var5_6 = (ExtractionResult)new ExtractionResult.Success((String)var2_2, ExtractorConstants.INSTANCE.buildPlaybackHeaders((String)var2_2, (String)var4_7));
                    }
                }
                if (v5 != null) {
                    return v5;
                }
                if ((var3_3 = this.tryExtractFromMKGMa((String)var3_3, (String)var1_1)) != null) {
                    return var3_3;
                }
                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No se encontr\u00f3 stream URL en la p\u00e1gina");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final ExtractionResult tryExtractFromSources(String body, String embedUrl2) {
        ExtractionResult extractionResult;
        Logger hls;
        String marker = "var sources =";
        int idx = StringsKt.indexOf$default((CharSequence)body, (String)marker, (int)0, (boolean)false, (int)6, null);
        if (idx < 0) {
            return null;
        }
        try {
            ExtractionResult.Success success;
            int jsonStart = idx + marker.length();
            int jsonEnd = StringsKt.indexOf$default((CharSequence)body, (char)';', (int)jsonStart, (boolean)false, (int)4, null);
            if (jsonEnd < 0) {
                return null;
            }
            String string2 = body.substring(jsonStart, jsonEnd);
            Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"substring(...)");
            String jsonStr = ((Object)StringsKt.trim((CharSequence)string2)).toString();
            jsonStr = JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(jsonStr));
            Object object = (JsonElement)jsonStr.get((Object)"hls");
            if (object == null || (object = JsonElementKt.getJsonPrimitive((JsonElement)object)) == null || (object = object.getContent()) == null) {
                return null;
            }
            hls = object;
            if (((CharSequence)object).length() == 0) {
                return null;
            }
            String decoded = VoeSXExtractor.decodeBase64String((String)hls);
            if (((CharSequence)decoded).length() > 0 && M3U8_URL_REGEX.containsMatchIn((CharSequence)decoded)) {
                void this_$iv$iv;
                Logger $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                success = new ExtractionResult.Success(decoded, ExtractorConstants.INSTANCE.buildPlaybackHeaders((String)((Object)extractionResult), embedUrl2));
            } else if (M3U8_URL_REGEX.containsMatchIn((CharSequence)hls)) {
                void var2_2;
                void this_$iv$iv;
                Logger $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                success = new ExtractionResult.Success((String)hls, ExtractorConstants.INSTANCE.buildPlaybackHeaders((String)hls, (String)var2_2));
            } else {
                success = null;
            }
            extractionResult = success;
        }
        catch (Exception e2) {
            void var1_1;
            void this_$iv$iv;
            void $this$iv;
            hls = log;
            $this$iv.getTag();
            BaseLogger e2 = (BaseLogger)$this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var1_1);
            extractionResult = null;
        }
        return extractionResult;
    }

    /*
     * WARNING - void declaration
     */
    private final ExtractionResult tryExtractFromJsonScript(String body, String embedUrl2) {
        ExtractionResult extractionResult;
        try {
            ExtractionResult.Success success;
            body = Ksoup.parse$default((Ksoup)Ksoup.INSTANCE, (String)body, null, (int)2, null);
            Element element = body.selectFirst("script[type=application/json]");
            if (element == null) {
                return null;
            }
            body = element;
            Object rawData = element.data();
            if (StringsKt.isBlank((CharSequence)((CharSequence)rawData))) {
                return null;
            }
            try {
                body = JsonElementKt.getJsonArray((JsonElement)Json.Default.parseToJsonElement((String)rawData));
                Object object = (JsonElement)CollectionsKt.firstOrNull((List)((List)((Object)body)));
                if (object == null || (object = JsonElementKt.getJsonPrimitive((JsonElement)object)) == null || (object = object.getContent()) == null) {
                    object = rawData;
                }
                body = object;
            }
            catch (Exception exception) {
                body = rawData;
            }
            Object obfuscated = body;
            if (StringsKt.isBlank((CharSequence)((CharSequence)obfuscated))) {
                return null;
            }
            rawData = obfuscated;
            obfuscated = this;
            obfuscated = ((Object)StringsKt.trim((CharSequence)((CharSequence)rawData))).toString();
            String string2 = VoeSXExtractor.rot13((String)obfuscated);
            obfuscated = string2;
            obfuscated = string2;
            obfuscated = string2;
            for (String string3 : MASKS) {
                obfuscated = StringsKt.replace$default((String)obfuscated, (String)string3, (String)"_", (boolean)false, (int)4, null);
            }
            obfuscated = StringsKt.replace$default((String)obfuscated, (String)"_", (String)"", (boolean)false, (int)4, null);
            obfuscated = VoeSXExtractor.decodeBase64String((String)obfuscated);
            obfuscated = VoeSXExtractor.shiftCharacters((String)obfuscated, 3);
            obfuscated = ((Object)StringsKt.reversed((CharSequence)((CharSequence)obfuscated))).toString();
            obfuscated = VoeSXExtractor.decodeBase64String((String)obfuscated);
            JsonElement jsonElement = (JsonElement)(obfuscated = JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement((String)obfuscated))).get((Object)"source");
            Object source = jsonElement != null && (jsonElement = JsonElementKt.getJsonPrimitive((JsonElement)jsonElement)) != null ? jsonElement.getContent() : null;
            rawData = (CharSequence)source;
            if (!(rawData == null || rawData.length() == 0)) {
                void var2_3;
                void this_$iv$iv;
                Logger $this$iv = log;
                $this$iv.getTag();
                $this$iv = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                success = new ExtractionResult.Success((String)source, ExtractorConstants.INSTANCE.buildPlaybackHeaders((String)source, (String)var2_3));
            } else {
                success = null;
            }
            source = success;
        }
        catch (Exception e) {
            void var3_5;
            BaseLogger $this$iv;
            Logger this_$iv$iv = log;
            $this$iv.getTag();
            $this$iv = $this$iv;
            Severity severity$iv$iv = Severity.Warn;
            var3_5.getConfig().getMinSeverity().compareTo((Enum)((Object)extractionResult));
            extractionResult = null;
        }
        return extractionResult;
    }

    /*
     * WARNING - void declaration
     */
    private static ExtractionResult tryExtractFromVarSource(String body, String embedUrl2) {
        void var1_1;
        String string2;
        void var3_3;
        Regex regex = new Regex("var\\s+source\\s*=\\s*'(https?://[^']+)'");
        MatchResult matchResult = Regex.find$default((Regex)regex, (CharSequence)body, (int)0, (int)2, null);
        if (matchResult == null) {
            return null;
        }
        body = matchResult;
        String url = (String)matchResult.getGroupValues().get(1);
        if (StringsKt.isBlank((CharSequence)url) || StringsKt.contains$default((CharSequence)url, (CharSequence)"test-videos.co.uk", (boolean)false, (int)2, null)) {
            return null;
        }
        Logger $this$iv = log;
        $this$iv.getTag();
        $this$iv = (BaseLogger)$this$iv;
        Severity severity$iv$iv = Severity.Debug;
        regex.getConfig().getMinSeverity().compareTo((Enum)var3_3);
        return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(string2, (String)var1_1));
    }

    /*
     * WARNING - void declaration
     */
    private final ExtractionResult tryExtractFromMKGMa(String body, String embedUrl2) {
        Regex mkgmaRegex = new Regex("MKGMa=\"(.*?)\"");
        try {
            body = Ksoup.parse$default((Ksoup)Ksoup.INSTANCE, (String)body, null, (int)2, null);
            body = body.select("script").iterator();
            while (body.hasNext()) {
                void var2_3;
                void var3_4;
                void this_$iv$iv;
                Element element = (Element)body.next();
                String data = element.data();
                MatchResult matchResult = Regex.find$default((Regex)mkgmaRegex, (CharSequence)data, (int)0, (int)2, null);
                if (matchResult == null) continue;
                data = matchResult;
                data = (String)matchResult.getGroupValues().get(1);
                data = VoeSXExtractor.rot13(data);
                CharSequence charSequence = StringsKt.replace$default((String)data, (String)"_", (String)"", (boolean)false, (int)4, null);
                data = VoeSXExtractor.decodeBase64String((String)charSequence);
                data = VoeSXExtractor.shiftCharacters(data, 3);
                data = ((Object)StringsKt.reversed((CharSequence)data)).toString();
                String decoded = VoeSXExtractor.decodeBase64String(data);
                JsonElement jsonElement = (JsonElement)(decoded = JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement(decoded))).get((Object)"source");
                String source = jsonElement != null && (jsonElement = JsonElementKt.getJsonPrimitive((JsonElement)jsonElement)) != null ? jsonElement.getContent() : null;
                charSequence = source;
                if (charSequence == null || charSequence.length() == 0) continue;
                Logger $this$iv = log;
                $this$iv.getTag();
                body = (BaseLogger)$this$iv;
                Severity severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var3_4);
                return new ExtractionResult.Success(source, ExtractorConstants.INSTANCE.buildPlaybackHeaders(source, (String)var2_3));
            }
        }
        catch (Exception e) {
            void this_$iv$iv;
            BaseLogger $this$iv;
            void var1_2;
            Logger source = log;
            Throwable cfr_ignored_0 = (Throwable)var1_2;
            $this$iv.getTag();
            $this$iv = $this$iv;
            Severity severity$iv$iv = Severity.Warn;
            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
        }
        return null;
    }

    /*
     * WARNING - void declaration
     */
    private final JsonObject decodeConfig(String obfuscated) {
        void var1_1;
        obfuscated = ((Object)StringsKt.trim((CharSequence)obfuscated)).toString();
        obfuscated = VoeSXExtractor.rot13(obfuscated);
        obfuscated = VoeSXExtractor.applyMask(obfuscated);
        obfuscated = StringsKt.replace$default((String)obfuscated, (String)"_", (String)"", (boolean)false, (int)4, null);
        obfuscated = VoeSXExtractor.decodeBase64String(obfuscated);
        obfuscated = VoeSXExtractor.shiftCharacters(obfuscated, 3);
        obfuscated = ((Object)StringsKt.reversed((CharSequence)obfuscated)).toString();
        String t8 = VoeSXExtractor.decodeBase64String(obfuscated);
        return JsonElementKt.getJsonObject((JsonElement)Json.Default.parseToJsonElement((String)var1_1));
    }

    private static String rot13(String s) {
        StringBuilder stringBuilder;
        int n = s.length();
        StringBuilder $this$rot13_u24lambda_u240 = stringBuilder = new StringBuilder(n);
        int n2 = s.length();
        for (int i = 0; i < n2; ++i) {
            char c = s.charAt(i);
            char c2 = c;
            boolean bl = 'A' <= c2 ? c2 < '[' : false;
            if (bl) {
                $this$rot13_u24lambda_u240.append((char)((c - 65 + 13) % 26 + 65));
                continue;
            }
            boolean bl2 = 'a' <= c2 ? c2 < '{' : false;
            if (bl2) {
                $this$rot13_u24lambda_u240.append((char)((c - 97 + 13) % 26 + 97));
                continue;
            }
            $this$rot13_u24lambda_u240.append(c);
        }
        return stringBuilder.toString();
    }

    /*
     * WARNING - void declaration
     */
    private static String applyMask(String s) {
        String string2;
        String result2 = s;
        for (String mask : MASKS) {
            void var2_2;
            result2 = StringsKt.replace$default((String)result2, (String)var2_2, (String)"_", (boolean)false, (int)4, null);
        }
        return string2;
    }

    private static String shiftCharacters(String s, int offset) {
        StringBuilder stringBuilder;
        int n = s.length();
        StringBuilder $this$shiftCharacters_u24lambda_u240 = stringBuilder = new StringBuilder(n);
        int n2 = s.length();
        for (int i = 0; i < n2; ++i) {
            char c = s.charAt(i);
            $this$shiftCharacters_u24lambda_u240.append((char)(c - 3));
        }
        return stringBuilder.toString();
    }

    private static String decodeBase64String(String encoded) {
        Object object;
        try {
            byte[] byArray = Base64.decode$default((Base64)((Base64)Base64.Default), (CharSequence)((CharSequence)object), (int)0, (int)0, (int)6, null);
            object = byArray;
            object = StringsKt.decodeToString((byte[])byArray);
        }
        catch (Exception exception) {
            object = "";
        }
        return object;
    }

    static {
        Object[] objectArray = new String[7];
        Object[] objectArray2 = objectArray;
        objectArray[0] = "@$";
        objectArray2[1] = "^^";
        objectArray2[2] = "~@";
        objectArray2[3] = "%?";
        objectArray2[4] = "*~";
        objectArray2[5] = "!!";
        objectArray2[6] = "#&";
        MASKS = CollectionsKt.listOf((Object[])objectArray2);
        M3U8_URL_REGEX = new Regex("https?://[^\\s\"']+\\.m3u8[^\\s\"']*");
    }
}

