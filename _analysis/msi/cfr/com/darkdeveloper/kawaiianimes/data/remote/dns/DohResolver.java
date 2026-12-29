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
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.coroutines.jvm.internal.SpillingKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.serialization.DeserializationStrategy
 *  kotlinx.serialization.json.Json
 *  kotlinx.serialization.json.JsonBuilder
 *  kotlinx.serialization.json.JsonKt
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsAnswer;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DnsResponse;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@\u00a2\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\u0006\u0010\u0016\u001a\u00020\u0017R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "log", "Lco/touchlab/kermit/Logger;", "json", "Lkotlinx/serialization/json/Json;", "resolve", "", "", "hostname", "client", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveWithProvider", "dohUrl", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentTimeMs", "clearCache", "", "Companion", "CacheEntry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nDohResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DohResolver.kt\ncom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n71#2,2:126\n73#2:137\n102#2,2:138\n104#2:149\n133#2,2:150\n135#2:161\n71#2,2:181\n73#2:192\n31#3,9:128\n31#3,9:140\n31#3,9:152\n31#3,9:183\n595#4:162\n377#4:163\n596#4,3:164\n201#4,2:167\n42#4:169\n222#5:170\n777#6:171\n873#6,2:172\n1745#6:174\n1820#6,3:175\n777#6:178\n873#6,2:179\n*S KotlinDebug\n*F\n+ 1 DohResolver.kt\ncom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver\n*L\n56#1:126,2\n56#1:137\n69#1:138,2\n69#1:149\n71#1:150,2\n71#1:161\n95#1:181,2\n95#1:192\n56#1:128,9\n69#1:140,9\n71#1:152,9\n95#1:183,9\n83#1:162\n83#1:163\n83#1:164,3\n83#1:167,2\n83#1:169\n89#1:170\n91#1:171\n91#1:172,2\n92#1:174\n92#1:175,3\n93#1:178\n93#1:179,2\n*E\n"})
public final class DohResolver {
    private static Companion Companion;
    private final Function0<Long> elapsed;
    private final Logger log;
    private final Json json;
    @JvmField
    private static int $stable;
    private static String CLOUDFLARE_DOH = "https://1.1.1.1/dns-query";
    private static String GOOGLE_DOH = "https://8.8.8.8/resolve";
    private static final Map<String, CacheEntry> cache;
    private static final long CACHE_TTL_MS = 300000L;

    /*
     * WARNING - void declaration
     */
    private DohResolver(Function0<Long> elapsed) {
        void var1_1;
        Intrinsics.checkNotNullParameter(elapsed, (String)"elapsed");
        this.elapsed = var1_1;
        this.log = Logger.Companion.withTag("DoH");
        this.json = JsonKt.Json$default(null, DohResolver::json$lambda$0, (int)1, null);
    }

    private /* synthetic */ DohResolver(Function0 function0, int n) {
        function0 = 1.INSTANCE;
        this((Function0<Long>)function0);
    }

