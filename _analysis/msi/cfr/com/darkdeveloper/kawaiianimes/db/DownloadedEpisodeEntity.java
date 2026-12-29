/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  app.cash.sqldelight.ColumnAdapter
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001KB\u00a9\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0005\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0005H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0005H\u00c6\u0003J\t\u00107\u001a\u00020\u0005H\u00c6\u0003J\t\u00108\u001a\u00020\u0005H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\t\u0010:\u001a\u00020\u0005H\u00c6\u0003J\t\u0010;\u001a\u00020\u0005H\u00c6\u0003J\t\u0010<\u001a\u00020\u000fH\u00c6\u0003J\t\u0010=\u001a\u00020\u0011H\u00c6\u0003J\t\u0010>\u001a\u00020\u0011H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010D\u001a\u00020\u0005H\u00c6\u0003J\u00d1\u0001\u0010E\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010I\u001a\u00020\u0005H\u00d6\u0081\u0004J\n\u0010J\u001a\u00020\u0003H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001cR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001cR\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001eR\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001eR\u0011\u0010\n\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001eR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001cR\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001eR\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001eR\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0010\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0011\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010*R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001cR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001cR\u0011\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\u001cR\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010\u001cR\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010\u001cR\u0011\u0010\u0018\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001e\u00ca\u0001\f\bM\u0012\b\bN\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006L"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity;", "", "id", "", "anime_id", "", "anime_name", "anime_poster", "episode_number", "episode_id", "language", "server_name", "player_id", "download_status", "download_progress", "", "total_bytes", "", "downloaded_bytes", "local_path", "stream_url", "created_at", "completed_at", "last_error", "owner_user_id", "<init>", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIDJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "getId", "()Ljava/lang/String;", "getAnime_id", "()I", "getAnime_name", "getAnime_poster", "getEpisode_number", "getEpisode_id", "getLanguage", "getServer_name", "getPlayer_id", "getDownload_status", "getDownload_progress", "()D", "getTotal_bytes", "()J", "getDownloaded_bytes", "getLocal_path", "getStream_url", "getCreated_at", "getCompleted_at", "getLast_error", "getOwner_user_id", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DownloadedEpisodeEntity {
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

    /*
     * WARNING - void declaration
     */
    public DownloadedEpisodeEntity(String id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error, int owner_user_id) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        this.id = var1_1;
        this.anime_id = var2_2;
        this.anime_name = var3_3;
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

    /*
     * WARNING - void declaration
     */
    private static DownloadedEpisodeEntity copy(String id, int anime_id, String anime_name, String anime_poster, int episode_number, int episode_id, int language, String server_name, int player_id, int download_status, double download_progress, long total_bytes, long downloaded_bytes, String local_path, String stream_url, String created_at, String completed_at, String last_error, int owner_user_id) {
        void var3_3;
        void var2_2;
        void var1_1;
        String string2;
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)anime_name, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)server_name, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)created_at, (String)"created_at");
        return new DownloadedEpisodeEntity(string2, (int)var1_1, (String)var2_2, (String)var3_3, episode_number, episode_id, language, server_name, player_id, download_status, download_progress, total_bytes, downloaded_bytes, local_path, stream_url, created_at, completed_at, last_error, owner_user_id);
    }

    private static /* synthetic */ DownloadedEpisodeEntity copy$default$2144e031(DownloadedEpisodeEntity object, String string2, int n, String string3, String string4, int n2, int n3, int n4, String string5, int n5, int n6, double d, long l, long l2, String string6, String string7, String string8, String string9, String string10, int n7, int n8) {
        if ((n8 & 1) != 0) {
            string2 = ((DownloadedEpisodeEntity)object).id;
        }
        if ((n8 & 2) != 0) {
            n = ((DownloadedEpisodeEntity)object).anime_id;
        }
        if ((n8 & 4) != 0) {
            string3 = ((DownloadedEpisodeEntity)object).anime_name;
        }
        if ((n8 & 8) != 0) {
            string4 = ((DownloadedEpisodeEntity)object).anime_poster;
        }
        if ((n8 & 0x10) != 0) {
            n2 = ((DownloadedEpisodeEntity)object).episode_number;
        }
        if ((n8 & 0x20) != 0) {
            n3 = ((DownloadedEpisodeEntity)object).episode_id;
        }
        if ((n8 & 0x40) != 0) {
            n4 = ((DownloadedEpisodeEntity)object).language;
        }
        if ((n8 & 0x80) != 0) {
            string5 = ((DownloadedEpisodeEntity)object).server_name;
        }
        if ((n8 & 0x100) != 0) {
            n5 = ((DownloadedEpisodeEntity)object).player_id;
        }
        if ((n8 & 0x200) != 0) {
            n6 = ((DownloadedEpisodeEntity)object).download_status;
        }
        if ((n8 & 0x400) != 0) {
            d = ((DownloadedEpisodeEntity)object).download_progress;
        }
        if ((n8 & 0x800) != 0) {
            l = ((DownloadedEpisodeEntity)object).total_bytes;
        }
        if ((n8 & 0x1000) != 0) {
            l2 = ((DownloadedEpisodeEntity)object).downloaded_bytes;
        }
        if ((n8 & 0x2000) != 0) {
            string6 = ((DownloadedEpisodeEntity)object).local_path;
        }
        if ((n8 & 0x4000) != 0) {
            string7 = ((DownloadedEpisodeEntity)object).stream_url;
        }
        if ((n8 & 0x8000) != 0) {
            string8 = ((DownloadedEpisodeEntity)object).created_at;
        }
        if ((n8 & 0x10000) != 0) {
            string9 = ((DownloadedEpisodeEntity)object).completed_at;
        }
        if ((n8 & 0x20000) != 0) {
            string10 = ((DownloadedEpisodeEntity)object).last_error;
        }
        if ((n8 & 0x40000) != 0) {
            n7 = ((DownloadedEpisodeEntity)object).owner_user_id;
        }
        String string11 = string3;
        int n9 = n2;
        int n10 = n3;
        int n11 = n5;
        int n12 = n7;
        String string12 = string10;
        String string13 = string9;
        String string14 = string8;
        String string15 = string7;
        String string16 = string6;
        long l3 = l2;
        long l4 = l;
        double d2 = d;
        n5 = n6;
        int n13 = n11;
        String string17 = string5;
        n3 = n4;
        n2 = n10;
        int n14 = n9;
        string3 = string4;
        String string18 = string11;
        int n15 = n;
        object = string2;
        Intrinsics.checkNotNullParameter((Object)object, (String)"id");
        Intrinsics.checkNotNullParameter((Object)string18, (String)"anime_name");
        Intrinsics.checkNotNullParameter((Object)string17, (String)"server_name");
        Intrinsics.checkNotNullParameter((Object)string14, (String)"created_at");
        return new DownloadedEpisodeEntity((String)object, n15, string18, string3, n14, n2, n3, string17, n13, n5, d2, l4, l3, string16, string15, string14, string13, string12, n12);
    }

    public final String toString() {
        return "DownloadedEpisodeEntity(id=" + this.id + ", anime_id=" + this.anime_id + ", anime_name=" + this.anime_name + ", anime_poster=" + this.anime_poster + ", episode_number=" + this.episode_number + ", episode_id=" + this.episode_id + ", language=" + this.language + ", server_name=" + this.server_name + ", player_id=" + this.player_id + ", download_status=" + this.download_status + ", download_progress=" + this.download_progress + ", total_bytes=" + this.total_bytes + ", downloaded_bytes=" + this.downloaded_bytes + ", local_path=" + this.local_path + ", stream_url=" + this.stream_url + ", created_at=" + this.created_at + ", completed_at=" + this.completed_at + ", last_error=" + this.last_error + ", owner_user_id=" + this.owner_user_id + ")";
    }

    public final int hashCode() {
        int n = this.id.hashCode();
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + this.anime_name.hashCode();
        n = n * 31 + (this.anime_poster == null ? 0 : this.anime_poster.hashCode());
        n = n * 31 + Integer.hashCode(this.episode_number);
        n = n * 31 + Integer.hashCode(this.episode_id);
        n = n * 31 + Integer.hashCode(this.language);
        n = n * 31 + this.server_name.hashCode();
        n = n * 31 + Integer.hashCode(this.player_id);
        n = n * 31 + Integer.hashCode(this.download_status);
        n = n * 31 + Double.hashCode(this.download_progress);
        n = n * 31 + Long.hashCode(this.total_bytes);
        n = n * 31 + Long.hashCode(this.downloaded_bytes);
        n = n * 31 + (this.local_path == null ? 0 : this.local_path.hashCode());
        n = n * 31 + (this.stream_url == null ? 0 : this.stream_url.hashCode());
        n = n * 31 + this.created_at.hashCode();
        n = n * 31 + (this.completed_at == null ? 0 : this.completed_at.hashCode());
        n = n * 31 + (this.last_error == null ? 0 : this.last_error.hashCode());
        n = n * 31 + Integer.hashCode(this.owner_user_id);
        return n;
    }

    public final boolean equals(Object other) {
        DownloadedEpisodeEntity downloadedEpisodeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DownloadedEpisodeEntity)) {
            return false;
        }
        downloadedEpisodeEntity = downloadedEpisodeEntity;
        if (!Intrinsics.areEqual((Object)this.id, (Object)downloadedEpisodeEntity.id)) {
            return false;
        }
        if (this.anime_id != downloadedEpisodeEntity.anime_id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_name, (Object)downloadedEpisodeEntity.anime_name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anime_poster, (Object)downloadedEpisodeEntity.anime_poster)) {
            return false;
        }
        if (this.episode_number != downloadedEpisodeEntity.episode_number) {
            return false;
        }
        if (this.episode_id != downloadedEpisodeEntity.episode_id) {
            return false;
        }
        if (this.language != downloadedEpisodeEntity.language) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.server_name, (Object)downloadedEpisodeEntity.server_name)) {
            return false;
        }
        if (this.player_id != downloadedEpisodeEntity.player_id) {
            return false;
        }
        if (this.download_status != downloadedEpisodeEntity.download_status) {
            return false;
        }
        if (Double.compare(this.download_progress, downloadedEpisodeEntity.download_progress) != 0) {
            return false;
        }
        if (this.total_bytes != downloadedEpisodeEntity.total_bytes) {
            return false;
        }
        if (this.downloaded_bytes != downloadedEpisodeEntity.downloaded_bytes) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.local_path, (Object)downloadedEpisodeEntity.local_path)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.stream_url, (Object)downloadedEpisodeEntity.stream_url)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.created_at, (Object)downloadedEpisodeEntity.created_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.completed_at, (Object)downloadedEpisodeEntity.completed_at)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.last_error, (Object)downloadedEpisodeEntity.last_error)) {
            return false;
        }
        return this.owner_user_id == downloadedEpisodeEntity.owner_user_id;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0093\u0001\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\f\u0010\rR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u001d\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u001d\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u001d\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/DownloadedEpisodeEntity$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "episode_numberAdapter", "episode_idAdapter", "languageAdapter", "player_idAdapter", "download_statusAdapter", "owner_user_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getEpisode_numberAdapter", "getEpisode_idAdapter", "getLanguageAdapter", "getPlayer_idAdapter", "getDownload_statusAdapter", "getOwner_user_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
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

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> anime_idAdapter, ColumnAdapter<Integer, Long> episode_numberAdapter, ColumnAdapter<Integer, Long> episode_idAdapter, ColumnAdapter<Integer, Long> languageAdapter, ColumnAdapter<Integer, Long> player_idAdapter, ColumnAdapter<Integer, Long> download_statusAdapter, ColumnAdapter<Integer, Long> owner_user_idAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            Intrinsics.checkNotNullParameter(episode_numberAdapter, (String)"episode_numberAdapter");
            Intrinsics.checkNotNullParameter(episode_idAdapter, (String)"episode_idAdapter");
            Intrinsics.checkNotNullParameter(languageAdapter, (String)"languageAdapter");
            Intrinsics.checkNotNullParameter(player_idAdapter, (String)"player_idAdapter");
            Intrinsics.checkNotNullParameter(download_statusAdapter, (String)"download_statusAdapter");
            Intrinsics.checkNotNullParameter(owner_user_idAdapter, (String)"owner_user_idAdapter");
            this.anime_idAdapter = var1_1;
            this.episode_numberAdapter = var2_2;
            this.episode_idAdapter = var3_3;
            this.languageAdapter = languageAdapter;
            this.player_idAdapter = player_idAdapter;
            this.download_statusAdapter = download_statusAdapter;
            this.owner_user_idAdapter = owner_user_idAdapter;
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
}

