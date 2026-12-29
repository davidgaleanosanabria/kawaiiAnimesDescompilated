package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedEpisode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¯\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0005HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0005HÆ\u0003J\t\u0010?\u001a\u00020\u0005HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0005HÆ\u0003J\t\u0010B\u001a\u00020\u000fHÆ\u0003J\t\u0010C\u001a\u00020\u0011HÆ\u0003J\t\u0010D\u001a\u00020\u0013HÆ\u0003J\t\u0010E\u001a\u00020\u0013HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003JÓ\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0014\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010O\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010P\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u00104\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\b5\u0010\u001fR\u0011\u00106\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b7\u0010\u001dÊ\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0002¨\u0006Q"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "", "id", "", "ownerUserId", "", "animeId", "animeName", "animePoster", "episodeNumber", "episodeId", "language", "serverName", "playerId", "downloadStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "downloadProgress", "", "totalBytes", "", "downloadedBytes", "localPath", "streamUrl", "createdAt", "completedAt", "lastError", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;FJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOwnerUserId", "()I", "getAnimeId", "getAnimeName", "getAnimePoster", "getEpisodeNumber", "getEpisodeId", "getLanguage", "getServerName", "getPlayerId", "getDownloadStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "getDownloadProgress", "()F", "getTotalBytes", "()J", "getDownloadedBytes", "getLocalPath", "getStreamUrl", "getCreatedAt", "getCompletedAt", "getLastError", "progressPercent", "getProgressPercent", "languageName", "getLanguageName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadedEpisode {
    private final String id;
    private final int ownerUserId;
    private final int animeId;
    private final String animeName;
    private final String animePoster;
    private final int episodeNumber;
    private final int episodeId;
    private final int language;
    private final String serverName;
    private final int playerId;
    private final DownloadStatus downloadStatus;
    private final float downloadProgress;
    private final long totalBytes;
    private final long downloadedBytes;
    private final String localPath;
    private final String streamUrl;
    private final String createdAt;
    private final String completedAt;
    private final String lastError;

    @JvmField
    public static final int $stable = 0;

    private String component1() {
        return this.id;
    }

    private int component2() {
        return this.ownerUserId;
    }

    private int component3() {
        return this.animeId;
    }

    private String component4() {
        return this.animeName;
    }

    private String component5() {
        return this.animePoster;
    }

    private int component6() {
        return this.episodeNumber;
    }

    private int component7() {
        return this.episodeId;
    }

    private int component8() {
        return this.language;
    }

    private String component9() {
        return this.serverName;
    }

    private int component10() {
        return this.playerId;
    }

    private DownloadStatus component11() {
        return this.downloadStatus;
    }

    private float component12() {
        return this.downloadProgress;
    }

    private long component13() {
        return this.totalBytes;
    }

    private long component14() {
        return this.downloadedBytes;
    }

    private String component15() {
        return this.localPath;
    }

    private String component16() {
        return this.streamUrl;
    }

    private String component17() {
        return this.createdAt;
    }

    private String component18() {
        return this.completedAt;
    }

    private String component19() {
        return this.lastError;
    }

    private static DownloadedEpisode copy(String id, int ownerUserId, int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, DownloadStatus downloadStatus, float downloadProgress, long totalBytes, long downloadedBytes, String localPath, String streamUrl, String createdAt, String completedAt, String lastError) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        return new DownloadedEpisode(id, ownerUserId, animeId, animeName, animePoster, episodeNumber, episodeId, language, serverName, playerId, downloadStatus, downloadProgress, totalBytes, downloadedBytes, localPath, streamUrl, createdAt, completedAt, lastError);
    }

    public final String toString() {
        String str = this.id;
        int i = this.ownerUserId;
        int i2 = this.animeId;
        String str2 = this.animeName;
        String str3 = this.animePoster;
        int i3 = this.episodeNumber;
        int i4 = this.episodeId;
        int i5 = this.language;
        String str4 = this.serverName;
        int i6 = this.playerId;
        DownloadStatus downloadStatus = this.downloadStatus;
        float f = this.downloadProgress;
        long j = this.totalBytes;
        long j2 = this.downloadedBytes;
        String str5 = this.localPath;
        String str6 = this.streamUrl;
        String str7 = this.createdAt;
        String str8 = this.completedAt;
        String str9 = this.lastError;
        return "DownloadedEpisode(id=" + str + ", ownerUserId=" + i + ", animeId=" + i2 + ", animeName=" + str2 + ", animePoster=" + str3 + ", episodeNumber=" + i3 + ", episodeId=" + i4 + ", language=" + i5 + ", serverName=" + str4 + ", playerId=" + i6 + ", downloadStatus=" + downloadStatus + ", downloadProgress=" + f + ", totalBytes=" + j + ", downloadedBytes=" + str + ", localPath=" + j2 + ", streamUrl=" + str + ", createdAt=" + str5 + ", completedAt=" + str6 + ", lastError=" + str7 + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.ownerUserId)) * 31) + Integer.hashCode(this.animeId)) * 31) + this.animeName.hashCode()) * 31) + (this.animePoster == null ? 0 : this.animePoster.hashCode())) * 31) + Integer.hashCode(this.episodeNumber)) * 31) + Integer.hashCode(this.episodeId)) * 31) + Integer.hashCode(this.language)) * 31) + this.serverName.hashCode()) * 31) + Integer.hashCode(this.playerId)) * 31) + this.downloadStatus.hashCode()) * 31) + Float.hashCode(this.downloadProgress)) * 31) + Long.hashCode(this.totalBytes)) * 31) + Long.hashCode(this.downloadedBytes)) * 31) + (this.localPath == null ? 0 : this.localPath.hashCode())) * 31) + (this.streamUrl == null ? 0 : this.streamUrl.hashCode())) * 31) + (this.createdAt == null ? 0 : this.createdAt.hashCode())) * 31) + (this.completedAt == null ? 0 : this.completedAt.hashCode())) * 31) + (this.lastError == null ? 0 : this.lastError.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadedEpisode)) {
            return false;
        }
        DownloadedEpisode downloadedEpisode = (DownloadedEpisode) other;
        return Intrinsics.areEqual(this.id, downloadedEpisode.id) && this.ownerUserId == downloadedEpisode.ownerUserId && this.animeId == downloadedEpisode.animeId && Intrinsics.areEqual(this.animeName, downloadedEpisode.animeName) && Intrinsics.areEqual(this.animePoster, downloadedEpisode.animePoster) && this.episodeNumber == downloadedEpisode.episodeNumber && this.episodeId == downloadedEpisode.episodeId && this.language == downloadedEpisode.language && Intrinsics.areEqual(this.serverName, downloadedEpisode.serverName) && this.playerId == downloadedEpisode.playerId && this.downloadStatus == downloadedEpisode.downloadStatus && Float.compare(this.downloadProgress, downloadedEpisode.downloadProgress) == 0 && this.totalBytes == downloadedEpisode.totalBytes && this.downloadedBytes == downloadedEpisode.downloadedBytes && Intrinsics.areEqual(this.localPath, downloadedEpisode.localPath) && Intrinsics.areEqual(this.streamUrl, downloadedEpisode.streamUrl) && Intrinsics.areEqual(this.createdAt, downloadedEpisode.createdAt) && Intrinsics.areEqual(this.completedAt, downloadedEpisode.completedAt) && Intrinsics.areEqual(this.lastError, downloadedEpisode.lastError);
    }

    public DownloadedEpisode(String id, int ownerUserId, int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, DownloadStatus downloadStatus, float downloadProgress, long totalBytes, long downloadedBytes, String localPath, String streamUrl, String createdAt, String completedAt, String lastError) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(animeName, "animeName");
        Intrinsics.checkNotNullParameter(serverName, "serverName");
        Intrinsics.checkNotNullParameter(downloadStatus, "downloadStatus");
        this.id = id;
        this.ownerUserId = ownerUserId;
        this.animeId = animeId;
        this.animeName = animeName;
        this.animePoster = animePoster;
        this.episodeNumber = episodeNumber;
        this.episodeId = episodeId;
        this.language = language;
        this.serverName = serverName;
        this.playerId = playerId;
        this.downloadStatus = downloadStatus;
        this.downloadProgress = downloadProgress;
        this.totalBytes = totalBytes;
        this.downloadedBytes = downloadedBytes;
        this.localPath = localPath;
        this.streamUrl = streamUrl;
        this.createdAt = createdAt;
        this.completedAt = completedAt;
        this.lastError = lastError;
    }

    private /* synthetic */ DownloadedEpisode(String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, String str4, int i6, DownloadStatus downloadStatus, float f, long j, long j2, String str5, String str6, String str7, String str8, String str9, int i7) {
        this(str, (i7 & 2) != 0 ? 0 : i, i2, str2, str3, i3, i4, i5, str4, i6, downloadStatus, f, j, j2, str5, str6, str7, str8, (i7 & User32.WS_THICKFRAME) != 0 ? null : str9);
    }

    public final String getId() {
        return this.id;
    }

    private int getOwnerUserId() {
        return this.ownerUserId;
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

    private int getEpisodeId() {
        return this.episodeId;
    }

    public final int getLanguage() {
        return this.language;
    }

    public final String getServerName() {
        return this.serverName;
    }

    private int getPlayerId() {
        return this.playerId;
    }

    public final DownloadStatus getDownloadStatus() {
        return this.downloadStatus;
    }

    public final float getDownloadProgress() {
        return this.downloadProgress;
    }

    public final long getTotalBytes() {
        return this.totalBytes;
    }

    public final long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    public final String getLocalPath() {
        return this.localPath;
    }

    private String getStreamUrl() {
        return this.streamUrl;
    }

    private String getCreatedAt() {
        return this.createdAt;
    }

    private String getCompletedAt() {
        return this.completedAt;
    }

    public final String getLastError() {
        return this.lastError;
    }

    public final int getProgressPercent() {
        return (int) (this.downloadProgress * 100.0f);
    }

    public final String getLanguageName() {
        switch (this.language) {
            case 0:
                return "SUB";
            case 1:
                return "LAT";
            case 2:
                return "CAS";
            default:
                return "?";
        }
    }

    private static /* synthetic */ DownloadedEpisode copy$default$d979e4b(DownloadedEpisode downloadedEpisode, String str, int i, int i2, String str2, String str3, int i3, int i4, int i5, String str4, int i6, DownloadStatus downloadStatus, float f, long j, long j2, String str5, String str6, String str7, String str8, String str9, int i7) {
        if ((i7 & 1) != 0) {
            str = downloadedEpisode.id;
        }
        if ((i7 & 2) != 0) {
            i = downloadedEpisode.ownerUserId;
        }
        if ((i7 & 4) != 0) {
            i2 = downloadedEpisode.animeId;
        }
        if ((i7 & 8) != 0) {
            str2 = downloadedEpisode.animeName;
        }
        if ((i7 & 16) != 0) {
            str3 = downloadedEpisode.animePoster;
        }
        if ((i7 & 32) != 0) {
            i3 = downloadedEpisode.episodeNumber;
        }
        if ((i7 & 64) != 0) {
            i4 = downloadedEpisode.episodeId;
        }
        if ((i7 & 128) != 0) {
            i5 = downloadedEpisode.language;
        }
        if ((i7 & 256) != 0) {
            str4 = downloadedEpisode.serverName;
        }
        if ((i7 & 512) != 0) {
            i6 = downloadedEpisode.playerId;
        }
        if ((i7 & 1024) != 0) {
            downloadStatus = downloadedEpisode.downloadStatus;
        }
        if ((i7 & 2048) != 0) {
            f = downloadedEpisode.downloadProgress;
        }
        if ((i7 & 4096) != 0) {
            j = downloadedEpisode.totalBytes;
        }
        if ((i7 & 8192) != 0) {
            j2 = downloadedEpisode.downloadedBytes;
        }
        if ((i7 & 16384) != 0) {
            str5 = downloadedEpisode.localPath;
        }
        if ((i7 & 32768) != 0) {
            str6 = downloadedEpisode.streamUrl;
        }
        if ((i7 & 65536) != 0) {
            str7 = downloadedEpisode.createdAt;
        }
        if ((i7 & 131072) != 0) {
            str8 = downloadedEpisode.completedAt;
        }
        if ((i7 & User32.WS_THICKFRAME) != 0) {
            str9 = downloadedEpisode.lastError;
        }
        String str10 = str;
        String str11 = str2;
        String str12 = str4;
        DownloadStatus downloadStatus2 = downloadStatus;
        Intrinsics.checkNotNullParameter(str10, "id");
        Intrinsics.checkNotNullParameter(str11, "animeName");
        Intrinsics.checkNotNullParameter(str12, "serverName");
        Intrinsics.checkNotNullParameter(downloadStatus2, "downloadStatus");
        return new DownloadedEpisode(str10, i, i2, str11, str3, i3, i4, i5, str12, i6, downloadStatus2, f, j, j2, str5, str6, str7, str8, str9);
    }
}