    /*
     * Unable to fully structure code
     */
    public final Object resolve(String hostname, HttpClient client, Continuation<? super List<String>> $completion) {
        if (!($completion instanceof resolve.1)) ** GOTO lbl-1000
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
                private /* synthetic */ DohResolver this$0;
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
                    return this.this$0.resolve(null, null, (Continuation<? super List<String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = DohResolver.cache.get(null);
                if (v0 != null) {
                    entry = v0;
                    if (v0.getExpiresAt() > this.currentTimeMs()) {
                        $this$iv = this.log;
                        $this$iv.getTag();
                        $this$iv = (BaseLogger)$this$iv;
                        severity$iv$iv = Severity.Debug;
                        if (var1_1.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                            "DoH cache hit: " + null + " \u2192 " + entry.getIps();
                        }
                        return entry.getIps();
                    }
                    DohResolver.cache.remove(null);
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 1;
                v1 = this.resolveWithProvider(null, "https://1.1.1.1/dns-query", null, (Continuation<? super List<String>>)$continuation);
                if (v1 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl39
            }
            case 1: {
                severity$iv$iv = (HttpClient)$continuation.L$1;
                var1_1 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)entry);
                v1 = entry;
lbl39:
                // 2 sources

                if ((v2 = (List)v1) != null) ** GOTO lbl55
                $continuation.L$0 = var1_1;
                $continuation.L$1 = SpillingKt.nullOutSpilledVariable((Object)severity$iv$iv);
                $continuation.label = 2;
                v3 = this.resolveWithProvider(severity$iv$iv, "https://8.8.8.8/resolve", var1_1, (Continuation<? super List<String>>)$continuation);
                if (v3 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl53
            }
            case 2: {
                (HttpClient)$continuation.L$1;
                var1_1 = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)entry);
                v3 = entry;
lbl53:
                // 2 sources

                if ((v2 = (List)v3) == null) {
                    v2 = ips = CollectionsKt.emptyList();
                }
lbl55:
                // 4 sources

                if (((Collection)v2).isEmpty() == false) {
                    DohResolver.cache.put(var1_1, new CacheEntry(ips, this.currentTimeMs() + 300000L));
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Info;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "DoH resolved: " + var1_1 + " \u2192 " + ips;
                    }
                } else {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Warn;
                    if (var3_3.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "DoH failed for: " + var1_1;
                    }
                }
                return var2_2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object resolveWithProvider(HttpClient client, String dohUrl, String hostname, Continuation<? super List<String>> $completion) {
        if (!($completion instanceof resolveWithProvider.1)) ** GOTO lbl-1000
        var11_6 = $completion;
        if ((var11_6.label & -2147483648) != 0) {
            var11_6.label -= -2147483648;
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
                private /* synthetic */ DohResolver this$0;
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
                    return DohResolver.access$resolveWithProvider(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $result = client;
                urlString$iv = dohUrl;
                var7_11 = $this$get$iv$iv = $this$get$iv;
                $this$get_u24lambda_u240$iv = var8_13 = new HttpRequestBuilder();
                HttpRequestKt.url((HttpRequestBuilder)var8_13, (String)urlString$iv);
                $this$resolveWithProvider_u24lambda_u240 = $this$get_u24lambda_u240$iv;
                UtilsKt.parameter((HttpRequestBuilder)$this$resolveWithProvider_u24lambda_u240, (String)"name", (Object)hostname);
                UtilsKt.parameter((HttpRequestBuilder)$this$resolveWithProvider_u24lambda_u240, (String)"type", (Object)"A");
                UtilsKt.header((HttpMessageBuilder)((HttpMessageBuilder)$this$resolveWithProvider_u24lambda_u240), (String)"Accept", (Object)"application/dns-json");
                builder$iv$iv$iv.setMethod(HttpMethod.Get);
                $this$get_u24lambda_u240$iv = $this$get$iv$iv$iv;
                builder$iv$iv$iv$iv = builder$iv$iv$iv;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)client);
                $continuation.L$1 = dohUrl;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)hostname);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv);
                $continuation.L$4 = SpillingKt.nullOutSpilledVariable((Object)urlString$iv);
                $continuation.L$5 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv);
                $continuation.L$6 = SpillingKt.nullOutSpilledVariable((Object)$this$get$iv$iv$iv);
                $continuation.L$7 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv);
                $continuation.L$8 = SpillingKt.nullOutSpilledVariable((Object)$this$request$iv$iv$iv$iv);
                $continuation.L$9 = SpillingKt.nullOutSpilledVariable((Object)builder$iv$iv$iv$iv);
                $continuation.label = 1;
                v0 = new HttpStatement((HttpRequestBuilder)builder$iv$iv$iv$iv, (HttpClient)$this$request$iv$iv$iv$iv).execute((Continuation)$continuation);
                ** if (v0 != var12_7) goto lbl39
lbl38:
                // 1 sources

                return var12_7;
lbl39:
                // 1 sources

                ** GOTO lbl61
            }
            case 1: {
                (HttpRequestBuilder)$continuation.L$9;
                (HttpClient)$continuation.L$8;
                (HttpRequestBuilder)$continuation.L$7;
                (HttpClient)$continuation.L$6;
                (HttpClient)$continuation.L$5;
                (String)$continuation.L$4;
                (HttpClient)$continuation.L$3;
                hostname = (String)$continuation.L$2;
                dohUrl = (String)$continuation.L$1;
                client = (HttpClient)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$this$get$iv);
                v0 = $this$get$iv;
lbl61:
                // 2 sources

                response = (HttpResponse)v0;
                $continuation.L$0 = SpillingKt.nullOutSpilledVariable((Object)client);
                $continuation.L$1 = dohUrl;
                $continuation.L$2 = SpillingKt.nullOutSpilledVariable((Object)hostname);
                $continuation.L$3 = SpillingKt.nullOutSpilledVariable((Object)response);
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.label = 2;
                v1 = HttpResponseKt.bodyAsText$default((HttpResponse)response, null, (Continuation)$continuation, (int)1, null);
                ** if (v1 != var12_7) goto lbl76
lbl75:
                // 1 sources

                return var12_7;
lbl76:
                // 1 sources

                ** GOTO lbl88
            }
            case 2: {
                (HttpResponse)$continuation.L$3;
                (String)$continuation.L$2;
                dohUrl = (String)$continuation.L$1;
                (HttpClient)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)response);
                    v1 = response;
