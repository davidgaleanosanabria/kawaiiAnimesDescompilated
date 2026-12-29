/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "", "serverName", "", "streamUrl", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getServerName", "()Ljava/lang/String;", "getStreamUrl", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class ResolvedServer {
    private final String serverName;
    private final String streamUrl;
    private final Map<String, String> headers;
    @JvmField
    public static final int $stable = 8;

    /*
     * WARNING - void declaration
     */
    public ResolvedServer(String serverName, String streamUrl, Map<String, String> headers) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        this.serverName = var1_1;
        this.streamUrl = var2_2;
        this.headers = var3_3;
    }

    public /* synthetic */ ResolvedServer(String string2, String string3, Map map2, int n) {
        map2 = MapsKt.emptyMap();
        this(string2, string3, map2);
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    private String component1() {
        return this.serverName;
    }

    private String component2() {
        return this.streamUrl;
    }

    private Map<String, String> component3() {
        return this.headers;
    }

    /*
     * WARNING - void declaration
     */
    private static ResolvedServer copy(String serverName, String streamUrl, Map<String, String> headers) {
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        return new ResolvedServer(string2, (String)var1_1, (Map<String, String>)var2_2);
    }

    private static /* synthetic */ ResolvedServer copy$default$4548e55(ResolvedServer object, String string2, String object2, Map map2, int n) {
        if ((n & 1) != 0) {
            string2 = ((ResolvedServer)object).serverName;
        }
        if ((n & 2) != 0) {
            object2 = ((ResolvedServer)object).streamUrl;
        }
        if ((n & 4) != 0) {
            map2 = ((ResolvedServer)object).headers;
        }
        String string3 = string2;
        String string4 = object2;
        object2 = map2;
        string2 = string4;
        object = string3;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)string2, (String)"streamUrl");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"headers");
        return new ResolvedServer((String)object, string2, (Map<String, String>)object2);
    }

    public final String toString() {
        return "ResolvedServer(serverName=" + this.serverName + ", streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
    }

    public final int hashCode() {
        int n = this.serverName.hashCode();
        n = n * 31 + this.streamUrl.hashCode();
        n = n * 31 + ((Object)this.headers).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ResolvedServer resolvedServer;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedServer)) {
            return false;
        }
        resolvedServer = resolvedServer;
        if (!Intrinsics.areEqual((Object)this.serverName, (Object)resolvedServer.serverName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)resolvedServer.streamUrl)) {
            return false;
        }
        return Intrinsics.areEqual(this.headers, resolvedServer.headers);
    }
}

