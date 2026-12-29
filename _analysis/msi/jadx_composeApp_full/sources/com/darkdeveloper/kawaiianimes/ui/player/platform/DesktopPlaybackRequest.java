package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: PlatformPlayer.desktop.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackRequest.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\tHÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eHÖ\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackRequest;", "", "url", "", "headers", "", "isOffline", "", "startPositionMs", "", "bypassCache", "<init>", "(Ljava/lang/String;Ljava/util/Map;ZJZ)V", "getUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "()Z", "getStartPositionMs", "()J", "getBypassCache", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
public final /* data */ class DesktopPlaybackRequest {
    private final String url;
    private final Map<String, String> headers;
    private final boolean isOffline;
    private final long startPositionMs;
    private final boolean bypassCache;

    private String component1() {
        return this.url;
    }

    private Map<String, String> component2() {
        return this.headers;
    }

    private boolean component3() {
        return this.isOffline;
    }

    private long component4() {
        return this.startPositionMs;
    }

    private boolean component5() {
        return this.bypassCache;
    }

    private static DesktopPlaybackRequest copy(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new DesktopPlaybackRequest(url, headers, isOffline, startPositionMs, bypassCache);
    }

    public final String toString() {
        String str = this.url;
        Map<String, String> map = this.headers;
        boolean z = this.isOffline;
        long j = this.startPositionMs;
        boolean z2 = this.bypassCache;
        return "DesktopPlaybackRequest(url=" + str + ", headers=" + map + ", isOffline=" + z + ", startPositionMs=" + j + ", bypassCache=" + str + ")";
    }

    public final int hashCode() {
        return (((((((this.url.hashCode() * 31) + this.headers.hashCode()) * 31) + Boolean.hashCode(this.isOffline)) * 31) + Long.hashCode(this.startPositionMs)) * 31) + Boolean.hashCode(this.bypassCache);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopPlaybackRequest)) {
            return false;
        }
        DesktopPlaybackRequest desktopPlaybackRequest = (DesktopPlaybackRequest) other;
        return Intrinsics.areEqual(this.url, desktopPlaybackRequest.url) && Intrinsics.areEqual(this.headers, desktopPlaybackRequest.headers) && this.isOffline == desktopPlaybackRequest.isOffline && this.startPositionMs == desktopPlaybackRequest.startPositionMs && this.bypassCache == desktopPlaybackRequest.bypassCache;
    }

    public DesktopPlaybackRequest(String url, Map<String, String> map, boolean isOffline, long startPositionMs, boolean bypassCache) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(map, "headers");
        this.url = url;
        this.headers = map;
        this.isOffline = isOffline;
        this.startPositionMs = startPositionMs;
        this.bypassCache = bypassCache;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final boolean isOffline() {
        return this.isOffline;
    }

    public final long getStartPositionMs() {
        return this.startPositionMs;
    }

    public final boolean getBypassCache() {
        return this.bypassCache;
    }

    private static /* synthetic */ DesktopPlaybackRequest copy$default$6347e81(DesktopPlaybackRequest desktopPlaybackRequest, String str, Map map, boolean z, long j, boolean z2, int i) {
        if ((i & 1) != 0) {
            str = desktopPlaybackRequest.url;
        }
        if ((i & 2) != 0) {
            map = desktopPlaybackRequest.headers;
        }
        if ((i & 4) != 0) {
            z = desktopPlaybackRequest.isOffline;
        }
        if ((i & 8) != 0) {
            j = desktopPlaybackRequest.startPositionMs;
        }
        if ((i & 16) != 0) {
            z2 = desktopPlaybackRequest.bypassCache;
        }
        String str2 = str;
        Map map2 = map;
        Intrinsics.checkNotNullParameter(str2, "url");
        Intrinsics.checkNotNullParameter(map2, "headers");
        return new DesktopPlaybackRequest(str2, map2, z, j, z2);
    }
}
