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
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e\u00a2\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0003H\u00c6\u0003J\t\u0010#\u001a\u00020\u0003H\u00c6\u0003J\t\u0010$\u001a\u00020\u0005H\u00c6\u0003J\t\u0010%\u001a\u00020\u0003H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eH\u00c6\u0003J{\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eH\u00c6\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010,\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010-\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00ca\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006."}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "", "animeId", "", "animeName", "", "animePoster", "episodeNumber", "episodeId", "language", "serverName", "playerId", "streamUrl", "headers", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/util/Map;)V", "getAnimeId", "()I", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getEpisodeNumber", "getEpisodeId", "getLanguage", "getServerName", "getPlayerId", "getStreamUrl", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=0)
public final class DownloadRequest {
    private final int animeId;
    private final String animeName;
    private final String animePoster;
    private final int episodeNumber;
    private final int episodeId;
    private final int language;
    private final String serverName;
    private final int playerId;
    private final String streamUrl;
    private final Map<String, String> headers;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private DownloadRequest(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, String streamUrl, Map<String, String> headers) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        this.animeId = var1_1;
        this.animeName = var2_2;
        this.animePoster = var3_3;
        this.episodeNumber = episodeNumber;
        this.episodeId = episodeId;
        this.language = language;
        this.serverName = serverName;
        this.playerId = playerId;
        this.streamUrl = streamUrl;
        this.headers = headers;
    }

    private /* synthetic */ DownloadRequest(int n, String string2, String string3, int n2, int n3, int n4, String string4, int n5, String string5, Map map2, int n6) {
        if ((n6 & 0x200) != 0) {
            map2 = MapsKt.emptyMap();
        }
        this(n, string2, string3, n2, n3, n4, string4, n5, string5, map2);
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    public final String getAnimeName() {
        return this.animeName;
    }

    public final String getAnimePoster() {
        return this.animePoster;
    }

    public final int getEpisodeNumber() {
        return this.episodeNumber;
    }

    public final int getEpisodeId() {
        return this.episodeId;
    }

    public final int getLanguage() {
        return this.language;
    }

    public final String getServerName() {
        return this.serverName;
    }

    public final int getPlayerId() {
        return this.playerId;
    }

    public final String getStreamUrl() {
        return this.streamUrl;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    private int component1() {
        return this.animeId;
    }

    private String component2() {
        return this.animeName;
    }

    private String component3() {
        return this.animePoster;
    }

    private int component4() {
        return this.episodeNumber;
    }

    private int component5() {
        return this.episodeId;
    }

    private int component6() {
        return this.language;
    }

    private String component7() {
        return this.serverName;
    }

    private int component8() {
        return this.playerId;
    }

    private String component9() {
        return this.streamUrl;
    }

    private Map<String, String> component10() {
        return this.headers;
    }

    /*
     * WARNING - void declaration
     */
    private static DownloadRequest copy(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, String streamUrl, Map<String, String> headers) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)streamUrl, (String)"streamUrl");
        Intrinsics.checkNotNullParameter(headers, (String)"headers");
        return new DownloadRequest(n, (String)var1_1, (String)var2_2, (int)var3_3, episodeId, language, serverName, playerId, streamUrl, headers);
    }

    private static /* synthetic */ DownloadRequest copy$default$6955764a(DownloadRequest downloadRequest, int n, String string2, String string3, int n2, int n3, int n4, String string4, int n5, String object, Map map2, int n6) {
        if ((n6 & 1) != 0) {
            n = downloadRequest.animeId;
        }
        if ((n6 & 2) != 0) {
            string2 = downloadRequest.animeName;
        }
        if ((n6 & 4) != 0) {
            string3 = downloadRequest.animePoster;
        }
        if ((n6 & 8) != 0) {
            n2 = downloadRequest.episodeNumber;
        }
        if ((n6 & 0x10) != 0) {
            n3 = downloadRequest.episodeId;
        }
        if ((n6 & 0x20) != 0) {
            n4 = downloadRequest.language;
        }
        if ((n6 & 0x40) != 0) {
            string4 = downloadRequest.serverName;
        }
        if ((n6 & 0x80) != 0) {
            n5 = downloadRequest.playerId;
        }
        if ((n6 & 0x100) != 0) {
            object = downloadRequest.streamUrl;
        }
        if ((n6 & 0x200) != 0) {
            map2 = downloadRequest.headers;
        }
        String string5 = string2;
        int n7 = n2;
        int n8 = n3;
        String string6 = object;
        object = map2;
        String string7 = string6;
        int n9 = n5;
        String string8 = string4;
        n3 = n4;
        n2 = n8;
        int n10 = n7;
        string2 = string3;
        String string9 = string5;
        int n11 = n;
        Intrinsics.checkNotNullParameter((Object)string9, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)string8, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)string7, (String)"streamUrl");
        Intrinsics.checkNotNullParameter((Object)object, (String)"headers");
        return new DownloadRequest(n11, string9, string2, n10, n2, n3, string8, n9, string7, (Map<String, String>)object);
    }

    public final String toString() {
        return "DownloadRequest(animeId=" + this.animeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", episodeNumber=" + this.episodeNumber + ", episodeId=" + this.episodeId + ", language=" + this.language + ", serverName=" + this.serverName + ", playerId=" + this.playerId + ", streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.animeId);
        n = n * 31 + this.animeName.hashCode();
        n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        n = n * 31 + Integer.hashCode(this.episodeId);
        n = n * 31 + Integer.hashCode(this.language);
        n = n * 31 + this.serverName.hashCode();
        n = n * 31 + Integer.hashCode(this.playerId);
        n = n * 31 + this.streamUrl.hashCode();
        n = n * 31 + ((Object)this.headers).hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        DownloadRequest downloadRequest;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadRequest)) {
            return false;
        }
        downloadRequest = downloadRequest;
        if (this.animeId != downloadRequest.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeName, (Object)downloadRequest.animeName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animePoster, (Object)downloadRequest.animePoster)) {
            return false;
        }
        if (this.episodeNumber != downloadRequest.episodeNumber) {
            return false;
        }
        if (this.episodeId != downloadRequest.episodeId) {
            return false;
        }
        if (this.language != downloadRequest.language) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.serverName, (Object)downloadRequest.serverName)) {
            return false;
        }
        if (this.playerId != downloadRequest.playerId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)downloadRequest.streamUrl)) {
            return false;
        }
        return Intrinsics.areEqual(this.headers, downloadRequest.headers);
    }
}

