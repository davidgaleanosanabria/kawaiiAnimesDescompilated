package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadRequest.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010$\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0005HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0005HÆ\u0003J\u0015\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eHÆ\u0003J{\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\u0014\b\u0002\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000eHÆ\u0001J\u0014\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010,\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010-\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0012R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0012R\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u001d\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dÊ\u0001\f\b/\u0012\b\b0\u0012\u0004\b\u0003\u0010\u0000¨\u0006."}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadRequest;", "", "animeId", "", "animeName", "", "animePoster", "episodeNumber", "episodeId", "language", "serverName", "playerId", "streamUrl", "headers", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILjava/lang/String;Ljava/util/Map;)V", "getAnimeId", "()I", "getAnimeName", "()Ljava/lang/String;", "getAnimePoster", "getEpisodeNumber", "getEpisodeId", "getLanguage", "getServerName", "getPlayerId", "getStreamUrl", "getHeaders", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadRequest {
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

    private static DownloadRequest copy(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, String streamUrl, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(headers, "headers");
        return new DownloadRequest(animeId, animeName, animePoster, episodeNumber, episodeId, language, serverName, playerId, streamUrl, headers);
    }

    public final String toString() {
        return "DownloadRequest(animeId=" + this.animeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", episodeNumber=" + this.episodeNumber + ", episodeId=" + this.episodeId + ", language=" + this.language + ", serverName=" + this.serverName + ", playerId=" + this.playerId + ", streamUrl=" + this.streamUrl + ", headers=" + this.headers + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((Integer.hashCode(this.animeId) * 31) + this.animeName.hashCode()) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + Integer.hashCode(this.episodeId)) * 31) + Integer.hashCode(this.language)) * 31) + this.serverName.hashCode()) * 31) + Integer.hashCode(this.playerId)) * 31) + this.streamUrl.hashCode()) * 31) + this.headers.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadRequest)) {
            return false;
        }
        DownloadRequest downloadRequest = (DownloadRequest) other;
        return this.animeId == downloadRequest.animeId && Intrinsics.areEqual(this.animeName, downloadRequest.animeName) && Intrinsics.areEqual(this.animePoster, downloadRequest.animePoster) && this.episodeNumber == downloadRequest.episodeNumber && this.episodeId == downloadRequest.episodeId && this.language == downloadRequest.language && Intrinsics.areEqual(this.serverName, downloadRequest.serverName) && this.playerId == downloadRequest.playerId && Intrinsics.areEqual(this.streamUrl, downloadRequest.streamUrl) && Intrinsics.areEqual(this.headers, downloadRequest.headers);
    }

    private DownloadRequest(int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, String streamUrl, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(streamUrl, "streamUrl");
        Intrinsics.checkNotNullParameter(map, "headers");
        this.animeId = animeId;
        this.animeName = animeName;
        this.animePoster = animePoster;
        this.episodeNumber = episodeNumber;
        this.episodeId = episodeId;
        this.language = language;
        this.serverName = serverName;
        this.playerId = playerId;
        this.streamUrl = streamUrl;
        this.headers = map;
    }

    private /* synthetic */ DownloadRequest(int i, String str, String str2, int i2, int i3, int i4, String str3, int i5, String str4, Map map, int i6) {
        this(i, str, str2, i2, i3, i4, str3, i5, str4, (i6 & 512) != 0 ? MapsKt.emptyMap() : map);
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

    private static /* synthetic */ DownloadRequest copy$default$6955764a(DownloadRequest downloadRequest, int i, String str, String str2, int i2, int i3, int i4, String str3, int i5, String str4, Map map, int i6) {
        if ((i6 & 1) != 0) {
            i = downloadRequest.animeId;
        }
        if ((i6 & 2) != 0) {
            str = downloadRequest.animeName;
        }
        if ((i6 & 4) != 0) {
            str2 = downloadRequest.animePoster;
        }
        if ((i6 & 8) != 0) {
            i2 = downloadRequest.episodeNumber;
        }
        if ((i6 & 16) != 0) {
            i3 = downloadRequest.episodeId;
        }
        if ((i6 & 32) != 0) {
            i4 = downloadRequest.language;
        }
        if ((i6 & 64) != 0) {
            str3 = downloadRequest.serverName;
        }
        if ((i6 & 128) != 0) {
            i5 = downloadRequest.playerId;
        }
        if ((i6 & 256) != 0) {
            str4 = downloadRequest.streamUrl;
        }
        if ((i6 & 512) != 0) {
            map = downloadRequest.headers;
        }
        String str5 = str;
        String str6 = str3;
        String str7 = str4;
        Map map2 = map;
        Intrinsics.checkNotNullParameter(str5, "animeName");
        Intrinsics.checkNotNullParameter(str6, "serverName");
        Intrinsics.checkNotNullParameter(str7, "streamUrl");
        Intrinsics.checkNotNullParameter(map2, "headers");
        return new DownloadRequest(i, str5, str2, i2, i3, i4, str6, i5, str7, map2);
    }
}
