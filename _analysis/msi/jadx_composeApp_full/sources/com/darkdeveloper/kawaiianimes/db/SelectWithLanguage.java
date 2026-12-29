package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.User32;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectWithLanguage.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectWithLanguage.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B½\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0005HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010A\u001a\u00020\u0010HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\u0003HÆ\u0003J\u0010\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u0010\u0010E\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010.J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0017HÆ\u0003J\t\u0010H\u001a\u00020\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0017HÆ\u0003Jì\u0001\u0010J\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00172\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u0017HÆ\u0001¢\u0006\u0002\u0010KJ\u0014\u0010L\u001a\u00020M2\b\u0010N\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010O\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010P\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u001fR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001fR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001fR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001fR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001fR\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001fR\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001fR\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b)\u0010*R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001fR\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b-\u0010.R\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010/\u001a\u0004\b0\u0010.R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\u001fR\u0011\u0010\u0016\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\u001fR\u0011\u0010\u0019\u001a\u00020\u0017¢\u0006\b\n\u0000\u001a\u0004\b5\u00103Ê\u0001\f\bR\u0012\b\bS\u0012\u0004\b\u0003\u0010\u0002¨\u0006Q"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectWithLanguage;", "", "id", "", "name", "", "name_alternative", "poster", "banner", "overview", "aired", "type", "status", "genres", "rating", "vote_average", "", "season", "broadcast", "prequel", "sequel", "related", "views", "", "updated_at", "episode_count", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;J)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getName_alternative", "getPoster", "getBanner", "getOverview", "getAired", "getType", "getStatus", "getGenres", "getRating", "getVote_average", "()D", "getSeason", "getBroadcast", "getPrequel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSequel", "getRelated", "getViews", "()J", "getUpdated_at", "getEpisode_count", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;JLjava/lang/String;J)Lcom/darkdeveloper/kawaiianimes/db/SelectWithLanguage;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectWithLanguage {
    private final int id;
    private final String name;
    private final String name_alternative;
    private final String poster;
    private final String banner;
    private final String overview;
    private final String aired;
    private final String type;
    private final int status;
    private final String genres;
    private final String rating;
    private final double vote_average;
    private final String season;
    private final int broadcast;
    private final Integer prequel;
    private final Integer sequel;
    private final String related;
    private final long views;
    private final String updated_at;
    private final long episode_count;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.name_alternative;
    }

    private String component4() {
        return this.poster;
    }

    private String component5() {
        return this.banner;
    }

    private String component6() {
        return this.overview;
    }

    private String component7() {
        return this.aired;
    }

    private String component8() {
        return this.type;
    }

    private int component9() {
        return this.status;
    }

    private String component10() {
        return this.genres;
    }

    private String component11() {
        return this.rating;
    }

    private double component12() {
        return this.vote_average;
    }

    private String component13() {
        return this.season;
    }

    private int component14() {
        return this.broadcast;
    }

    private Integer component15() {
        return this.prequel;
    }

    private Integer component16() {
        return this.sequel;
    }

    private String component17() {
        return this.related;
    }

    private long component18() {
        return this.views;
    }

    private String component19() {
        return this.updated_at;
    }

    private long component20() {
        return this.episode_count;
    }

    private static SelectWithLanguage copy(int id, String name, String name_alternative, String poster, String banner, String overview, String aired, String type, int status, String genres, String rating, double vote_average, String season, int broadcast, Integer prequel, Integer sequel, String related, long views, String updated_at, long episode_count) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new SelectWithLanguage(id, name, name_alternative, poster, banner, overview, aired, type, status, genres, rating, vote_average, season, broadcast, prequel, sequel, related, views, updated_at, episode_count);
    }

    public final String toString() {
        int i = this.id;
        String str = this.name;
        String str2 = this.name_alternative;
        String str3 = this.poster;
        String str4 = this.banner;
        String str5 = this.overview;
        String str6 = this.aired;
        String str7 = this.type;
        int i2 = this.status;
        String str8 = this.genres;
        String str9 = this.rating;
        double d = this.vote_average;
        String str10 = this.season;
        int i3 = this.broadcast;
        Integer num = this.prequel;
        Integer num2 = this.sequel;
        String str11 = this.related;
        long j = this.views;
        String str12 = this.updated_at;
        long j2 = this.episode_count;
        return "SelectWithLanguage(id=" + i + ", name=" + str + ", name_alternative=" + str2 + ", poster=" + str3 + ", banner=" + str4 + ", overview=" + str5 + ", aired=" + str6 + ", type=" + str7 + ", status=" + i2 + ", genres=" + str8 + ", rating=" + str9 + ", vote_average=" + d + ", season=" + i + ", broadcast=" + str10 + ", prequel=" + i3 + ", sequel=" + num + ", related=" + num2 + ", views=" + str11 + ", updated_at=" + j + ", episode_count=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.name_alternative == null ? 0 : this.name_alternative.hashCode())) * 31) + (this.poster == null ? 0 : this.poster.hashCode())) * 31) + (this.banner == null ? 0 : this.banner.hashCode())) * 31) + (this.overview == null ? 0 : this.overview.hashCode())) * 31) + (this.aired == null ? 0 : this.aired.hashCode())) * 31) + this.type.hashCode()) * 31) + Integer.hashCode(this.status)) * 31) + (this.genres == null ? 0 : this.genres.hashCode())) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + Double.hashCode(this.vote_average)) * 31) + (this.season == null ? 0 : this.season.hashCode())) * 31) + Integer.hashCode(this.broadcast)) * 31) + (this.prequel == null ? 0 : this.prequel.hashCode())) * 31) + (this.sequel == null ? 0 : this.sequel.hashCode())) * 31) + (this.related == null ? 0 : this.related.hashCode())) * 31) + Long.hashCode(this.views)) * 31) + this.updated_at.hashCode()) * 31) + Long.hashCode(this.episode_count);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectWithLanguage)) {
            return false;
        }
        SelectWithLanguage selectWithLanguage = (SelectWithLanguage) other;
        return this.id == selectWithLanguage.id && Intrinsics.areEqual(this.name, selectWithLanguage.name) && Intrinsics.areEqual(this.name_alternative, selectWithLanguage.name_alternative) && Intrinsics.areEqual(this.poster, selectWithLanguage.poster) && Intrinsics.areEqual(this.banner, selectWithLanguage.banner) && Intrinsics.areEqual(this.overview, selectWithLanguage.overview) && Intrinsics.areEqual(this.aired, selectWithLanguage.aired) && Intrinsics.areEqual(this.type, selectWithLanguage.type) && this.status == selectWithLanguage.status && Intrinsics.areEqual(this.genres, selectWithLanguage.genres) && Intrinsics.areEqual(this.rating, selectWithLanguage.rating) && Double.compare(this.vote_average, selectWithLanguage.vote_average) == 0 && Intrinsics.areEqual(this.season, selectWithLanguage.season) && this.broadcast == selectWithLanguage.broadcast && Intrinsics.areEqual(this.prequel, selectWithLanguage.prequel) && Intrinsics.areEqual(this.sequel, selectWithLanguage.sequel) && Intrinsics.areEqual(this.related, selectWithLanguage.related) && this.views == selectWithLanguage.views && Intrinsics.areEqual(this.updated_at, selectWithLanguage.updated_at) && this.episode_count == selectWithLanguage.episode_count;
    }

    public SelectWithLanguage(int id, String name, String name_alternative, String poster, String banner, String overview, String aired, String type, int status, String genres, String rating, double vote_average, String season, int broadcast, Integer prequel, Integer sequel, String related, long views, String updated_at, long episode_count) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.id = id;
        this.name = name;
        this.name_alternative = name_alternative;
        this.poster = poster;
        this.banner = banner;
        this.overview = overview;
        this.aired = aired;
        this.type = type;
        this.status = status;
        this.genres = genres;
        this.rating = rating;
        this.vote_average = vote_average;
        this.season = season;
        this.broadcast = broadcast;
        this.prequel = prequel;
        this.sequel = sequel;
        this.related = related;
        this.views = views;
        this.updated_at = updated_at;
        this.episode_count = episode_count;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getName_alternative() {
        return this.name_alternative;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getAired() {
        return this.aired;
    }

    public final String getType() {
        return this.type;
    }

    public final int getStatus() {
        return this.status;
    }

    public final String getGenres() {
        return this.genres;
    }

    public final String getRating() {
        return this.rating;
    }

    public final double getVote_average() {
        return this.vote_average;
    }

    public final String getSeason() {
        return this.season;
    }

    public final int getBroadcast() {
        return this.broadcast;
    }

    public final Integer getPrequel() {
        return this.prequel;
    }

    public final Integer getSequel() {
        return this.sequel;
    }

    public final String getRelated() {
        return this.related;
    }

    public final long getViews() {
        return this.views;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final long getEpisode_count() {
        return this.episode_count;
    }

    private static /* synthetic */ SelectWithLanguage copy$default$57dda62b(SelectWithLanguage selectWithLanguage, int i, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i2, String str8, String str9, double d, String str10, int i3, Integer num, Integer num2, String str11, long j, String str12, long j2, int i4) {
        if ((i4 & 1) != 0) {
            i = selectWithLanguage.id;
        }
        if ((i4 & 2) != 0) {
            str = selectWithLanguage.name;
        }
        if ((i4 & 4) != 0) {
            str2 = selectWithLanguage.name_alternative;
        }
        if ((i4 & 8) != 0) {
            str3 = selectWithLanguage.poster;
        }
        if ((i4 & 16) != 0) {
            str4 = selectWithLanguage.banner;
        }
        if ((i4 & 32) != 0) {
            str5 = selectWithLanguage.overview;
        }
        if ((i4 & 64) != 0) {
            str6 = selectWithLanguage.aired;
        }
        if ((i4 & 128) != 0) {
            str7 = selectWithLanguage.type;
        }
        if ((i4 & 256) != 0) {
            i2 = selectWithLanguage.status;
        }
        if ((i4 & 512) != 0) {
            str8 = selectWithLanguage.genres;
        }
        if ((i4 & 1024) != 0) {
            str9 = selectWithLanguage.rating;
        }
        if ((i4 & 2048) != 0) {
            d = selectWithLanguage.vote_average;
        }
        if ((i4 & 4096) != 0) {
            str10 = selectWithLanguage.season;
        }
        if ((i4 & 8192) != 0) {
            i3 = selectWithLanguage.broadcast;
        }
        if ((i4 & 16384) != 0) {
            num = selectWithLanguage.prequel;
        }
        if ((i4 & 32768) != 0) {
            num2 = selectWithLanguage.sequel;
        }
        if ((i4 & 65536) != 0) {
            str11 = selectWithLanguage.related;
        }
        if ((i4 & 131072) != 0) {
            j = selectWithLanguage.views;
        }
        if ((i4 & User32.WS_THICKFRAME) != 0) {
            str12 = selectWithLanguage.updated_at;
        }
        if ((i4 & 524288) != 0) {
            j2 = selectWithLanguage.episode_count;
        }
        String str13 = str;
        String str14 = str7;
        String str15 = str12;
        Intrinsics.checkNotNullParameter(str13, "name");
        Intrinsics.checkNotNullParameter(str14, "type");
        Intrinsics.checkNotNullParameter(str15, "updated_at");
        return new SelectWithLanguage(i, str13, str2, str3, str4, str5, str6, str14, i2, str8, str9, d, str10, i3, num, num2, str11, j, str15, j2);
    }
}
