package com.darkdeveloper.kawaiianimes.ui.player.extract;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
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

/* JADX INFO: compiled from: StreamWishExtractor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0086@¢\u0006\u0002\u0010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor;", "", "<init>", "()V", "log", "Lco/touchlab/kermit/Logger;", "M3U8_REGEX", "Lkotlin/text/Regex;", "USER_AGENT", "", "extract", "Lcom/darkdeveloper/kawaiianimes/ui/player/extract/ExtractionResult;", "embedUrl", "httpClient", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nStreamWishExtractor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 StreamWishExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n*L\n1#1,94:1\n71#2,2:95\n73#2:106\n71#2,2:115\n73#2:126\n31#3,9:97\n31#3,9:117\n595#4:107\n377#4:108\n596#4,3:109\n201#4,2:112\n42#4:114\n*S KotlinDebug\n*F\n+ 1 StreamWishExtractor.kt\ncom/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor\n*L\n38#1:95,2\n38#1:106\n80#1:115,2\n80#1:126\n38#1:97,9\n80#1:117,9\n41#1:107\n41#1:108\n41#1:109,3\n41#1:112,2\n41#1:114\n*E\n"})
public final class StreamWishExtractor {
    public static final StreamWishExtractor INSTANCE = new StreamWishExtractor();
    private static final Logger log = Logger.Companion.withTag("StreamWishExtractor");
    private static final Regex M3U8_REGEX = new Regex("https://[^\\s'\"]+\\.m3u8[^\\s'\"]*");
    private static final String USER_AGENT = "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";

    @JvmField
    private static int $stable;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.ui.player.extract.StreamWishExtractor$extract$1, reason: invalid class name */
    /* JADX INFO: compiled from: StreamWishExtractor.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/extract/StreamWishExtractor$extract$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "StreamWishExtractor.kt", l = {114, 61}, nl = {113, 64}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2"}, n = {"embedUrl", "httpClient", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "embedUrl", "httpClient", "response"}, m = "extract", c = "com.darkdeveloper.kawaiianimes.ui.player.extract.StreamWishExtractor", v = 2)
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
            return StreamWishExtractor.this.extract(null, null, (Continuation) this);
        }
    }

    private StreamWishExtractor() {
    }

    /* JADX WARN: Code duplicated, block: B:30:0x01be  */
    /* JADX WARN: Code duplicated, block: B:32:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:34:0x01de  */
    /* JADX WARN: Code duplicated, block: B:36:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:38:0x0249  */
    /* JADX WARN: Code duplicated, block: B:43:0x0282  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v7, types: [int] */
    /* JADX WARN: Type inference failed for: r0v8, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v96, types: [io.ktor.client.statement.HttpResponse, java.lang.Object] */
    public final Object extract(String embedUrl, HttpClient httpClient, Continuation<? super ExtractionResult> continuation) {
        AnonymousClass1 anonymousClass1;
        Object objBodyAsText$default;
        Object objExecute;
        String body;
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
                    UtilsKt.header(httpRequestBuilder, "User-Agent", USER_AGENT);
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
                    if (!StringsKt.contains$default(body, "File is no longer", false, 2, (Object) null) || StringsKt.contains$default(body, "File was deleted", false, 2, (Object) null)) {
                        return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                    }
                    Iterator it = Ksoup.parse$default(Ksoup.INSTANCE, body, (String) null, 2, (Object) null).select("script").iterator();
                    while (it.hasNext()) {
                        String data = ((Element) it.next()).data();
                        JsUnpacker jsUnpacker = JsUnpacker.INSTANCE;
                        if (JsUnpacker.detect(data)) {
                            JsUnpacker jsUnpacker2 = JsUnpacker.INSTANCE;
                            String unpacked = JsUnpacker.unpack(data);
                            if (unpacked != null && (match = Regex.find$default(M3U8_REGEX, unpacked, 0, 2, (Object) null)) != null) {
                                String url = StringsKt.trim(match.getValue()).toString();
                                BaseLogger baseLogger2 = log;
                                baseLogger2.getTag();
                                BaseLogger this_$iv$iv2 = baseLogger2;
                                this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Debug);
                                return new ExtractionResult.Success(url, ExtractorConstants.INSTANCE.buildPlaybackHeaders(url, embedUrl));
                            }
                        }
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.PARSE_ERROR, "No m3u8 URL found in StreamWish page");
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
                        break;
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
                case 2:
                    embedUrl = (String) anonymousClass1.L$0;
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    body = (String) objBodyAsText$default;
                    if (StringsKt.contains$default(body, "File is no longer", false, 2, (Object) null)) {
                        break;
                    }
                    return new ExtractionResult.Error(ExtractionErrorType.VIDEO_NOT_FOUND, "File is no longer available");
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
