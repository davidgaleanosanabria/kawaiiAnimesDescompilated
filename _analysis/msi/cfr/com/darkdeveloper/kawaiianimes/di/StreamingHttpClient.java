/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  io.ktor.client.HttpClient
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.di;

import androidx.compose.runtime.internal.StabilityInferred;
import io.ktor.client.HttpClient;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00ca\u0001\f\b\t\u0012\b\b\n\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\b"}, d2={"Lcom/darkdeveloper/kawaiianimes/di/StreamingHttpClient;", "", "client", "Lio/ktor/client/HttpClient;", "<init>", "(Lio/ktor/client/HttpClient;)V", "getClient", "()Lio/ktor/client/HttpClient;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class StreamingHttpClient {
    private final HttpClient client;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public StreamingHttpClient(HttpClient client) {
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)client, (String)"client");
        this.client = var1_1;
    }

    public final HttpClient getClient() {
        return this.client;
    }
}

