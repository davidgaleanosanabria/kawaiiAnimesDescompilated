/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.domain.model.DownloadStatus;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\t\n\u0002\b9\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00af\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0005H\u00c6\u0003J\t\u0010:\u001a\u00020\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0005H\u00c6\u0003J\t\u0010>\u001a\u00020\u0005H\u00c6\u0003J\t\u0010?\u001a\u00020\u0005H\u00c6\u0003J\t\u0010@\u001a\u00020\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0005H\u00c6\u0003J\t\u0010B\u001a\u00020\u000fH\u00c6\u0003J\t\u0010C\u001a\u00020\u0011H\u00c6\u0003J\t\u0010D\u001a\u00020\u0013H\u00c6\u0003J\t\u0010E\u001a\u00020\u0013H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00d3\u0001\u0010K\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0014\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010O\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010P\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0011\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010-R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001dR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001dR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001dR\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\u001dR\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\u001dR\u0011\u00104\u001a\u00020\u00058F\u00a2\u0006\u0006\u001a\u0004\b5\u0010\u001fR\u0011\u00106\u001a\u00020\u00038F\u00a2\u0006\u0006\u001a\u0004\b7\u0010\u001d\u00ca\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006Q"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadedEpisode;", "", "id", "", "ownerUserId", "", "animeId", "animeName", "animePoster", "episodeNumber", "episodeId", "language", "serverName", "playerId", "downloadStatus", "Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "downloadProgress", "", "totalBytes", "", "downloadedBytes", "localPath", "streamUrl", "createdAt", "completedAt", "lastError", "<init>", "(Ljava/lang/String;IILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;ILcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;FJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOwnerUserId", "()I", "getAnimeId", "getAnimeName", "getAnimePoster", "getEpisodeNumber", "getEpisodeId", "getLanguage", "getServerName", "getPlayerId", "getDownloadStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/DownloadStatus;", "getDownloadProgress", "()F", "getTotalBytes", "()J", "getDownloadedBytes", "getLocalPath", "getStreamUrl", "getCreatedAt", "getCompletedAt", "getLastError", "progressPercent", "getProgressPercent", "languageName", "getLanguageName", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadedEpisode {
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
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public DownloadedEpisode(String id, int ownerUserId, int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, DownloadStatus downloadStatus, float downloadProgress, long totalBytes, long downloadedBytes, String localPath, String streamUrl, String createdAt, String completedAt, String lastError) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)((Object)downloadStatus), (String)"downloadStatus");
        this.id = var1_1;
        this.ownerUserId = var2_2;
        this.animeId = var3_3;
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

    private /* synthetic */ DownloadedEpisode(String string2, int n, int n2, String string3, String string4, int n3, int n4, int n5, String string5, int n6, DownloadStatus downloadStatus, float f, long l, long l2, String string6, String string7, String string8, String string9, String string10, int n7) {
        if ((n7 & 2) != 0) {
            n = 0;
        }
        if ((n7 & 0x40000) != 0) {
            string10 = null;
        }
        this(string2, n, n2, string3, string4, n3, n4, n5, string5, n6, downloadStatus, f, l, l2, string6, string7, string8, string9, string10);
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
        return (int)(this.downloadProgress * 100.0f);
    }

    public final String getLanguageName() {
        switch (this.language) {
            case 0: {
                return "SUB";
            }
            case 1: {
                return "LAT";
            }
            case 2: {
                return "CAS";
            }
        }
        return "?";
    }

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

    /*
     * WARNING - void declaration
     */
    private static DownloadedEpisode copy(String id, int ownerUserId, int animeId, String animeName, String animePoster, int episodeNumber, int episodeId, int language, String serverName, int playerId, DownloadStatus downloadStatus, float downloadProgress, long totalBytes, long downloadedBytes, String localPath, String streamUrl, String createdAt, String completedAt, String lastError) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)animeName, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)serverName, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)((Object)downloadStatus), (String)"downloadStatus");
        return new DownloadedEpisode(string2, (int)var1_1, (int)var2_2, (String)var3_3, animePoster, episodeNumber, episodeId, language, serverName, playerId, downloadStatus, downloadProgress, totalBytes, downloadedBytes, localPath, streamUrl, createdAt, completedAt, lastError);
    }

    private static /* synthetic */ DownloadedEpisode copy$default$d979e4b(DownloadedEpisode object, String string2, int n, int n2, String string3, String string4, int n3, int n4, int n5, String string5, int n6, DownloadStatus downloadStatus, float f, long l, long l2, String string6, String string7, String string8, String string9, String string10, int n7) {
        if ((n7 & 1) != 0) {
            string2 = ((DownloadedEpisode)object).id;
        }
        if ((n7 & 2) != 0) {
            n = ((DownloadedEpisode)object).ownerUserId;
        }
        if ((n7 & 4) != 0) {
            n2 = ((DownloadedEpisode)object).animeId;
        }
        if ((n7 & 8) != 0) {
            string3 = ((DownloadedEpisode)object).animeName;
        }
        if ((n7 & 0x10) != 0) {
            string4 = ((DownloadedEpisode)object).animePoster;
        }
        if ((n7 & 0x20) != 0) {
            n3 = ((DownloadedEpisode)object).episodeNumber;
        }
        if ((n7 & 0x40) != 0) {
            n4 = ((DownloadedEpisode)object).episodeId;
        }
        if ((n7 & 0x80) != 0) {
            n5 = ((DownloadedEpisode)object).language;
        }
        if ((n7 & 0x100) != 0) {
            string5 = ((DownloadedEpisode)object).serverName;
        }
        if ((n7 & 0x200) != 0) {
            n6 = ((DownloadedEpisode)object).playerId;
        }
        if ((n7 & 0x400) != 0) {
            downloadStatus = ((DownloadedEpisode)object).downloadStatus;
        }
        if ((n7 & 0x800) != 0) {
            f = ((DownloadedEpisode)object).downloadProgress;
        }
        if ((n7 & 0x1000) != 0) {
            l = ((DownloadedEpisode)object).totalBytes;
        }
        if ((n7 & 0x2000) != 0) {
            l2 = ((DownloadedEpisode)object).downloadedBytes;
        }
        if ((n7 & 0x4000) != 0) {
            string6 = ((DownloadedEpisode)object).localPath;
        }
        if ((n7 & 0x8000) != 0) {
            string7 = ((DownloadedEpisode)object).streamUrl;
        }
        if ((n7 & 0x10000) != 0) {
            string8 = ((DownloadedEpisode)object).createdAt;
        }
        if ((n7 & 0x20000) != 0) {
            string9 = ((DownloadedEpisode)object).completedAt;
        }
        if ((n7 & 0x40000) != 0) {
            string10 = ((DownloadedEpisode)object).lastError;
        }
        int n8 = n;
        String string11 = string3;
        int n9 = n3;
        int n10 = n4;
        String string12 = string10;
        String string13 = string9;
        String string14 = string8;
        String string15 = string7;
        String string16 = string6;
        long l3 = l2;
        long l4 = l;
        float f2 = f;
        DownloadStatus downloadStatus2 = downloadStatus;
        int n11 = n6;
        String string17 = string5;
        n4 = n5;
        n3 = n10;
        int n12 = n9;
        string3 = string4;
        String string18 = string11;
        n = n2;
        int n13 = n8;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string18, (String)"animeName");
        Intrinsics.checkNotNullParameter((Object)string17, (String)"serverName");
        Intrinsics.checkNotNullParameter((Object)((Object)downloadStatus2), (String)"downloadStatus");
        return new DownloadedEpisode((String)object, n13, n, string18, string3, n12, n3, n4, string17, n11, downloadStatus2, f2, l4, l3, string16, string15, string14, string13, string12);
    }

    public final String toString() {
        return "DownloadedEpisode(id=" + this.id + ", ownerUserId=" + this.ownerUserId + ", animeId=" + this.animeId + ", animeName=" + this.animeName + ", animePoster=" + this.animePoster + ", episodeNumber=" + this.episodeNumber + ", episodeId=" + this.episodeId + ", language=" + this.language + ", serverName=" + this.serverName + ", playerId=" + this.playerId + ", downloadStatus=" + this.downloadStatus + ", downloadProgress=" + this.downloadProgress + ", totalBytes=" + this.totalBytes + ", downloadedBytes=" + this.downloadedBytes + ", localPath=" + this.localPath + ", streamUrl=" + this.streamUrl + ", createdAt=" + this.createdAt + ", completedAt=" + this.completedAt + ", lastError=" + this.lastError + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + Integer.hashCode(this.ownerUserId);
        n = n * 31 + Integer.hashCode(this.animeId);
        n = n * 31 + this.animeName.hashCode();
        n = n * 31 + (this.animePoster == null ? 0 : this.animePoster.hashCode());
        n = n * 31 + Integer.hashCode(this.episodeNumber);
        n = n * 31 + Integer.hashCode(this.episodeId);
        n = n * 31 + Integer.hashCode(this.language);
        n = n * 31 + this.serverName.hashCode();
        n = n * 31 + Integer.hashCode(this.playerId);
        n = n * 31 + this.downloadStatus.hashCode();
        n = n * 31 + Float.hashCode(this.downloadProgress);
        n = n * 31 + Long.hashCode(this.totalBytes);
        n = n * 31 + Long.hashCode(this.downloadedBytes);
        n = n * 31 + (this.localPath == null ? 0 : this.localPath.hashCode());
        n = n * 31 + (this.streamUrl == null ? 0 : this.streamUrl.hashCode());
        n = n * 31 + (this.createdAt == null ? 0 : this.createdAt.hashCode());
        n = n * 31 + (this.completedAt == null ? 0 : this.completedAt.hashCode());
        n = n * 31 + (this.lastError == null ? 0 : this.lastError.hashCode());
        return n;
    }

    public final boolean equals(Object other) {
        DownloadedEpisode downloadedEpisode;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadedEpisode)) {
            return false;
        }
        downloadedEpisode = downloadedEpisode;
        if (!Intrinsics.areEqual((Object)this.id, (Object)downloadedEpisode.id)) {
            return false;
        }
        if (this.ownerUserId != downloadedEpisode.ownerUserId) {
            return false;
        }
        if (this.animeId != downloadedEpisode.animeId) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animeName, (Object)downloadedEpisode.animeName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.animePoster, (Object)downloadedEpisode.animePoster)) {
            return false;
        }
        if (this.episodeNumber != downloadedEpisode.episodeNumber) {
            return false;
        }
        if (this.episodeId != downloadedEpisode.episodeId) {
            return false;
        }
        if (this.language != downloadedEpisode.language) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.serverName, (Object)downloadedEpisode.serverName)) {
            return false;
        }
        if (this.playerId != downloadedEpisode.playerId) {
            return false;
        }
        if (this.downloadStatus != downloadedEpisode.downloadStatus) {
            return false;
        }
        if (Float.compare(this.downloadProgress, downloadedEpisode.downloadProgress) != 0) {
            return false;
        }
        if (this.totalBytes != downloadedEpisode.totalBytes) {
            return false;
        }
        if (this.downloadedBytes != downloadedEpisode.downloadedBytes) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.localPath, (Object)downloadedEpisode.localPath)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.streamUrl, (Object)downloadedEpisode.streamUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)downloadedEpisode.createdAt)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.completedAt, (Object)downloadedEpisode.completedAt)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.lastError, (Object)downloadedEpisode.lastError);
    }
}