lbl88:
                    // 2 sources

                    body = (String)v1;
                    client = this.json;
                    string$iv = body;
                    v2 = this_$iv /* !! */ ;
                    v2.getSerializersModule();
                    urlString$iv = (DnsResponse)v2.decodeFromString((DeserializationStrategy)DnsResponse.Companion.serializer(), string$iv);
                    this_$iv /* !! */  = urlString$iv.getAnswers();
                    if (this_$iv /* !! */  != null) {
                        this_$iv /* !! */  = this_$iv /* !! */ ;
                        builder$iv$iv$iv = this_$iv /* !! */ ;
                        destination$iv$iv = new ArrayList<E>();
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            body = (DnsAnswer)element$iv$iv;
                            if (!(body.getType() == 1)) continue;
                            destination$iv$iv.add(var3_3);
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        destination$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        var3_3 = $this$mapTo$iv$iv.iterator();
                        while (var3_3.hasNext()) {
                            item$iv$iv = var3_3.next();
                            $this$mapTo$iv$iv = (DnsAnswer)item$iv$iv;
                            item$iv$iv = destination$iv$iv;
                            item$iv$iv.add((String)it.getData());
                        }
                        it = $this$map$iv = (Iterable)((List)destination$iv$iv);
                        destination$iv$iv = new ArrayList<E>();
                        for (List element$iv$iv : $this$filterTo$iv$iv) {
                            var9_15 = (String)element$iv$iv /* !! */ ;
                            if (!(((CharSequence)var9_15).length() > 0)) continue;
                            destination$iv$iv.add(element$iv$iv /* !! */ );
                        }
                        v3 = (List)var1_1;
                    } else {
                        v3 = null;
                    }
                    element$iv$iv /* !! */  = v3;
                }
                catch (Exception e) {
                    $this$iv = this.log;
                    $this$iv.getTag();
                    $this$map$iv = (BaseLogger)$this$iv;
                    severity$iv$iv = Severity.Debug;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo((Enum)severity$iv$iv) <= 0) {
                        "DoH provider " + (String)var2_2 + " failed: " + e.getMessage();
                    }
                    var4_4 = null;
                }
                return var4_4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final long currentTimeMs() {
        return ((Number)this.elapsed.invoke()).longValue();
    }

    private static void clearCache() {
        cache.clear();
    }

    public DohResolver() {
        this(null, 1);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        JsonBuilder jsonBuilder;
        Intrinsics.checkNotNullParameter((Object)$this$Json, (String)"$this$Json");
        jsonBuilder.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    public static final /* synthetic */ Object access$resolveWithProvider(DohResolver $this, HttpClient client, String dohUrl, String hostname, Continuation $completion) {
        return $this.resolveWithProvider(null, null, null, (Continuation<? super List<String>>)$completion);
    }

    static {
        new Companion(0);
        cache = new LinkedHashMap();
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0006H\u00c6\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004H\u00d6\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$CacheEntry;", "", "ips", "", "", "expiresAt", "", "<init>", "(Ljava/util/List;J)V", "getIps", "()Ljava/util/List;", "getExpiresAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final class CacheEntry {
        private final List<String> ips;
        private final long expiresAt;

        /*
         * WARNING - void declaration
         */
        public CacheEntry(List<String> ips, long expiresAt) {
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(ips, (String)"ips");
            this.ips = var1_1;
            this.expiresAt = var2_2;
        }

        public final List<String> getIps() {
            return this.ips;
        }

        public final long getExpiresAt() {
            return this.expiresAt;
        }

        private List<String> component1() {
            return this.ips;
        }

        private long component2() {
            return this.expiresAt;
        }

        /*
         * WARNING - void declaration
         */
        private static CacheEntry copy(List<String> ips, long expiresAt) {
            void var1_1;
            List<String> list;
            Intrinsics.checkNotNullParameter(ips, (String)"ips");
            return new CacheEntry(list, (long)var1_1);
        }

        private static /* synthetic */ CacheEntry copy$default$716167a5(CacheEntry object, List list, long l, int n) {
            if ((n & 1) != 0) {
                list = ((CacheEntry)object).ips;
            }
            if ((n & 2) != 0) {
                l = ((CacheEntry)object).expiresAt;
            }
            long l2 = l;
            object = list;
            Intrinsics.checkNotNullParameter(object, (String)"ips");
            return new CacheEntry((List<String>)object, l2);
        }

        public final String toString() {
            return "CacheEntry(ips=" + this.ips + ", expiresAt=" + this.expiresAt + ")";
        }

        public final int hashCode() {
            int n = ((Object)this.ips).hashCode();
            n = n * 31 + Long.hashCode(this.expiresAt);
            return n;
        }

        public final boolean equals(Object other) {
            CacheEntry cacheEntry;
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            cacheEntry = cacheEntry;
            if (!Intrinsics.areEqual(this.ips, cacheEntry.ips)) {
                return false;
            }
            return this.expiresAt == cacheEntry.expiresAt;
        }
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$Companion;", "", "<init>", "()V", "CLOUDFLARE_DOH", "", "GOOGLE_DOH", "cache", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$CacheEntry;", "CACHE_TTL_MS", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(byte by) {
            this();
        }
    }
}

