/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u0007\u00a2\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\tH\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003JG\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001d\u001a\u00020\u001eH\u00d6\u0081\u0004J\n\u0010\u001f\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0011R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/DesktopPlaybackRequest;", "", "url", "", "headers", "", "isOffline", "", "startPositionMs", "", "bypassCache", "<init>", "(Ljava/lang/String;Ljava/util/Map;ZJZ)V", "getUrl", "()Ljava/lang/String;", "getHeaders", "()Ljava/util/Map;", "()Z", "getStartPositionMs", "()J", "getBypassCache", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp"})
final class DesktopPlaybackRequest {
    private final String url;
    private final Map<String, String> headers;
    private final boolean isOffline;
    private final long startPositionMs;
    private final boolean bypassCache;

    /*
     * WARNING - void declaration
     */
    public DesktopPlaybackRequest(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        this.url = var1_1;
        this.headers = var2_2;
        this.isOffline = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static DesktopPlaybackRequest copy(String url, Map<String, String> headers, boolean isOffline, long startPositionMs, boolean bypassCache) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        return new DesktopPlaybackRequest(string2, (Map<String, String>)var1_1, (boolean)var2_2, (long)var3_3, bypassCache);
    }

    private static /* synthetic */ DesktopPlaybackRequest copy$default$6347e81(DesktopPlaybackRequest object, String object2, Map map2, boolean bl, long l, boolean bl2, int n) {
        if ((n & 1) != 0) {
            object2 = ((DesktopPlaybackRequest)object).url;
        }
        if ((n & 2) != 0) {
            map2 = ((DesktopPlaybackRequest)object).headers;
        }
        if ((n & 4) != 0) {
            bl = ((DesktopPlaybackRequest)object).isOffline;
        }
        if ((n & 8) != 0) {
            l = ((DesktopPlaybackRequest)object).startPositionMs;
        }
        if ((n & 0x10) != 0) {
            bl2 = ((DesktopPlaybackRequest)object).bypassCache;
        }
        String string2 = object2;
        boolean bl3 = bl;
        bl = bl2;
        long l2 = l;
        boolean bl4 = bl3;
        object2 = map2;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)string2, (String)"url");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"headers");
        return new DesktopPlaybackRequest((String)object, (Map<String, String>)object2, bl4, l2, bl);
    }

    public final String toString() {
        return "DesktopPlaybackRequest(url=" + this.url + ", headers=" + this.headers + ", isOffline=" + this.isOffline + ", startPositionMs=" + this.startPositionMs + ", bypassCache=" + this.bypassCache + ")";
    }

    public final int hashCode() {
        int n = this.url.hashCode();
        n = n * 31 + ((Object)this.headers).hashCode();
        n = n * 31 + Boolean.hashCode(this.isOffline);
        n = n * 31 + Long.hashCode(this.startPositionMs);
        n = n * 31 + Boolean.hashCode(this.bypassCache);
        return n;
    }

    public final boolean equals(Object other) {
        DesktopPlaybackRequest desktopPlaybackRequest;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopPlaybackRequest)) {
            return false;
        }
        desktopPlaybackRequest = desktopPlaybackRequest;
        if (!Intrinsics.areEqual((Object)this.url, (Object)desktopPlaybackRequest.url)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.headers, desktopPlaybackRequest.headers)) {
            return false;
        }
        if (this.isOffline != desktopPlaybackRequest.isOffline) {
            return false;
        }
        if (this.startPositionMs != desktopPlaybackRequest.startPositionMs) {
            return false;
        }
        return this.bypassCache == desktopPlaybackRequest.bypassCache;
    }
}

