package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: DownloadedEpisodeEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001KB©\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003HÆ\u0003J\t\u00103\u001a\u00020\u0005HÆ\u0003J\t\u00104\u001a\u00020\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0005HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\t\u00108\u001a\u00020\u0005HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0005HÆ\u0003J\t\u0010;\u001a\u00020\u0005HÆ\u0003J\t\u0010<\u001a\u00020\u000fHÆ\u0003J\t\u0010=\u001a\u00020\u0011HÆ\u0003J\t\u0010>\u001a\u00020\u0011HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010D\u001a\u00020\u0005HÆ\u0003JÑ\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0005HÆ\u0001J\u0014\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010I\u001a\u00020\u0005HÖ\u0081\u0004J\n\u0010J\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001eÊ\u0001\f\bM\u0012\b\bN\u0012\u0004\b\u0003\u0010\u0002¨\u0006L"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity;", "", "id", "", "anime_id", "", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "download_progress", "", "total_bytes", "", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at", "last_error", "owner_user_id", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getAnime_id", "()I", "getAnime_name", "getAnime_poster", "getEpisode_number", "getEpisode_id", "getLanguage", "getServer_name", "getPlayer_id", "getDownload_status", "getDownload_progress", "()D", "getTotal_bytes", "()J", "getDownloaded_bytes", "getLocal_path", "getStream_url", "getCreated_at", "getCompleted_at", "getLast_error", "getOwner_user_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DownloadedEpisodeEntity {
    private final String id;
    private final int anime_id;
    private final String anime_name;
    private final String anime_poster;
    private final int episode_number;
    private final int episode_id;
    private final int language;
    private final String server_name;
    private final int player_id;
    private final int download_status;
    private final double download_progress;
    private final long total_bytes;
    private final long downloaded_bytes;
    private final String local_path;
    private final String stream_url;
    private final String created_at;
    private final String completed_at;
    private final String last_error;
    private final int owner_user_id;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.id;
    }

    private int component2() {
        return this.anime_id;
    }

    private String component3() {
        return this.anime_name;
    }

    private String component4() {
        return this.anime_poster;
    }

    private int component5() {
        return this.episode_number;
    }

    private int component6() {
        return this.episode_id;
    }

    private int component7() {
        return this.language;
    }

    private String component8() {
        return this.server_name;
    }

    private int component9() {
        return this.player_id;
    }

    private int component10() {
        return this.download_status;
    }

    private double component11() {
        return this.download_progress;
    }

    private long component12() {
        return this.total_bytes;
    }

    private long component13() {
        return this.downloaded_bytes;
    }

    private String component14() {
        return this.local_path;
    }

    private String component15() {
        return this.stream_url;
    }

    private String component16() {
        return this.created_at;
    }

    private String component17() {
        return this.completed_at;
    }

    private String component18() {
        return this.last_error;
    }

    private int component19() {
        return this.owner_user_id;
    }

    private static DownloadedEpisodeEntity copy(String id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error, int owner_user_id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        return new DownloadedEpisodeEntity(id, anime_id, anime_name, anime_poster, episode_number, episode_id, language, server_name, player_id, download_status, download_progress, total_bytes, downloaded_bytes, local_path, stream_url, created_at, completed_at, last_error, owner_user_id);
    }

    public final String toString() {
        String str = this.id;
        int i = this.anime_id;
        String str2 = this.anime_name;
        String str3 = this.anime_poster;
        int i2 = this.episode_number;
        int i3 = this.episode_id;
        int i4 = this.language;
        String str4 = this.server_name;
        int i5 = this.player_id;
        int i6 = this.download_status;
        double d = this.download_progress;
        long j = this.total_bytes;
        long j2 = this.downloaded_bytes;
        String str5 = this.local_path;
        String str6 = this.stream_url;
        String str7 = this.created_at;
        String str8 = this.completed_at;
        String str9 = this.last_error;
        int i7 = this.owner_user_id;
        return "DownloadedEpisodeEntity(id=" + str + ", anime_id=" + i + ", anime_name=" + str2 + ", anime_poster=" + str3 + ", episode_number=" + i2 + ", episode_id=" + i3 + ", language=" + i4 + ", server_name=" + str4 + ", player_id=" + i5 + ", download_status=" + i6 + ", download_progress=" + d + ", total_bytes=" + str + ", downloaded_bytes=" + j + ", local_path=" + str + ", stream_url=" + j2 + ", created_at=" + str + ", completed_at=" + str5 + ", last_error=" + str6 + ", owner_user_id=" + str7 + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((this.id.hashCode() * 31) + Integer.hashCode(this.anime_id)) * 31) + this.anime_name.hashCode()) * 31) + (this.anime_poster == null ? 0 : this.anime_poster.hashCode())) * 31) + Integer.hashCode(this.episode_number)) * 31) + Integer.hashCode(this.episode_id)) * 31) + Integer.hashCode(this.language)) * 31) + this.server_name.hashCode()) * 31) + Integer.hashCode(this.player_id)) * 31) + Integer.hashCode(this.download_status)) * 31) + Double.hashCode(this.download_progress)) * 31) + Long.hashCode(this.total_bytes)) * 31) + Long.hashCode(this.downloaded_bytes)) * 31) + (this.local_path == null ? 0 : this.local_path.hashCode())) * 31) + (this.stream_url == null ? 0 : this.stream_url.hashCode())) * 31) + this.created_at.hashCode()) * 31) + (this.completed_at == null ? 0 : this.completed_at.hashCode())) * 31) + (this.last_error == null ? 0 : this.last_error.hashCode())) * 31) + Integer.hashCode(this.owner_user_id);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadedEpisodeEntity)) {
            return false;
        }
        DownloadedEpisodeEntity downloadedEpisodeEntity = (DownloadedEpisodeEntity) other;
        return Intrinsics.areEqual(this.id, downloadedEpisodeEntity.id) && this.anime_id == downloadedEpisodeEntity.anime_id && Intrinsics.areEqual(this.anime_name, downloadedEpisodeEntity.anime_name) && Intrinsics.areEqual(this.anime_poster, downloadedEpisodeEntity.anime_poster) && this.episode_number == downloadedEpisodeEntity.episode_number && this.episode_id == downloadedEpisodeEntity.episode_id && this.language == downloadedEpisodeEntity.language && Intrinsics.areEqual(this.server_name, downloadedEpisodeEntity.server_name) && this.player_id == downloadedEpisodeEntity.player_id && this.download_status == downloadedEpisodeEntity.download_status && Double.compare(this.download_progress, downloadedEpisodeEntity.download_progress) == 0 && this.total_bytes == downloadedEpisodeEntity.total_bytes && this.downloaded_bytes == downloadedEpisodeEntity.downloaded_bytes && Intrinsics.areEqual(this.local_path, downloadedEpisodeEntity.local_path) && Intrinsics.areEqual(this.stream_url, downloadedEpisodeEntity.stream_url) && Intrinsics.areEqual(this.created_at, downloadedEpisodeEntity.created_at) && Intrinsics.areEqual(this.completed_at, downloadedEpisodeEntity.completed_at) && Intrinsics.areEqual(this.last_error, downloadedEpisodeEntity.last_error) && this.owner_user_id == downloadedEpisodeEntity.owner_user_id;
    }

    public DownloadedEpisodeEntity(String id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error, int owner_user_id) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        Intrinsics.checkNotNullParameter(server_name, "server_name");
        Intrinsics.checkNotNullParameter(created_at, "created_at");
        this.id = id;
        this.anime_id = anime_id;
        this.anime_name = anime_name;
        this.anime_poster = anime_poster;
        this.episode_number = episode_number;
        this.episode_id = episode_id;
        this.language = language;
        this.server_name = server_name;
        this.player_id = player_id;
        this.download_status = download_status;
        this.download_progress = download_progress;
        this.total_bytes = total_bytes;
        this.downloaded_bytes = downloaded_bytes;
        this.local_path = local_path;
        this.stream_url = stream_url;
        this.created_at = created_at;
        this.completed_at = completed_at;
        this.last_error = last_error;
        this.owner_user_id = owner_user_id;
    }

    public final String getId() {
        return this.id;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final int getEpisode_number() {
        return this.episode_number;
    }

    public final int getEpisode_id() {
        return this.episode_id;
    }

    public final int getLanguage() {
        return this.language;
    }

    public final String getServer_name() {
        return this.server_name;
    }

    public final int getPlayer_id() {
        return this.player_id;
    }

    public final int getDownload_status() {
        return this.download_status;
    }

    public final double getDownload_progress() {
        return this.download_progress;
    }

    public final long getTotal_bytes() {
        return this.total_bytes;
    }

    public final long getDownloaded_bytes() {
        return this.downloaded_bytes;
    }

    public final String getLocal_path() {
        return this.local_path;
    }

    public final String getStream_url() {
        return this.stream_url;
    }

    public final String getCreated_at() {
        return this.created_at;
    }

    public final String getCompleted_at() {
        return this.completed_at;
    }

    public final String getLast_error() {
        return this.last_error;
    }

    public final int getOwner_user_id() {
        return this.owner_user_id;
    }

    /* JADX INFO: compiled from: DownloadedEpisodeEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "episode_numberAdapter", "episode_idAdapter", "languageAdapter", "player_idAdapter", "download_statusAdapter", "owner_user_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getEpisode_numberAdapter", "getEpisode_idAdapter", "getLanguageAdapter", "getPlayer_idAdapter", "getDownload_statusAdapter", "getOwner_user_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        private final ColumnAdapter<Integer, Long> episode_numberAdapter;
        private final ColumnAdapter<Integer, Long> episode_idAdapter;
        private final ColumnAdapter<Integer, Long> languageAdapter;
        private final ColumnAdapter<Integer, Long> player_idAdapter;
        private final ColumnAdapter<Integer, Long> download_statusAdapter;
        private final ColumnAdapter<Integer, Long> owner_user_idAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2, ColumnAdapter<Integer, Long> columnAdapter3, ColumnAdapter<Integer, Long> columnAdapter4, ColumnAdapter<Integer, Long> columnAdapter5, ColumnAdapter<Integer, Long> columnAdapter6, ColumnAdapter<Integer, Long> columnAdapter7) {
            Intrinsics.checkNotNullParameter(columnAdapter, "anime_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "episode_numberAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter3, "episode_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter4, "languageAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter5, "player_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter6, "download_statusAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter7, "owner_user_idAdapter");
            this.anime_idAdapter = columnAdapter;
            this.episode_numberAdapter = columnAdapter2;
            this.episode_idAdapter = columnAdapter3;
            this.languageAdapter = columnAdapter4;
            this.player_idAdapter = columnAdapter5;
            this.download_statusAdapter = columnAdapter6;
            this.owner_user_idAdapter = columnAdapter7;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getEpisode_numberAdapter() {
            return this.episode_numberAdapter;
        }

        public final ColumnAdapter<Integer, Long> getEpisode_idAdapter() {
            return this.episode_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getLanguageAdapter() {
            return this.languageAdapter;
        }

        public final ColumnAdapter<Integer, Long> getPlayer_idAdapter() {
            return this.player_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getDownload_statusAdapter() {
            return this.download_statusAdapter;
        }

        public final ColumnAdapter<Integer, Long> getOwner_user_idAdapter() {
            return this.owner_user_idAdapter;
        }
    }

    private static /* synthetic */ DownloadedEpisodeEntity copy$default$2144e031(DownloadedEpisodeEntity downloadedEpisodeEntity, String str, int i, String str2, String str3, int i2, int i3, int i4, String str4, int i5, int i6, double d, long j, long j2, String str5, String str6, String str7, String str8, String str9, int i7, int i8) {
        if ((i8 & 1) != 0) {
            str = downloadedEpisodeEntity.id;
        }
        if ((i8 & 2) != 0) {
            i = downloadedEpisodeEntity.anime_id;
        }
        if ((i8 & 4) != 0) {
            str2 = downloadedEpisodeEntity.anime_name;
        }
        if ((i8 & 8) != 0) {
            str3 = downloadedEpisodeEntity.anime_poster;
        }
        if ((i8 & 16) != 0) {
            i2 = downloadedEpisodeEntity.episode_number;
        }
        if ((i8 & 32) != 0) {
            i3 = downloadedEpisodeEntity.episode_id;
        }
        if ((i8 & 64) != 0) {
            i4 = downloadedEpisodeEntity.language;
        }
        if ((i8 & 128) != 0) {
            str4 = downloadedEpisodeEntity.server_name;
        }
        if ((i8 & 256) != 0) {
            i5 = downloadedEpisodeEntity.player_id;
        }
        if ((i8 & 512) != 0) {
            i6 = downloadedEpisodeEntity.download_status;
        }
        if ((i8 & 1024) != 0) {
            d = downloadedEpisodeEntity.download_progress;
        }
        if ((i8 & 2048) != 0) {
            j = downloadedEpisodeEntity.total_bytes;
        }
        if ((i8 & 4096) != 0) {
            j2 = downloadedEpisodeEntity.downloaded_bytes;
        }
        if ((i8 & 8192) != 0) {
            str5 = downloadedEpisodeEntity.local_path;
        }
        if ((i8 & 16384) != 0) {
            str6 = downloadedEpisodeEntity.stream_url;
        }
        if ((i8 & 32768) != 0) {
            str7 = downloadedEpisodeEntity.created_at;
        }
        if ((i8 & 65536) != 0) {
            str8 = downloadedEpisodeEntity.completed_at;
        }
        if ((i8 & 131072) != 0) {
            str9 = downloadedEpisodeEntity.last_error;
        }
        if ((i8 & User32.WS_THICKFRAME) != 0) {
            i7 = downloadedEpisodeEntity.owner_user_id;
        }
        String str10 = str;
        String str11 = str2;
        String str12 = str4;
        String str13 = str7;
        Intrinsics.checkNotNullParameter(str10, "id");
        Intrinsics.checkNotNullParameter(str11, "anime_name");
        Intrinsics.checkNotNullParameter(str12, "server_name");
        Intrinsics.checkNotNullParameter(str13, "created_at");
        return new DownloadedEpisodeEntity(str10, i, str11, str3, i2, i3, i4, str12, i5, i6, d, j, j2, str5, str6, str13, str8, str9, i7);
    }
}
