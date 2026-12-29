package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerUiState.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0003J3\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/ResolvedServer;", "", "serverName", "", "streamUrl", "headers", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getServerName", "()Ljava/lang/String;", "getStreamUrl", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ResolvedServer {
    private final String serverName;
    private final String streamUrl;
    private final Map<String, String> headers;

    @JvmField
    public static final int $stable = 8;

    private String component1() {
        return this.serverName;
    }

    private String component2() {
        return this.streamUrl;
    }

    private Map<String, String> component3() {
        return this.headers;
    }

    private static ResolvedServer copy(String serverName, String streamUrl, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new ResolvedServer(serverName, streamUrl, headers);
    }

    public final String toString() {
        return "ResolvedServer(serverName=" + this.serverName + ", streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
    }

    public final int hashCode() {
        return (((this.serverName.hashCode() * 31) + this.streamUrl.hashCode()) * 31) + this.headers.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResolvedServer)) {
            return false;
        }
        ResolvedServer resolvedServer = (ResolvedServer) other;
        return Intrinsics.areEqual(this.serverName, resolvedServer.serverName) && Intrinsics.areEqual(this.streamUrl, resolvedServer.streamUrl) && Intrinsics.areEqual(this.headers, resolvedServer.headers);
    }

    public ResolvedServer(String serverName, String streamUrl, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(map, "headers");
        this.serverName = serverName;
        this.streamUrl = streamUrl;
        this.headers = map;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }

    public /* synthetic */ ResolvedServer(String str, String str2, Map map, int i) {
        this(str, str2, MapsKt.emptyMap());
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    private static /* synthetic */ ResolvedServer copy$default$4548e55(ResolvedServer resolvedServer, String str, String str2, Map map, int i) {
        if ((i & 1) != 0) {
            str = resolvedServer.serverName;
        }
        if ((i & 2) != 0) {
            str2 = resolvedServer.streamUrl;
        }
        if ((i & 4) != 0) {
            map = resolvedServer.headers;
        }
        String str3 = str;
        String str4 = str2;
        Map map2 = map;
        Intrinsics.checkNotNullParameter(str3, "serverName");
        Intrinsics.checkNotNullParameter(str4, "streamUrl");
        Intrinsics.checkNotNullParameter(map2, "headers");
        return new ResolvedServer(str3, str4, map2);
    }
}
