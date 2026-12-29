/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  co.touchlab.kermit.BaseLogger
 *  co.touchlab.kermit.Logger
 *  co.touchlab.kermit.Severity
 *  com.fleeksoft.ksoup.Ksoup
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
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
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
import com.darkdeveloper.kawaiianimes.ui.player.extract.JsUnpacker;
import com.darkdeveloper.kawaiianimes.ui.player.extract.LuluStreamExtractor;
import com.fleeksoft.ksoup.Ksoup;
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
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u000fH\u0086@\u00a2\u0006\u0002\u0010\u0010R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0011"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "M3U8_PACKED_REGEX", "Lkotlin/text/Regex;", "M3U8_DIRECT_REGEX", "USER_AGENT", "", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nLuluStreamExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LuluStreamExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,102:1\n71#2,2:103\n73#2:114\n71#2,2:125\n73#2:136\n71#2,2:137\n73#2:148\n31#3,9:105\n31#3,9:127\n31#3,9:139\n595#4:115\n377#4:116\n596#4,2:117\n598#4:121\n201#4,2:122\n42#4:124\n221#5,2:119\n*S KotlinDebug\n*F\n+ 1 LuluStreamExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/LuluStreamExtractor\n*L\n38#1:103,2\n38#1:114\n83#1:125,2\n83#1:136\n93#1:137,2\n93#1:148\n38#1:105,9\n83#1:127,9\n93#1:139,9\n41#1:115\n41#1:116\n41#1:117,2\n41#1:121\n41#1:122,2\n41#1:124\n42#1:119,2\n*E\n"})
public final class LuluStreamExtractor {
    public static final LuluStreamExtractor INSTANCE = new LuluStreamExtractor();
    private static final Logger log = Logger.Companion.withTag("LuluStreamExtractor");
    private static final Regex M3U8_PACKED_REGEX = new Regex("file.\"(.*?m3u8.*?)\"");
    private static final Regex M3U8_DIRECT_REGEX = new Regex("file:\"(https://.*?\\.m3u8[^\"]*)\"");
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    @JvmField
    private static int $stable;

    private LuluStreamExtractor() {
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
                private /* synthetic */ LuluStreamExtractor this$0;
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
                $this$iv = LuluStreamExtractor.log;
                $this$iv.getTag();
                var5_6 = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                severity$iv$iv = httpClient;
                urlString$iv = embedUrl;
                var6_11 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var7_12 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var7_12, (String)urlString$iv);
                $this$extract_u24lambda_u241 = $this$get_u24lambda_u240$iv;
                var9_14 = ExtractorConstants.buildExtractorHeaders$default$1f664863(ExtractorConstants.INSTANCE, null, false, 1);
                for (Map.Entry v0 : var9_14.entrySet()) {
                    var10_15 = v0;
                    var10_15 = v0;
                    k = (String)v0.getKey();
                    v = (String)var10_15.getValue();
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
                ** if (v1 != var13_5) goto lbl50
lbl49:
                // 1 sources

                return var13_5;
lbl50:
                // 1 sources

                ** GOTO lbl71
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
lbl71:
                    // 2 sources

                    $this$get$iv = (HttpResponse)v1;
                }
                catch (CancellationException v2) {
                    urlString$iv = v2;
                    throw v2;
                }
                catch (SocketTimeoutException e) {
                    return new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout: " + e.getMessage());
                }
                catch (Exception v3) {
                    var4_10 = v3;
                    return ExtractionResultKt.classifyNetworkError(v3);
                }
                response = $this$get$iv;
                if (!HttpStatusCodeKt.isSuccess((HttpStatusCode)response.getStatus())) {
                    if (Intrinsics.areEqual((Object)response.getStatus(), (Object)HttpStatusCode.Companion.getNotFound())) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "404 Not Found");
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.SERVER_ERROR, "HTTP " + response.getStatus().getValue());
                }
                $continuation.L$0 = embedUrl;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)httpClient);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v4 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)$continuation, (int)1, null);
                if (v4 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl108
            }
            case 2: {
                (HttpResponse)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)response);
                v4 = response;
lbl108:
                // 2 sources

                if (StringsKt.contains$default((CharSequence)(body = (String)v4), (CharSequence)"File is no longer", (boolean)false, (int)2, null)) {
                    return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                }
                var4_7 = Ksoup.parse$default((Ksoup)Ksoup.INSTANCE, (String)body, null, (int)2, null);
                for (BaseLogger var5_6 : var4_7.select("script")) {
                    data = var5_6.data();
                    if (JsUnpacker.detect(data)) {
                        unpacked = JsUnpacker.unpack(data);
                        if (unpacked != null && (match = Regex.find$default((Regex)LuluStreamExtractor.M3U8_PACKED_REGEX, (CharSequence)unpacked, (int)0, (int)2, null)) != null) {
                            url = StringsKt.trim((CharSequence)((String)match.getGroupValues().get(1))).toString();
                            $this$iv = LuluStreamExtractor.log;
                            $this$iv.getTag();
                            $this$iv = (BaseLogger)$this$iv;
                            severity$iv$iv = Severity.Debug;
                            this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                            return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, embedUrl));
                        }
                    }
                    if ((directMatch = Regex.find$default((Regex)LuluStreamExtractor.M3U8_DIRECT_REGEX, (CharSequence)((CharSequence)var3_3), (int)0, (int)2, null)) == null) continue;
                    url = (String)directMatch.getGroupValues().get(1);
                    $this$iv = LuluStreamExtractor.log;
                    $this$iv.getTag();
                    severity$iv$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)var2_2);
                    return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, (String)var1_1));
                }
                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in page");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

