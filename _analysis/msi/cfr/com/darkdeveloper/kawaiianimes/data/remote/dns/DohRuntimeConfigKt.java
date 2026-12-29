/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.data.remote.dns;

import com.darkdeveloper.kawaiianimes.data.remote.dns.DohProviderEndpoint;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"dohProviderEndpoint", "Lcom/darkdeveloper/kawaiianimes/data/remote/dns/DohProviderEndpoint;", "provider", "", "KawaiiAnimesKMP:composeApp"})
public final class DohRuntimeConfigKt {
    public static final DohProviderEndpoint dohProviderEndpoint(String provider) {
        Object[] objectArray;
        Intrinsics.checkNotNullParameter((Object)provider, (String)"provider");
        String string2 = objectArray.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"toLowerCase(...)");
        objectArray = string2;
        int n = -1;
        switch (string2.hashCode()) {
            case -1144835998: {
                if (objectArray.equals("adguard")) {
                    n = 1;
                }
                break;
            }
            case -1240244679: {
                if (objectArray.equals("google")) {
                    n = 2;
                }
                break;
            }
            case 107939794: {
                if (objectArray.equals("quad9")) {
                    n = 3;
                }
                break;
            }
        }
        switch (n) {
            case 2: {
                String[] stringArray = new String[2];
                objectArray = stringArray;
                stringArray[0] = "8.8.8.8";
                objectArray[1] = "8.8.4.4";
                return new DohProviderEndpoint("https://dns.google/dns-query", CollectionsKt.listOf((Object[])objectArray));
            }
            case 1: {
                String[] stringArray = new String[2];
                objectArray = stringArray;
                stringArray[0] = "94.140.14.14";
                objectArray[1] = "94.140.15.15";
                return new DohProviderEndpoint("https://dns.adguard-dns.com/dns-query", CollectionsKt.listOf((Object[])objectArray));
            }
            case 3: {
                String[] stringArray = new String[2];
                objectArray = stringArray;
                stringArray[0] = "9.9.9.9";
                objectArray[1] = "149.112.112.112";
                return new DohProviderEndpoint("https://dns.quad9.net/dns-query", CollectionsKt.listOf((Object[])objectArray));
            }
        }
        Object[] objectArray2 = new String[2];
        objectArray = objectArray2;
        objectArray2[0] = "1.1.1.1";
        objectArray[1] = "1.0.0.1";
        return new DohProviderEndpoint("https://cloudflare-dns.com/dns-query", CollectionsKt.listOf((Object[])objectArray));
    }
}

