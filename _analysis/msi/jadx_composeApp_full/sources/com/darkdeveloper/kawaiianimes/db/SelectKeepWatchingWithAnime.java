package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectKeepWatchingWithAnime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b)\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Be\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0007HÆ\u0003J\t\u0010(\u001a\u00020\u0007HÆ\u0003J\t\u0010)\u001a\u00020\nHÆ\u0003J\t\u0010*\u001a\u00020\fHÆ\u0003J\t\u0010+\u001a\u00020\fHÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\fHÆ\u0003J\u0010\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\"J\u0082\u0001\u0010/\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u00100J\u0014\u00101\u001a\u00020\n2\b\u00102\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u00103\u001a\u00020\u0003HÖ\u0081\u0004J\n\u00104\u001a\u00020\fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0018R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\r\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010#\u001a\u0004\b!\u0010\"Ê\u0001\f\b6\u0012\b\b7\u0012\u0004\b\u0003\u0010\u0002¨\u00065"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "", "episode_id", "", "anime_id", "episode_number", "position_ms", "", "duration_ms", "completed", "", "updated_at", "", "anime_name", "anime_poster", "anime_banner", "next_episode_number", "<init>", "(IIIJJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "getEpisode_id", "()I", "getAnime_id", "getEpisode_number", "getPosition_ms", "()J", "getDuration_ms", "getCompleted", "()Z", "getUpdated_at", "()Ljava/lang/String;", "getAnime_name", "getAnime_poster", "getAnime_banner", "getNext_episode_number", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "(IIIJJZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/darkdeveloper/kawaiianimes/db/SelectKeepWatchingWithAnime;", "equals", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectKeepWatchingWithAnime {
    private final int episode_id;
    private final int anime_id;
    private final int episode_number;
    private final long position_ms;
    private final long duration_ms;
    private final boolean completed;
    private final String updated_at;
    private final String anime_name;
    private final String anime_poster;
    private final String anime_banner;
    private final Integer next_episode_number;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.episode_id;
    }

    private int component2() {
        return this.anime_id;
    }

    private int component3() {
        return this.episode_number;
    }

    private long component4() {
        return this.position_ms;
    }

    private long component5() {
        return this.duration_ms;
    }

    private boolean component6() {
        return this.completed;
    }

    private String component7() {
        return this.updated_at;
    }

    private String component8() {
        return this.anime_name;
    }

    private String component9() {
        return this.anime_poster;
    }

    private String component10() {
        return this.anime_banner;
    }

    private Integer component11() {
        return this.next_episode_number;
    }

    private static SelectKeepWatchingWithAnime copy(int episode_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at, String anime_name, String anime_poster, String anime_banner, Integer next_episode_number) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        return new SelectKeepWatchingWithAnime(episode_id, anime_id, episode_number, position_ms, duration_ms, completed, updated_at, anime_name, anime_poster, anime_banner, next_episode_number);
    }

    public final String toString() {
        int i = this.episode_id;
        int i2 = this.anime_id;
        int i3 = this.episode_number;
        long j = this.position_ms;
        long j2 = this.duration_ms;
        boolean z = this.completed;
        String str = this.updated_at;
        String str2 = this.anime_name;
        String str3 = this.anime_poster;
        String str4 = this.anime_banner;
        Integer num = this.next_episode_number;
        return "SelectKeepWatchingWithAnime(episode_id=" + i + ", anime_id=" + i2 + ", episode_number=" + i3 + ", position_ms=" + j + ", duration_ms=" + i + ", completed=" + j2 + ", updated_at=" + i + ", anime_name=" + z + ", anime_poster=" + str + ", anime_banner=" + str2 + ", next_episode_number=" + str3 + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((Integer.hashCode(this.episode_id) * 31) + Integer.hashCode(this.anime_id)) * 31) + Integer.hashCode(this.episode_number)) * 31) + Long.hashCode(this.position_ms)) * 31) + Long.hashCode(this.duration_ms)) * 31) + Boolean.hashCode(this.completed)) * 31) + this.updated_at.hashCode()) * 31) + this.anime_name.hashCode()) * 31) + (this.anime_poster == null ? 0 : this.anime_poster.hashCode())) * 31) + (this.anime_banner == null ? 0 : this.anime_banner.hashCode())) * 31) + (this.next_episode_number == null ? 0 : this.next_episode_number.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectKeepWatchingWithAnime)) {
            return false;
        }
        SelectKeepWatchingWithAnime selectKeepWatchingWithAnime = (SelectKeepWatchingWithAnime) other;
        return this.episode_id == selectKeepWatchingWithAnime.episode_id && this.anime_id == selectKeepWatchingWithAnime.anime_id && this.episode_number == selectKeepWatchingWithAnime.episode_number && this.position_ms == selectKeepWatchingWithAnime.position_ms && this.duration_ms == selectKeepWatchingWithAnime.duration_ms && this.completed == selectKeepWatchingWithAnime.completed && Intrinsics.areEqual(this.updated_at, selectKeepWatchingWithAnime.updated_at) && Intrinsics.areEqual(this.anime_name, selectKeepWatchingWithAnime.anime_name) && Intrinsics.areEqual(this.anime_poster, selectKeepWatchingWithAnime.anime_poster) && Intrinsics.areEqual(this.anime_banner, selectKeepWatchingWithAnime.anime_banner) && Intrinsics.areEqual(this.next_episode_number, selectKeepWatchingWithAnime.next_episode_number);
    }

    public SelectKeepWatchingWithAnime(int episode_id, int anime_id, int episode_number, long position_ms, long duration_ms, boolean completed, String updated_at, String anime_name, String anime_poster, String anime_banner, Integer next_episode_number) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        this.episode_id = episode_id;
        this.anime_id = anime_id;
        this.episode_number = episode_number;
        this.position_ms = position_ms;
        this.duration_ms = duration_ms;
        this.completed = completed;
        this.updated_at = updated_at;
        this.anime_name = anime_name;
        this.anime_poster = anime_poster;
        this.anime_banner = anime_banner;
        this.next_episode_number = next_episode_number;
    }

    public final int getEpisode_id() {
        return this.episode_id;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final int getEpisode_number() {
        return this.episode_number;
    }

    public final long getPosition_ms() {
        return this.position_ms;
    }

    public final long getDuration_ms() {
        return this.duration_ms;
    }

    public final boolean getCompleted() {
        return this.completed;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final String getAnime_banner() {
        return this.anime_banner;
    }

    public final Integer getNext_episode_number() {
        return this.next_episode_number;
    }

    private static /* synthetic */ SelectKeepWatchingWithAnime copy$default$29d371be(SelectKeepWatchingWithAnime selectKeepWatchingWithAnime, int i, int i2, int i3, long j, long j2, boolean z, String str, String str2, String str3, String str4, Integer num, int i4) {
        if ((i4 & 1) != 0) {
            i = selectKeepWatchingWithAnime.episode_id;
        }
        if ((i4 & 2) != 0) {
            i2 = selectKeepWatchingWithAnime.anime_id;
        }
        if ((i4 & 4) != 0) {
            i3 = selectKeepWatchingWithAnime.episode_number;
        }
        if ((i4 & 8) != 0) {
            j = selectKeepWatchingWithAnime.position_ms;
        }
        if ((i4 & 16) != 0) {
            j2 = selectKeepWatchingWithAnime.duration_ms;
        }
        if ((i4 & 32) != 0) {
            z = selectKeepWatchingWithAnime.completed;
        }
        if ((i4 & 64) != 0) {
            str = selectKeepWatchingWithAnime.updated_at;
        }
        if ((i4 & 128) != 0) {
            str2 = selectKeepWatchingWithAnime.anime_name;
        }
        if ((i4 & 256) != 0) {
            str3 = selectKeepWatchingWithAnime.anime_poster;
        }
        if ((i4 & 512) != 0) {
            str4 = selectKeepWatchingWithAnime.anime_banner;
        }
        if ((i4 & 1024) != 0) {
            num = selectKeepWatchingWithAnime.next_episode_number;
        }
        String str5 = str;
        String str6 = str2;
        Intrinsics.checkNotNullParameter(str5, "updated_at");
        Intrinsics.checkNotNullParameter(str6, "anime_name");
        return new SelectKeepWatchingWithAnime(i, i2, i3, j, j2, z, str5, str6, str3, str4, num);
    }
}
