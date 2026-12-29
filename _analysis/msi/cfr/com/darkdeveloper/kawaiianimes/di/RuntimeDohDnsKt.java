/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  okhttp3.ConnectionSpec
 *  okhttp3.OkHttpClient
 *  okhttp3.OkHttpClient$Builder
 */
package com.darkdeveloper.kawaiianimes.di;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import okhttp3.ConnectionSpec;
import okhttp3.OkHttpClient;

@Metadata(mv={2, 4, 0}, k=2, xi=48, d1={"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0000\u00a8\u0006\u0002"}, d2={"createDohBootstrapOkHttpClient", "Lokhttp3/OkHttpClient;", "KawaiiAnimesKMP:composeApp"})
public final class RuntimeDohDnsKt {
    public static final OkHttpClient createDohBootstrapOkHttpClient() {
        return new OkHttpClient.Builder().connectionSpecs(CollectionsKt.listOf((Object)ConnectionSpec.MODERN_TLS)).build();
    }
}

