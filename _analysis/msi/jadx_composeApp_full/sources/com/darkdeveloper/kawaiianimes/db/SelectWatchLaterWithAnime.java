package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWatchLaterWithAnime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectWatchLaterWithAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001e\u001a\u00020\u000bHÆ\u0003JS\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0014\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010#\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010$\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017Ê\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectWatchLaterWithAnime;", "", "anime_id", "", "anime_name", "", "anime_name_alternative", "anime_poster", "updated_at", "anime_type", "episode_count", "", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "getAnime_id", "()I", "getAnime_name", "()Ljava/lang/String;", "getAnime_name_alternative", "getAnime_poster", "getUpdated_at", "getAnime_type", "getEpisode_count", "()J", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectWatchLaterWithAnime {
    private final int anime_id;
    private final String anime_name;
    private final String anime_name_alternative;
    private final String anime_poster;
    private final String updated_at;
    private final String anime_type;
    private final long episode_count;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.anime_name;
    }

    private String component3() {
        return this.anime_name_alternative;
    }

    private String component4() {
        return this.anime_poster;
    }

    private String component5() {
        return this.updated_at;
    }

    private String component6() {
        return this.anime_type;
    }

    private long component7() {
        return this.episode_count;
    }

    private static SelectWatchLaterWithAnime copy(int anime_id, String anime_name, String anime_name_alternative, String anime_poster, String updated_at, String anime_type, long episode_count) {
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_type, "anime_type");
        return new SelectWatchLaterWithAnime(anime_id, anime_name, anime_name_alternative, anime_poster, updated_at, anime_type, episode_count);
    }

    public final String toString() {
        return "SelectWatchLaterWithAnime(anime_id=" + this.anime_id + ", anime_name=" + this.anime_name + ", anime_name_alternative=" + this.anime_name_alternative + ", anime_poster=" + this.anime_poster + ", updated_at=" + this.updated_at + ", anime_type=" + this.anime_type + ", episode_count=" + this.episode_count + ")";
    }

    public final int hashCode() {
        return (((((((((((Integer.hashCode(this.anime_id) * 31) + this.anime_name.hashCode()) * 31) + (this.anime_name_alternative == null ? 0 : this.anime_name_alternative.hashCode())) * 31) + (this.anime_poster == null ? 0 : this.anime_poster.hashCode())) * 31) + this.updated_at.hashCode()) * 31) + this.anime_type.hashCode()) * 31) + Long.hashCode(this.episode_count);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWatchLaterWithAnime)) {
            return false;
        }
        SelectWatchLaterWithAnime selectWatchLaterWithAnime = (SelectWatchLaterWithAnime) other;
        return this.anime_id == selectWatchLaterWithAnime.anime_id && Intrinsics.areEqual(this.anime_name, selectWatchLaterWithAnime.anime_name) && Intrinsics.areEqual(this.anime_name_alternative, selectWatchLaterWithAnime.anime_name_alternative) && Intrinsics.areEqual(this.anime_poster, selectWatchLaterWithAnime.anime_poster) && Intrinsics.areEqual(this.updated_at, selectWatchLaterWithAnime.updated_at) && Intrinsics.areEqual(this.anime_type, selectWatchLaterWithAnime.anime_type) && this.episode_count == selectWatchLaterWithAnime.episode_count;
    }

    public SelectWatchLaterWithAnime(int anime_id, String anime_name, String anime_name_alternative, String anime_poster, String updated_at, String anime_type, long episode_count) {
        Intrinsics.checkNotNullParameter(anime_name, "anime_name");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        Intrinsics.checkNotNullParameter(anime_type, "anime_type");
        this.anime_id = anime_id;
        this.anime_name = anime_name;
        this.anime_name_alternative = anime_name_alternative;
        this.anime_poster = anime_poster;
        this.updated_at = updated_at;
        this.anime_type = anime_type;
        this.episode_count = episode_count;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getAnime_name() {
        return this.anime_name;
    }

    public final String getAnime_name_alternative() {
        return this.anime_name_alternative;
    }

    public final String getAnime_poster() {
        return this.anime_poster;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final String getAnime_type() {
        return this.anime_type;
    }

    public final long getEpisode_count() {
        return this.episode_count;
    }

    private static /* synthetic */ SelectWatchLaterWithAnime copy$default$36da478b(SelectWatchLaterWithAnime selectWatchLaterWithAnime, int i, String str, String str2, String str3, String str4, String str5, long j, int i2) {
        if ((i2 & 1) != 0) {
            i = selectWatchLaterWithAnime.anime_id;
        }
        if ((i2 & 2) != 0) {
            str = selectWatchLaterWithAnime.anime_name;
        }
        if ((i2 & 4) != 0) {
            str2 = selectWatchLaterWithAnime.anime_name_alternative;
        }
        if ((i2 & 8) != 0) {
            str3 = selectWatchLaterWithAnime.anime_poster;
        }
        if ((i2 & 16) != 0) {
            str4 = selectWatchLaterWithAnime.updated_at;
        }
        if ((i2 & 32) != 0) {
            str5 = selectWatchLaterWithAnime.anime_type;
        }
        if ((i2 & 64) != 0) {
            j = selectWatchLaterWithAnime.episode_count;
        }
        String str6 = str;
        String str7 = str4;
        String str8 = str5;
        Intrinsics.checkNotNullParameter(str6, "anime_name");
        Intrinsics.checkNotNullParameter(str7, "updated_at");
        Intrinsics.checkNotNullParameter(str8, "anime_type");
        return new SelectWatchLaterWithAnime(i, str6, str2, str3, str7, str8, j);
    }
}
