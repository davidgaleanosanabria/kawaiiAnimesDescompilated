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
import com.darkdeveloper.kawaiianimes.ui.player.extract.StreamWishExtractor;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c7\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0086@\u00a2\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "M3U8_REGEX", "Lkotlin/text/Regex;", "USER_AGENT", "", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
@SourceDebugExtension(value={"SMAP\nStreamWishExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamWishExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n*L\n1#1,94:1\n71#2,2:95\n73#2:106\n71#2,2:115\n73#2:126\n31#3,9:97\n31#3,9:117\n595#4:107\n377#4:108\n596#4,3:109\n201#4,2:112\n42#4:114\n*S KotlinDebug\n*F\n+ 1 StreamWishExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor\n*L\n38#1:95,2\n38#1:106\n80#1:115,2\n80#1:126\n38#1:97,9\n80#1:117,9\n41#1:107\n41#1:108\n41#1:109,3\n41#1:112,2\n41#1:114\n*E\n"})
public final class StreamWishExtractor {
    public static final StreamWishExtractor INSTANCE = new StreamWishExtractor();
    private static final Logger log = Logger.Companion.withTag("StreamWishExtractor");
    private static final Regex M3U8_REGEX = new Regex("https://[^\\s'\"]+\\.m3u8[^\\s'\"]*");
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
    @JvmField
    private static int $stable;

    private StreamWishExtractor() {
    }

    /*
     * Unable to fully structure code
     */
    public final Object extract(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> $completion) {
        if (!($completion instanceof extract.1)) ** GOTO lbl-1000
        var11_4 = $completion;
        if ((var11_4.label & -2147483648) != 0) {
            var11_4.label -= -2147483648;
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
                private /* synthetic */ StreamWishExtractor this$0;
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
        var12_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$iv = StreamWishExtractor.log;
                $this$iv.getTag();
                var5_6 = (BaseLogger)$this$iv;
                severity$iv$iv = Severity.Debug;
                this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                severity$iv$iv = httpClient;
                urlString$iv = embedUrl;
                var6_11 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var7_12 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var7_12, (String)urlString$iv);
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$get_u24lambda_u240$iv), (String)"User-Agent", (Object)"Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1");
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                var9_14 = $this$get$iv$iv$iv;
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
                v0 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                ** if (v0 != var12_5) goto lbl42
lbl41:
                // 1 sources

                return var12_5;
lbl42:
                // 1 sources

                ** GOTO lbl63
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
                    v0 = $this$get$iv;
lbl63:
                    // 2 sources

                    $this$get$iv = (HttpResponse)v0;
                }
                catch (CancellationException v1) {
                    urlString$iv = v1;
                    throw v1;
                }
                catch (SocketTimeoutException e) {
                    return new ExtractionResult.Error(ExtractionErrorType.TIMEOUT, "Timeout: " + e.getMessage());
                }
                catch (Exception v2) {
                    var4_10 = v2;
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
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)httpClient);
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v3 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)$continuation, (int)1, null);
                if (v3 == var12_5) {
                    return var12_5;
                }
                ** GOTO lbl100
            }
            case 2: {
                (HttpResponse)$continuation.L$2;
                (HttpClient)$continuation.L$1;
                embedUrl = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)response);
                v3 = response;
lbl100:
                // 2 sources

                if (StringsKt.contains$default((CharSequence)(body = (String)v3), (CharSequence)"File is no longer", (boolean)false, (int)2, null) || StringsKt.contains$default((CharSequence)body, (CharSequence)"File was deleted", (boolean)false, (int)2, null)) {
                    return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                }
                var4_7 = Ksoup.parse$default((Ksoup)Ksoup.INSTANCE, (String)body, null, (int)2, null);
                for (BaseLogger var5_6 : var4_7.select("script")) {
                    data = var5_6.data();
                    if (!JsUnpacker.detect(data)) continue;
                    unpacked = JsUnpacker.unpack((String)var3_3);
                    if (unpacked == null || (match = Regex.find$default((Regex)StreamWishExtractor.M3U8_REGEX, (CharSequence)unpacked, (int)0, (int)2, null)) == null) continue;
                    url = StringsKt.trim((CharSequence)match.getValue()).toString();
                    $this$iv = StreamWishExtractor.log;
                    $this$iv.getTag();
                    $this$request$iv$iv$iv$iv = (BaseLogger)var2_2;
                    severity$iv$iv = Severity.Debug;
                    this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv);
                    return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, (String)var1_1));
                }
                return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in StreamWish page");
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

