/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  okhttp3.ConnectionSpec
 *  okhttp3.Dns
 *  okhttp3.Dns$Call
 *  okhttp3.Dns$Request
 *  okhttp3.HttpUrl
 *  okhttp3.OkHttpClient
 *  okhttp3.OkHttpClient$Builder
 *  okhttp3.dnsoverhttps.DnsOverHttps$Builder
 */
package com.darkdeveloper.kawaiianimes.di;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohProviderEndpoint;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfig;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeConfigKt;
import com.darkdeveloper.kawaiianimes.data.remote.dns.DohRuntimeSettings;
import com.darkdeveloper.kawaiianimes.di.SystemFallbackDnsCall;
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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0001\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0001\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\n\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0002J\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0012\u001a\u00020\u0007H\u0016J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0018\u001a\u00020\u0007H\u0002R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0004\u001a\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/di/RuntimeDohDns;", "Lokhttp3/Dns;", "bootstrapClient", "Lokhttp3/OkHttpClient;", "systemDns", "resolverFactory", "Lkotlin/Function1;", "", "<init>", "(Lokhttp3/OkHttpClient;Lokhttp3/Dns;Lkotlin/jvm/functions/Function1;)V", "getBootstrapClient$KawaiiAnimesKMP_composeApp", "()Lokhttp3/OkHttpClient;", "resolvers", "Ljava/util/concurrent/ConcurrentHashMap;", "selectedResolver", "lookup", "", "Ljava/net/InetAddress;", "hostname", "newCall", "Lokhttp3/Dns$Call;", "request", "Lokhttp3/Dns$Request;", "createResolver", "provider", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
@SourceDebugExtension(value={"SMAP\nRuntimeDohDns.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/RuntimeDohDns\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,107:1\n113#2,2:108\n1#3:110\n1745#4:111\n1820#4,2:112\n1745#4:114\n1820#4,3:115\n1822#4:118\n*S KotlinDebug\n*F\n+ 1 RuntimeDohDns.kt\ncom/darkdeveloper/kawaiianimes/di/RuntimeDohDns\n*L\n34#1:108,2\n34#1:110\n56#1:111\n56#1:112,2\n57#1:114\n57#1:115,3\n56#1:118\n*E\n"})
public final class RuntimeDohDns
implements Dns {
    private final OkHttpClient bootstrapClient;
    private final Dns systemDns;
    private final Function1<String, Dns> resolverFactory;
    private final ConcurrentHashMap<String, Dns> resolvers;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private RuntimeDohDns(OkHttpClient bootstrapClient, Dns systemDns, Function1<? super String, ? extends Dns> resolverFactory) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)bootstrapClient, (String)"bootstrapClient");
        Intrinsics.checkNotNullParameter((Object)systemDns, (String)"systemDns");
        this.bootstrapClient = var1_1;
        this.systemDns = var2_2;
        this.resolverFactory = var3_3;
        this.resolvers = new ConcurrentHashMap();
    }

    public /* synthetic */ RuntimeDohDns(OkHttpClient okHttpClient, Dns dns, Function1 function1, int n) {
        okHttpClient = new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf((Object)ConnectionSpec.MODERN_TLS)).build();
        dns = Dns.SYSTEM;
        this(okHttpClient, dns, null);
    }

    private OkHttpClient getBootstrapClient$KawaiiAnimesKMP_composeApp() {
        return this.bootstrapClient;
    }

    /*
     * WARNING - void declaration
     */
    private final Dns selectedResolver() {
        void $this$getOrPut$iv;
        DohRuntimeSettings settings = (DohRuntimeSettings)DohRuntimeConfig.INSTANCE.getSettings().getValue();
        if (!settings.getEnabled()) {
            return null;
        }
        String string2 = settings.getProvider().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        Object provider = string2;
        ConcurrentMap concurrentMap = this.resolvers;
        String key$iv = provider;
        Object object = $this$getOrPut$iv.get(key$iv);
        if (object == null) {
            Dns default$iv;
            void var3_3;
            Dns dns = this.resolverFactory;
            if (dns == null || (dns = (Dns)dns.invoke(provider)) == null) {
                Iterator iterator = provider;
                provider = this;
                iterator = DohRuntimeConfigKt.dohProviderEndpoint((String)((Object)iterator));
                provider = ((DohProviderEndpoint)((Object)iterator)).getBootstrapIpv4();
                DnsOverHttps.Builder builder = new DnsOverHttps.Builder().client(((RuntimeDohDns)provider).bootstrapClient).url(HttpUrl.Companion.get(((DohProviderEndpoint)((Object)iterator)).getUrl()));
                iterator = provider;
                provider = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)provider, (int)10));
                iterator = iterator.iterator();
                while (iterator.hasNext()) {
                    Object object2 = iterator.next();
                    object2 = (String)object2;
                    Object object3 = provider;
                    Object object4 = object2;
                    char[] cArray = new char[1];
                    object2 = cArray;
                    cArray[0] = 46;
                    object2 = StringsKt.split$default((CharSequence)((CharSequence)object4), object2, (boolean)false, (int)0, (int)6, null);
                    Object object5 = object4;
                    Object object6 = object2;
                    object2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(object2, (int)10));
                    object6 = object6.iterator();
                    while (object6.hasNext()) {
                        Object object7 = object6.next();
                        object7 = (String)object7;
                        Object object8 = object2;
                        object8.add((byte)Integer.parseInt(object7));
                    }
                    object3.add(InetAddress.getByAddress(object5, CollectionsKt.toByteArray((Collection)((List)object2))));
                }
                dns = (Dns)builder.bootstrapDnsHosts((List)provider).includeIPv6(true).includeServiceMetadata(true).build();
            }
            if ((object = concurrentMap.putIfAbsent(var3_3, default$iv = dns)) == null) {
                void var1_1;
                object = var1_1;
            }
        }
        return (Dns)object;
    }

    /*
     * WARNING - void declaration
     */
    public final List<InetAddress> lookup(String hostname) {
        List list;
        Intrinsics.checkNotNullParameter((Object)hostname, (String)"hostname");
        try {
            Object object = this.selectedResolver();
            if (object == null || (object = object.lookup(hostname)) == null) {
                object = this.systemDns.lookup(hostname);
            }
            list = object;
        }
        catch (UnknownHostException unknownHostException) {
            void var1_1;
            list = this.systemDns.lookup((String)var1_1);
        }
        return list;
    }

    /*
     * WARNING - void declaration
     */
    public final Dns.Call newCall(Dns.Request request2) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)request2, (String)"request");
        Dns dns = this.selectedResolver();
        if (dns != null) {
            void var2_2;
            Dns it = dns;
            return new SystemFallbackDnsCall(var2_2.newCall(request2), this.systemDns);
        }
        return this.systemDns.newCall((Dns.Request)var1_1);
    }

    /*
     * WARNING - void declaration
     */
    private final Dns createResolver(String provider) {
        void var1_1;
        void $this$map$iv;
        Object endpoint = DohRuntimeConfigKt.dohProviderEndpoint(provider);
        DnsOverHttps.Builder builder = new DnsOverHttps.Builder().client(this.bootstrapClient).url(HttpUrl.Companion.get(((DohProviderEndpoint)endpoint).getUrl()));
        endpoint = ((DohProviderEndpoint)endpoint).getBootstrapIpv4();
        DnsOverHttps.Builder builder2 = builder;
        Iterator iterator = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        iterator = iterator.iterator();
        while (iterator.hasNext()) {
            void var3_4;
            void $this$mapTo$iv$iv;
            void $this$map$iv2;
            void v2;
            Object item$iv$iv = iterator.next();
            item$iv$iv = (String)item$iv$iv;
            Collection collection = destination$iv$iv;
            char[] cArray = new char[1];
            Object value = cArray;
            cArray[0] = 46;
            value = StringsKt.split$default((CharSequence)((CharSequence)v2), (char[])value, (boolean)false, (int)0, (int)6, null);
            void var4_5 = value;
            Iterator iterator2 = $this$map$iv2;
            Collection destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv2, (int)10));
            for (Object item$iv$iv2 : $this$mapTo$iv$iv) {
                void it;
                item$iv$iv2 = (String)item$iv$iv2;
                Collection collection2 = destination$iv$iv2;
                collection2.add((byte)Integer.parseInt((String)it));
            }
            collection.add(InetAddress.getByAddress((String)var4_5, CollectionsKt.toByteArray((Collection)((List)var3_4))));
        }
        return (Dns)builder2.bootstrapDnsHosts((List)var1_1).includeIPv6(true).includeServiceMetadata(true).build();
    }

    public RuntimeDohDns() {
        this(null, null, null, 7);
    }
}

