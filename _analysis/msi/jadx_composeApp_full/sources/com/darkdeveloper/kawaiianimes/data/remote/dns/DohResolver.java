package com.darkdeveloper.kawaiianimes.data.remote.dns;

import androidx.compose.runtime.internal.StabilityInferred;
import co.touchlab.kermit.BaseLogger;
import co.touchlab.kermit.Logger;
import co.touchlab.kermit.Severity;
import com.darkdeveloper.kawaiianimes.data.time.ElapsedTime_desktopKt;
import io.ktor.client.HttpClient;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.request.HttpRequestKt;
import io.ktor.client.request.UtilsKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.statement.HttpResponseKt;
import io.ktor.client.statement.HttpStatement;
import io.ktor.http.HttpMessageBuilder;
import io.ktor.http.HttpMethod;
import java.nio.charset.Charset;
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
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.json.JsonBuilder;
import kotlinx.serialization.json.JsonKt;

/* JADX INFO: compiled from: DohResolver.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0002\u0018\u0019B\u0017\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J$\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0010H\u0086@¢\u0006\u0002\u0010\u0011J.\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0004H\u0002J\u0006\u0010\u0016\u001a\u00020\u0017R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver;", "", "elapsed", "Lkotlin/Function0;", "", "<init>", "(Lkotlin/jvm/functions/Function0;)V", "log", "Lco/touchlab/kermit/Logger;", "json", "Lkotlinx/serialization/json/Json;", "resolve", "", "", "hostname", "client", "Lio/ktor/client/HttpClient;", "(Ljava/lang/String;Lio/ktor/client/HttpClient;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "resolveWithProvider", "dohUrl", "(Lio/ktor/client/HttpClient;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "currentTimeMs", "clearCache", "", "Companion", "CacheEntry", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nDohResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DohResolver.kt\ncom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver\n+ 2 Logger.kt\nco/touchlab/kermit/Logger\n+ 3 BaseLogger.kt\nco/touchlab/kermit/BaseLogger\n+ 4 builders.kt\nio/ktor/client/request/BuildersKt\n+ 5 Json.kt\nkotlinx/serialization/json/Json\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,125:1\n71#2,2:126\n73#2:137\n102#2,2:138\n104#2:149\n133#2,2:150\n135#2:161\n71#2,2:181\n73#2:192\n31#3,9:128\n31#3,9:140\n31#3,9:152\n31#3,9:183\n595#4:162\n377#4:163\n596#4,3:164\n201#4,2:167\n42#4:169\n222#5:170\n777#6:171\n873#6,2:172\n1745#6:174\n1820#6,3:175\n777#6:178\n873#6,2:179\n*S KotlinDebug\n*F\n+ 1 DohResolver.kt\ncom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver\n*L\n56#1:126,2\n56#1:137\n69#1:138,2\n69#1:149\n71#1:150,2\n71#1:161\n95#1:181,2\n95#1:192\n56#1:128,9\n69#1:140,9\n71#1:152,9\n95#1:183,9\n83#1:162\n83#1:163\n83#1:164,3\n83#1:167,2\n83#1:169\n89#1:170\n91#1:171\n91#1:172,2\n92#1:174\n92#1:175,3\n93#1:178\n93#1:179,2\n*E\n"})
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
    private static final long CACHE_TTL_MS = 300000;

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver$resolve$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$resolve$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DohResolver.kt", l = {63, 64}, nl = {64, 63}, i = {0, 0, 1, 1}, s = {"L$0", "L$1", "L$0", "L$1"}, n = {"hostname", "client", "hostname", "client"}, m = "resolve", c = "com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver", v = 2)
    static final class C01311 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        /* synthetic */ Object result;
        int label;

        C01311(Continuation<? super C01311> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DohResolver.this.resolve(null, null, (Continuation) this);
        }
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver$resolveWithProvider$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$resolveWithProvider$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 560)
    @DebugMetadata(f = "DohResolver.kt", l = {133, 88}, nl = {132, 89}, i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$0", "L$1", "L$2", "L$3"}, n = {"client", "dohUrl", "hostname", "$this$get$iv", "urlString$iv", "$this$get$iv$iv", "$this$get$iv$iv$iv", "builder$iv$iv$iv", "$this$request$iv$iv$iv$iv", "builder$iv$iv$iv$iv", "client", "dohUrl", "hostname", "response"}, m = "resolveWithProvider", c = "com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver", v = 2)
    static final class C01321 extends ContinuationImpl {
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

        C01321(Continuation<? super C01321> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object $result) {
            this.result = $result;
            this.label |= Integer.MIN_VALUE;
            return DohResolver.access$resolveWithProvider(DohResolver.this, null, null, null, (Continuation) this);
        }
    }

    public DohResolver() {
        this(null, 1);
    }

    /* JADX INFO: renamed from: com.darkdeveloper.kawaiianimes.data.remote.dns.DohResolver$1, reason: invalid class name */
    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$1.class */
    @Metadata(mv = {2, 4, 0}, k = 3, xi = 1328)
    static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Long> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        AnonymousClass1() {
            super(0, ElapsedTime_desktopKt.class, "elapsedRealtimeMillis", "elapsedRealtimeMillis()J", 1);
        }

        private static Long invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final /* bridge */ /* synthetic */ Object m107invoke() {
            return Long.valueOf(ElapsedTime_desktopKt.elapsedRealtimeMillis());
        }
    }

    private DohResolver(Function0<Long> function0) {
        Intrinsics.checkNotNullParameter(function0, "elapsed");
        this.elapsed = function0;
        this.log = Logger.Companion.withTag("DoH");
        this.json = JsonKt.Json$default((Json) null, DohResolver::json$lambda$0, 1, (Object) null);
    }

    private /* synthetic */ DohResolver(Function0 function0, int i) {
        this(AnonymousClass1.INSTANCE);
    }

    public static final /* synthetic */ Object access$resolveWithProvider(DohResolver $this, HttpClient client, String dohUrl, String hostname, Continuation $completion) {
        return $this.resolveWithProvider(null, null, null, $completion);
    }

    private static final Unit json$lambda$0(JsonBuilder $this$Json) {
        Intrinsics.checkNotNullParameter($this$Json, "$this$Json");
        $this$Json.setIgnoreUnknownKeys(true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$Companion.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$Companion;", "", "<init>", "()V", "CLOUDFLARE_DOH", "", "GOOGLE_DOH", "cache", "", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$CacheEntry;", "CACHE_TTL_MS", "", "KawaiiAnimesKMP:composeApp"})
    public static final class Companion {
        public /* synthetic */ Companion(byte b) {
            this();
        }

        private Companion() {
        }
    }

    static {
        new Companion((byte) 0);
        cache = new LinkedHashMap();
    }

    /* JADX INFO: compiled from: DohResolver.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$CacheEntry.class */
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0006HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0014\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004J\n\u0010\u0015\u001a\u00020\u0004HÖ\u0081\u0004R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohResolver$CacheEntry;", "", "ips", "", "", "expiresAt", "", "<init>", "(Ljava/util/List;J)V", "getIps", "()Ljava/util/List;", "getExpiresAt", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
    private static final /* data */ class CacheEntry {
        private final List<String> ips;
        private final long expiresAt;

        private List<String> component1() {
            return this.ips;
        }

        private long component2() {
            return this.expiresAt;
        }

        private static CacheEntry copy(List<String> ips, long expiresAt) {
            Intrinsics.checkNotNullParameter(ips, "ips");
            return new CacheEntry(ips, expiresAt);
        }

        public final String toString() {
            return "CacheEntry(ips=" + this.ips + ", expiresAt=" + this.expiresAt + ")";
        }

        public final int hashCode() {
            return (this.ips.hashCode() * 31) + Long.hashCode(this.expiresAt);
        }

        public final boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CacheEntry)) {
                return false;
            }
            CacheEntry cacheEntry = (CacheEntry) other;
            return Intrinsics.areEqual(this.ips, cacheEntry.ips) && this.expiresAt == cacheEntry.expiresAt;
        }

        public CacheEntry(List<String> list, long expiresAt) {
            Intrinsics.checkNotNullParameter(list, "ips");
            this.ips = list;
            this.expiresAt = expiresAt;
        }

        public final List<String> getIps() {
            return this.ips;
        }

        public final long getExpiresAt() {
            return this.expiresAt;
        }

        private static /* synthetic */ CacheEntry copy$default$716167a5(CacheEntry cacheEntry, List list, long j, int i) {
            if ((i & 1) != 0) {
                list = cacheEntry.ips;
            }
            if ((i & 2) != 0) {
                j = cacheEntry.expiresAt;
            }
            List list2 = list;
            Intrinsics.checkNotNullParameter(list2, "ips");
            return new CacheEntry(list2, j);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0107  */
    /* JADX WARN: Code duplicated, block: B:30:0x012b  */
    /* JADX WARN: Code duplicated, block: B:35:0x014d  */
    /* JADX WARN: Code duplicated, block: B:38:0x015d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0161  */
    /* JADX WARN: Code duplicated, block: B:41:0x0165  */
    /* JADX WARN: Code duplicated, block: B:43:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:45:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:47:0x01da  */
    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    public final Object resolve(String hostname, HttpClient client, Continuation<? super List<String>> continuation) {
        C01311 c01311;
        Object objResolveWithProvider;
        Object objResolveWithProvider2;
        List listEmptyList;
        List ips;
        boolean z;
        BaseLogger this_$iv$iv;
        BaseLogger this_$iv$iv2;
        if (continuation instanceof C01311) {
            C01311 c01312 = (C01311) continuation;
            c01311 = c01312;
            if ((c01312.label & Integer.MIN_VALUE) != 0) {
                c01311.label -= Integer.MIN_VALUE;
            } else {
                c01311 = new C01311(continuation);
            }
        } else {
            c01311 = new C01311(continuation);
        }
        Object $result = c01311.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (c01311.label) {
            case 0:
                ResultKt.throwOnFailure($result);
                CacheEntry entry = cache.get(null);
                if (entry != null) {
                    if (entry.getExpiresAt() > currentTimeMs()) {
                        BaseLogger baseLogger = this.log;
                        baseLogger.getTag();
                        BaseLogger this_$iv$iv3 = baseLogger;
                        if (this_$iv$iv3.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                            String str = "DoH cache hit: " + 0 + " → " + entry.getIps();
                        }
                        return entry.getIps();
                    }
                    cache.remove(null);
                }
                C01311 c01313 = c01311;
                c01313.L$0 = null;
                c01311.L$1 = null;
                c01311.label = 1;
                objResolveWithProvider2 = resolveWithProvider(null, "https://1.1.1.1/dns-query", null, c01313);
                if (objResolveWithProvider2 == coroutine_suspended) {
                    return coroutine_suspended;
                }
                listEmptyList = (List) objResolveWithProvider2;
                if (listEmptyList == null) {
                    C01311 c01314 = c01311;
                    c01314.L$0 = hostname;
                    c01311.L$1 = SpillingKt.nullOutSpilledVariable(client);
                    c01311.label = 2;
                    objResolveWithProvider = resolveWithProvider(client, "https://8.8.8.8/resolve", hostname, c01314);
                    if (objResolveWithProvider == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listEmptyList = (List) objResolveWithProvider;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                ips = listEmptyList;
                if (listEmptyList.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    cache.put(hostname, new CacheEntry(ips, currentTimeMs() + CACHE_TTL_MS));
                    BaseLogger baseLogger2 = this.log;
                    baseLogger2.getTag();
                    this_$iv$iv2 = baseLogger2;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str2 = "DoH resolved: " + hostname + " → " + ips;
                    }
                } else {
                    BaseLogger baseLogger3 = this.log;
                    baseLogger3.getTag();
                    this_$iv$iv = baseLogger3;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str3 = "DoH failed for: " + hostname;
                    }
                }
                return ips;
            case 1:
                client = (HttpClient) c01311.L$1;
                hostname = (String) c01311.L$0;
                ResultKt.throwOnFailure($result);
                objResolveWithProvider2 = $result;
                listEmptyList = (List) objResolveWithProvider2;
                if (listEmptyList == null) {
                    C01311 c01315 = c01311;
                    c01315.L$0 = hostname;
                    c01311.L$1 = SpillingKt.nullOutSpilledVariable(client);
                    c01311.label = 2;
                    objResolveWithProvider = resolveWithProvider(client, "https://8.8.8.8/resolve", hostname, c01315);
                    if (objResolveWithProvider == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    listEmptyList = (List) objResolveWithProvider;
                    if (listEmptyList == null) {
                        listEmptyList = CollectionsKt.emptyList();
                    }
                }
                ips = listEmptyList;
                if (listEmptyList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    cache.put(hostname, new CacheEntry(ips, currentTimeMs() + CACHE_TTL_MS));
                    BaseLogger baseLogger4 = this.log;
                    baseLogger4.getTag();
                    this_$iv$iv2 = baseLogger4;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str4 = "DoH resolved: " + hostname + " → " + ips;
                    }
                } else {
                    BaseLogger baseLogger5 = this.log;
                    baseLogger5.getTag();
                    this_$iv$iv = baseLogger5;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str5 = "DoH failed for: " + hostname;
                    }
                }
                return ips;
            case 2:
                hostname = (String) c01311.L$0;
                ResultKt.throwOnFailure($result);
                objResolveWithProvider = $result;
                listEmptyList = (List) objResolveWithProvider;
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt.emptyList();
                }
                ips = listEmptyList;
                if (listEmptyList.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    cache.put(hostname, new CacheEntry(ips, currentTimeMs() + CACHE_TTL_MS));
                    BaseLogger baseLogger6 = this.log;
                    baseLogger6.getTag();
                    this_$iv$iv2 = baseLogger6;
                    if (this_$iv$iv2.getConfig().getMinSeverity().compareTo(Severity.Info) <= 0) {
                        String str6 = "DoH resolved: " + hostname + " → " + ips;
                    }
                } else {
                    BaseLogger baseLogger7 = this.log;
                    baseLogger7.getTag();
                    this_$iv$iv = baseLogger7;
                    if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Warn) <= 0) {
                        String str7 = "DoH failed for: " + hostname;
                    }
                }
                return ips;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:27:0x024f A[Catch: Exception -> 0x0356, TryCatch #0 {Exception -> 0x0356, blocks: (B:11:0x0065, B:18:0x0191, B:25:0x021f, B:27:0x024f, B:28:0x026c, B:30:0x0276, B:35:0x0294, B:36:0x02a0, B:37:0x02c7, B:39:0x02d0, B:40:0x02f3, B:41:0x0312, B:43:0x031b, B:48:0x033d, B:49:0x0349, B:17:0x018a, B:24:0x0218), top: B:61:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x0276 A[Catch: Exception -> 0x0356, TryCatch #0 {Exception -> 0x0356, blocks: (B:11:0x0065, B:18:0x0191, B:25:0x021f, B:27:0x024f, B:28:0x026c, B:30:0x0276, B:35:0x0294, B:36:0x02a0, B:37:0x02c7, B:39:0x02d0, B:40:0x02f3, B:41:0x0312, B:43:0x031b, B:48:0x033d, B:49:0x0349, B:17:0x018a, B:24:0x0218), top: B:61:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x028c  */
    /* JADX WARN: Code duplicated, block: B:33:0x0290  */
    /* JADX WARN: Code duplicated, block: B:39:0x02d0 A[Catch: Exception -> 0x0356, LOOP:1: B:37:0x02c7->B:39:0x02d0, LOOP_END, TryCatch #0 {Exception -> 0x0356, blocks: (B:11:0x0065, B:18:0x0191, B:25:0x021f, B:27:0x024f, B:28:0x026c, B:30:0x0276, B:35:0x0294, B:36:0x02a0, B:37:0x02c7, B:39:0x02d0, B:40:0x02f3, B:41:0x0312, B:43:0x031b, B:48:0x033d, B:49:0x0349, B:17:0x018a, B:24:0x0218), top: B:61:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:43:0x031b A[Catch: Exception -> 0x0356, TryCatch #0 {Exception -> 0x0356, blocks: (B:11:0x0065, B:18:0x0191, B:25:0x021f, B:27:0x024f, B:28:0x026c, B:30:0x0276, B:35:0x0294, B:36:0x02a0, B:37:0x02c7, B:39:0x02d0, B:40:0x02f3, B:41:0x0312, B:43:0x031b, B:48:0x033d, B:49:0x0349, B:17:0x018a, B:24:0x0218), top: B:61:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0335  */
    /* JADX WARN: Code duplicated, block: B:46:0x0339  */
    /* JADX WARN: Code duplicated, block: B:50:0x0350  */
    /* JADX WARN: Code duplicated, block: B:63:0x0294 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:66:0x026c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x033d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0312 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0028  */
    private final Object resolveWithProvider(HttpClient client, String dohUrl, String hostname, Continuation<? super List<String>> continuation) {
        C01321 c01321;
        ArrayList arrayList;
        Object objBodyAsText$default;
        Object objExecute;
        Iterable answers;
        ArrayList arrayList2;
        Collection destination$iv$iv;
        Collection destination$iv$iv2;
        Collection destination$iv$iv3;
        boolean z;
        boolean z2;
        if (continuation instanceof C01321) {
            C01321 c01322 = (C01321) continuation;
            c01321 = c01322;
            if ((c01322.label & Integer.MIN_VALUE) != 0) {
                c01321.label -= Integer.MIN_VALUE;
            } else {
                c01321 = new C01321(continuation);
            }
        } else {
            c01321 = new C01321(continuation);
        }
        Object $result = c01321.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            switch (c01321.label) {
                case 0:
                    ResultKt.throwOnFailure($result);
                    HttpMessageBuilder httpRequestBuilder = new HttpRequestBuilder();
                    HttpRequestKt.url(httpRequestBuilder, dohUrl);
                    UtilsKt.parameter(httpRequestBuilder, "name", hostname);
                    UtilsKt.parameter(httpRequestBuilder, "type", "A");
                    UtilsKt.header(httpRequestBuilder, "Accept", "application/dns-json");
                    httpRequestBuilder.setMethod(HttpMethod.Get);
                    HttpStatement httpStatement = new HttpStatement(httpRequestBuilder, client);
                    C01321 c01323 = c01321;
                    c01323.L$0 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$1 = dohUrl;
                    c01321.L$2 = SpillingKt.nullOutSpilledVariable(hostname);
                    c01321.L$3 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$4 = SpillingKt.nullOutSpilledVariable(dohUrl);
                    c01321.L$5 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$6 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$7 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c01321.L$8 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$9 = SpillingKt.nullOutSpilledVariable(httpRequestBuilder);
                    c01321.label = 1;
                    objExecute = httpStatement.execute(c01323);
                    if (objExecute == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    HttpResponse response = (HttpResponse) objExecute;
                    c01321.L$0 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$1 = dohUrl;
                    c01321.L$2 = SpillingKt.nullOutSpilledVariable(hostname);
                    c01321.L$3 = SpillingKt.nullOutSpilledVariable(response);
                    c01321.L$4 = null;
                    c01321.L$5 = null;
                    c01321.L$6 = null;
                    c01321.L$7 = null;
                    c01321.L$8 = null;
                    c01321.L$9 = null;
                    c01321.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response, (Charset) null, c01321, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String body = (String) objBodyAsText$default;
                    Json this_$iv = this.json;
                    this_$iv.getSerializersModule();
                    answers = ((DnsResponse) this_$iv.decodeFromString(DnsResponse.INSTANCE.serializer(), body)).getAnswers();
                    if (answers != null) {
                        Iterable $this$filterTo$iv$iv = answers;
                        destination$iv$iv = new ArrayList();
                        for (Object element$iv$iv : $this$filterTo$iv$iv) {
                            if (((DnsAnswer) element$iv$iv).getType() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$map$iv = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
                        for (Object item$iv$iv : $this$map$iv) {
                            DnsAnswer it = (DnsAnswer) item$iv$iv;
                            destination$iv$iv2.add(it.getData());
                        }
                        Iterable $this$filterTo$iv$iv2 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        for (Object element$iv$iv2 : $this$filterTo$iv$iv2) {
                            if (((String) element$iv$iv2).length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        arrayList2 = (List) destination$iv$iv3;
                        break;
                    } else {
                        arrayList2 = null;
                    }
                    arrayList = arrayList2;
                    return arrayList;
                case 1:
                    hostname = (String) c01321.L$2;
                    dohUrl = (String) c01321.L$1;
                    client = (HttpClient) c01321.L$0;
                    ResultKt.throwOnFailure($result);
                    objExecute = $result;
                    HttpResponse response2 = (HttpResponse) objExecute;
                    c01321.L$0 = SpillingKt.nullOutSpilledVariable(client);
                    c01321.L$1 = dohUrl;
                    c01321.L$2 = SpillingKt.nullOutSpilledVariable(hostname);
                    c01321.L$3 = SpillingKt.nullOutSpilledVariable(response2);
                    c01321.L$4 = null;
                    c01321.L$5 = null;
                    c01321.L$6 = null;
                    c01321.L$7 = null;
                    c01321.L$8 = null;
                    c01321.L$9 = null;
                    c01321.label = 2;
                    objBodyAsText$default = HttpResponseKt.bodyAsText$default(response2, (Charset) null, c01321, 1, (Object) null);
                    if (objBodyAsText$default == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    String body2 = (String) objBodyAsText$default;
                    Json this_$iv2 = this.json;
                    this_$iv2.getSerializersModule();
                    answers = ((DnsResponse) this_$iv2.decodeFromString(DnsResponse.INSTANCE.serializer(), body2)).getAnswers();
                    if (answers != null) {
                        Iterable $this$filterTo$iv$iv3 = answers;
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            if (((DnsAnswer) element$iv$iv).getType() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$map$iv2 = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
                        while (r0.hasNext()) {
                            DnsAnswer it2 = (DnsAnswer) item$iv$iv;
                            destination$iv$iv2.add(it2.getData());
                        }
                        Iterable $this$filterTo$iv$iv4 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((String) element$iv$iv2).length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        arrayList2 = (List) destination$iv$iv3;
                        break;
                    } else {
                        arrayList2 = null;
                    }
                    arrayList = arrayList2;
                    return arrayList;
                case 2:
                    dohUrl = (String) c01321.L$1;
                    ResultKt.throwOnFailure($result);
                    objBodyAsText$default = $result;
                    String body3 = (String) objBodyAsText$default;
                    Json this_$iv3 = this.json;
                    this_$iv3.getSerializersModule();
                    answers = ((DnsResponse) this_$iv3.decodeFromString(DnsResponse.INSTANCE.serializer(), body3)).getAnswers();
                    if (answers != null) {
                        Iterable $this$filterTo$iv$iv5 = answers;
                        destination$iv$iv = new ArrayList();
                        while (r0.hasNext()) {
                            if (((DnsAnswer) element$iv$iv).getType() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                destination$iv$iv.add(element$iv$iv);
                            }
                        }
                        Iterable $this$map$iv3 = (List) destination$iv$iv;
                        destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv3, 10));
                        while (r0.hasNext()) {
                            DnsAnswer it3 = (DnsAnswer) item$iv$iv;
                            destination$iv$iv2.add(it3.getData());
                        }
                        Iterable $this$filterTo$iv$iv6 = (List) destination$iv$iv2;
                        destination$iv$iv3 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((String) element$iv$iv2).length() > 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                destination$iv$iv3.add(element$iv$iv2);
                            }
                        }
                        arrayList2 = (List) destination$iv$iv3;
                        break;
                    } else {
                        arrayList2 = null;
                    }
                    arrayList = arrayList2;
                    return arrayList;
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (Exception e) {
            BaseLogger baseLogger = this.log;
            baseLogger.getTag();
            BaseLogger this_$iv$iv = baseLogger;
            if (this_$iv$iv.getConfig().getMinSeverity().compareTo(Severity.Debug) <= 0) {
                String str = "DoH provider " + dohUrl + " failed: " + e.getMessage();
            }
            arrayList = null;
        }
    }

    private final long currentTimeMs() {
        return ((Number) this.elapsed.invoke()).longValue();
    }

    private static void clearCache() {
        cache.clear();
    }
}
