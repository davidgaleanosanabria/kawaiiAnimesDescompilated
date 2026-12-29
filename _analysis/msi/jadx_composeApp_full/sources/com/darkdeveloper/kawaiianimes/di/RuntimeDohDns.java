package com.darkdeveloper.kawaiianimes.di;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohProviderEndpoint;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfigKt;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeSettings;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.ConnectionSpec;
import okhttp3.Dns;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.dnsoverhttps.DnsOverHttps;

/* JADX INFO: compiled from: RuntimeDohDns.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/di/RuntimeDohDns.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0007H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\rX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/di/RuntimeDohDns;", "Lokhttp3/Dns;", "bootstrapClient", "Lokhttp3/OkHttpClient;", "systemDns", "resolverFactory", "Lkotlin/Function1;", "", "<init>", "(Lokhttp3/OkHttpClient;Lokhttp3/Dns;Lkotlin/jvm/functions/Function1;)V", "getBootstrapClient$KawaiiAnimesKMP_composeApp", "()Lokhttp3/OkHttpClient;", "resolvers", "Ljava/util/concurrent/ConcurrentHashMap;", "selectedResolver", "lookup", "", "Ljava/net/InetAddress;", "hostname", "newCall", "Lokhttp3/Dns$Call;", "request", "Lokhttp3/Dns$Request;", "createResolver", "provider", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@SourceDebugExtension({"SMAP\nRuntimeDohDns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/RuntimeDohDns\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n113#2,2:108\n1#3:110\n1745#4:111\n1820#4,2:112\n1745#4:114\n1820#4,3:115\n1822#4:118\n*S KotlinDebug\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/RuntimeDohDns\n*L\n34#1:108,2\n34#1:110\n56#1:111\n56#1:112,2\n57#1:114\n57#1:115,3\n56#1:118\n*E\n"})
public final class RuntimeDohDns implements Dns {
    private final OkHttpClient bootstrapClient;
    private final Dns systemDns;
    private final Function1<String, Dns> resolverFactory;
    private final ConcurrentHashMap<String, Dns> resolvers;

    @JvmField
    private static int $stable;

    public RuntimeDohDns() {
        this(null, null, null, 7);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private RuntimeDohDns(OkHttpClient bootstrapClient, Dns systemDns, Function1<? super String, ? extends Dns> function1) {
        Intrinsics.checkNotNullParameter(bootstrapClient, "bootstrapClient");
        Intrinsics.checkNotNullParameter(systemDns, "systemDns");
        this.bootstrapClient = bootstrapClient;
        this.systemDns = systemDns;
        this.resolverFactory = function1;
        this.resolvers = new ConcurrentHashMap<>();
    }

    public /* synthetic */ RuntimeDohDns(OkHttpClient okHttpClient, Dns dns, Function1 function1, int i) {
        this(new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf(ConnectionSpec.MODERN_TLS)).build(), Dns.SYSTEM, null);
    }

    private OkHttpClient getBootstrapClient$KawaiiAnimesKMP_composeApp() {
        return this.bootstrapClient;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:16:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:19:0x010e A[LOOP:1: B:17:0x0104->B:19:0x010e, LOOP_END] */
    private final Dns selectedResolver() {
        ArrayList arrayList;
        Dns dns;
        ArrayList arrayList2;
        Iterator it;
        DohRuntimeConfig dohRuntimeConfig = DohRuntimeConfig.INSTANCE;
        DohRuntimeSettings settings = (DohRuntimeSettings) DohRuntimeConfig.getSettings().getValue();
        if (!settings.getEnabled()) {
            return null;
        }
        String provider = settings.getProvider().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(provider, "toLowerCase(...)");
        ConcurrentMap $this$getOrPut$iv = this.resolvers;
        Dns dnsPutIfAbsent = $this$getOrPut$iv.get(provider);
        if (dnsPutIfAbsent == null) {
            Function1<String, Dns> function1 = this.resolverFactory;
            if (function1 != null) {
                dns = (Dns) function1.invoke(provider);
                if (dns == null) {
                    DohProviderEndpoint dohProviderEndpoint = DohRuntimeConfigKt.dohProviderEndpoint(provider);
                    DnsOverHttps.Builder builderUrl = new DnsOverHttps.Builder().client(this.bootstrapClient).url(HttpUrl.Companion.get(dohProviderEndpoint.getUrl()));
                    List<String> bootstrapIpv4 = dohProviderEndpoint.getBootstrapIpv4();
                    arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bootstrapIpv4, 10));
                    for (String str : bootstrapIpv4) {
                        List listSplit$default = StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (Object) null);
                        arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
                        it = listSplit$default.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(Byte.valueOf((byte) Integer.parseInt((String) it.next())));
                        }
                        arrayList.add(InetAddress.getByAddress(str, CollectionsKt.toByteArray(arrayList2)));
                    }
                    dns = (Dns) builderUrl.bootstrapDnsHosts(arrayList).includeIPv6(true).includeServiceMetadata(true).build();
                }
            } else {
                DohProviderEndpoint dohProviderEndpoint2 = DohRuntimeConfigKt.dohProviderEndpoint(provider);
                DnsOverHttps.Builder builderUrl2 = new DnsOverHttps.Builder().client(this.bootstrapClient).url(HttpUrl.Companion.get(dohProviderEndpoint2.getUrl()));
                List<String> bootstrapIpv5 = dohProviderEndpoint2.getBootstrapIpv4();
                arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(bootstrapIpv5, 10));
                while (r0.hasNext()) {
                    List listSplit$default2 = StringsKt.split$default(str, new char[]{'.'}, false, 0, 6, (Object) null);
                    arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                    it = listSplit$default2.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(Byte.valueOf((byte) Integer.parseInt((String) it.next())));
                    }
                    arrayList.add(InetAddress.getByAddress(str, CollectionsKt.toByteArray(arrayList2)));
                }
                dns = (Dns) builderUrl2.bootstrapDnsHosts(arrayList).includeIPv6(true).includeServiceMetadata(true).build();
            }
            Dns dns2 = dns;
            dnsPutIfAbsent = $this$getOrPut$iv.putIfAbsent(provider, dns2);
            if (dnsPutIfAbsent == null) {
                dnsPutIfAbsent = dns2;
            }
        }
        return dnsPutIfAbsent;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0019 A[Catch: UnknownHostException -> 0x0027, TryCatch #0 {UnknownHostException -> 0x0027, blocks: (B:3:0x0006, B:5:0x000e, B:8:0x0019), top: B:13:0x0006 }] */
    public final List<InetAddress> lookup(String hostname) {
        List<InetAddress> listLookup;
        List<InetAddress> listLookup2;
        Intrinsics.checkNotNullParameter(hostname, "hostname");
        try {
            Dns dnsSelectedResolver = selectedResolver();
            if (dnsSelectedResolver != null) {
                listLookup2 = dnsSelectedResolver.lookup(hostname);
                if (listLookup2 == null) {
                    listLookup2 = this.systemDns.lookup(hostname);
                }
            } else {
                listLookup2 = this.systemDns.lookup(hostname);
            }
            listLookup = listLookup2;
        } catch (UnknownHostException unused) {
            listLookup = this.systemDns.lookup(hostname);
        }
        return listLookup;
    }

    public final Dns.Call newCall(Dns.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Dns it = selectedResolver();
        if (it != null) {
            return new SystemFallbackDnsCall(it.newCall(request), this.systemDns);
        }
        return this.systemDns.newCall(request);
    }

    private final Dns createResolver(String provider) {
        DohProviderEndpoint endpoint = DohRuntimeConfigKt.dohProviderEndpoint(provider);
        DnsOverHttps.Builder builderUrl = new DnsOverHttps.Builder().client(this.bootstrapClient).url(HttpUrl.Companion.get(endpoint.getUrl()));
        Iterable $this$map$iv = endpoint.getBootstrapIpv4();
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv, 10));
        for (Object item$iv$iv : $this$map$iv) {
            String value = (String) item$iv$iv;
            Iterable $this$map$iv2 = StringsKt.split$default(value, new char[]{'.'}, false, 0, 6, (Object) null);
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault($this$map$iv2, 10));
            for (Object item$iv$iv2 : $this$map$iv2) {
                String it = (String) item$iv$iv2;
                destination$iv$iv2.add(Byte.valueOf((byte) Integer.parseInt(it)));
            }
            destination$iv$iv.add(InetAddress.getByAddress(value, CollectionsKt.toByteArray((List) destination$iv$iv2)));
        }
        return builderUrl.bootstrapDnsHosts((List) destination$iv$iv).includeIPv6(true).includeServiceMetadata(true).build();
    }
}
