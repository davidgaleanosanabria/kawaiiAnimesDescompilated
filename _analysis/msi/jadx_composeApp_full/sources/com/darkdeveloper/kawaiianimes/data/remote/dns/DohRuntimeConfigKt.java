package com.darkdeveloper.kawaiianimes.data.remote.dns;

import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DohRuntimeConfig.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/remote/dns/DohRuntimeConfigKt.class */
@Metadata(mv = {2, 4, 0}, k = 2, xi = 48, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u0004"}, d2 = {"dohProviderEndpoint", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohProviderEndpoint;", "provider", "", "KawaiiAnimesKMP:composeApp"})
public final class DohRuntimeConfigKt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final DohProviderEndpoint dohProviderEndpoint(String provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        String lowerCase = provider.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        switch (lowerCase.hashCode()) {
            case -1240244679:
                if (lowerCase.equals("google")) {
                    return new DohProviderEndpoint("https://dns.google/dns-query", CollectionsKt.listOf(new String[]{"8.8.8.8", "8.8.4.4"}));
                }
                break;
            case -1144835998:
                if (lowerCase.equals("adguard")) {
                    return new DohProviderEndpoint("https://dns.adguard-dns.com/dns-query", CollectionsKt.listOf(new String[]{"94.140.14.14", "94.140.15.15"}));
                }
                break;
            case 107939794:
                if (lowerCase.equals("quad9")) {
                    return new DohProviderEndpoint("https://dns.quad9.net/dns-query", CollectionsKt.listOf(new String[]{"9.9.9.9", "149.112.112.112"}));
                }
                break;
        }
        return new DohProviderEndpoint("https://cloudflare-dns.com/dns-query", CollectionsKt.listOf(new String[]{"1.1.1.1", "1.0.0.1"}));
    }
}
