package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.utils.User32;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Anime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/Anime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BÉ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0005HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010C\u001a\u00020\fHÆ\u0003J\t\u0010D\u001a\u00020\u000eHÆ\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010HÆ\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010G\u001a\u00020\u0013HÆ\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010I\u001a\u00020\u0003HÆ\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00104J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u00104J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010HÆ\u0003J\t\u0010M\u001a\u00020\u001aHÆ\u0003J\t\u0010N\u001a\u00020\u0005HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003Jô\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u0003HÆ\u0001¢\u0006\u0002\u0010QJ\u0014\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010U\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010V\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u00105\u001a\u0004\b6\u00104R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010¢\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0011\u0010\u001c\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b;\u0010 Ê\u0001\f\bX\u0012\b\bY\u0012\u0004\b\u0003\u0010\u0002¨\u0006W"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "", "id", "", "name", "", "nameAlternative", "banner", "poster", "overview", "aired", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "genres", "", "rating", "voteAverage", "", "season", "broadcast", "prequel", "sequel", "relatedIds", "views", "", "updatedAt", "episodeCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;JLjava/lang/String;I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getNameAlternative", "getBanner", "getPoster", "getOverview", "getAired", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "getGenres", "()Ljava/util/List;", "getRating", "getVoteAverage", "()D", "getSeason", "getBroadcast", "getPrequel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSequel", "getRelatedIds", "getViews", "()J", "getUpdatedAt", "getEpisodeCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;JLjava/lang/String;I)Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class Anime {
    private final int id;
    private final String name;
    private final String nameAlternative;
    private final String banner;
    private final String poster;
    private final String overview;
    private final String aired;
    private final AnimeType type;
    private final AnimeStatus status;
    private final List<String> genres;
    private final String rating;
    private final double voteAverage;
    private final String season;
    private final int broadcast;
    private final Integer prequel;
    private final Integer sequel;
    private final List<Integer> relatedIds;
    private final long views;
    private final String updatedAt;
    private final int episodeCount;

    @JvmField
    public static final int $stable = 0;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private String component3() {
        return this.nameAlternative;
    }

    private String component4() {
        return this.banner;
    }

    private String component5() {
        return this.poster;
    }

    private String component6() {
        return this.overview;
    }

    private String component7() {
        return this.aired;
    }

    private AnimeType component8() {
        return this.type;
    }

    private AnimeStatus component9() {
        return this.status;
    }

    private List<String> component10() {
        return this.genres;
    }

    private String component11() {
        return this.rating;
    }

    private double component12() {
        return this.voteAverage;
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

    private List<Integer> component17() {
        return this.relatedIds;
    }

    private long component18() {
        return this.views;
    }

    private String component19() {
        return this.updatedAt;
    }

    private int component20() {
        return this.episodeCount;
    }

    private static Anime copy(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, AnimeType type, AnimeStatus status, List<String> genres, String rating, double voteAverage, String season, int broadcast, Integer prequel, Integer sequel, List<Integer> relatedIds, long views, String updatedAt, int episodeCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(genres, "genres");
        Intrinsics.checkNotNullParameter(relatedIds, "relatedIds");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        return new Anime(id, name, nameAlternative, banner, poster, overview, aired, type, status, genres, rating, voteAverage, season, broadcast, prequel, sequel, relatedIds, views, updatedAt, episodeCount);
    }

    public final String toString() {
        int i = this.id;
        String str = this.name;
        String str2 = this.nameAlternative;
        String str3 = this.banner;
        String str4 = this.poster;
        String str5 = this.overview;
        String str6 = this.aired;
        AnimeType animeType = this.type;
        AnimeStatus animeStatus = this.status;
        List<String> list = this.genres;
        String str7 = this.rating;
        double d = this.voteAverage;
        String str8 = this.season;
        int i2 = this.broadcast;
        Integer num = this.prequel;
        Integer num2 = this.sequel;
        List<Integer> list2 = this.relatedIds;
        long j = this.views;
        String str9 = this.updatedAt;
        int i3 = this.episodeCount;
        return "Anime(id=" + i + ", name=" + str + ", nameAlternative=" + str2 + ", banner=" + str3 + ", poster=" + str4 + ", overview=" + str5 + ", aired=" + str6 + ", type=" + animeType + ", status=" + animeStatus + ", genres=" + list + ", rating=" + str7 + ", voteAverage=" + d + ", season=" + i + ", broadcast=" + str8 + ", prequel=" + i2 + ", sequel=" + num + ", relatedIds=" + num2 + ", views=" + list2 + ", updatedAt=" + j + ", episodeCount=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((((((((((((((((((((((((((((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode())) * 31) + (this.banner == null ? 0 : this.banner.hashCode())) * 31) + (this.poster == null ? 0 : this.poster.hashCode())) * 31) + (this.overview == null ? 0 : this.overview.hashCode())) * 31) + (this.aired == null ? 0 : this.aired.hashCode())) * 31) + this.type.hashCode()) * 31) + this.status.hashCode()) * 31) + this.genres.hashCode()) * 31) + (this.rating == null ? 0 : this.rating.hashCode())) * 31) + Double.hashCode(this.voteAverage)) * 31) + (this.season == null ? 0 : this.season.hashCode())) * 31) + Integer.hashCode(this.broadcast)) * 31) + (this.prequel == null ? 0 : this.prequel.hashCode())) * 31) + (this.sequel == null ? 0 : this.sequel.hashCode())) * 31) + this.relatedIds.hashCode()) * 31) + Long.hashCode(this.views)) * 31) + this.updatedAt.hashCode()) * 31) + Integer.hashCode(this.episodeCount);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime)) {
            return false;
        }
        Anime anime = (Anime) other;
        return this.id == anime.id && Intrinsics.areEqual(this.name, anime.name) && Intrinsics.areEqual(this.nameAlternative, anime.nameAlternative) && Intrinsics.areEqual(this.banner, anime.banner) && Intrinsics.areEqual(this.poster, anime.poster) && Intrinsics.areEqual(this.overview, anime.overview) && Intrinsics.areEqual(this.aired, anime.aired) && this.type == anime.type && this.status == anime.status && Intrinsics.areEqual(this.genres, anime.genres) && Intrinsics.areEqual(this.rating, anime.rating) && Double.compare(this.voteAverage, anime.voteAverage) == 0 && Intrinsics.areEqual(this.season, anime.season) && this.broadcast == anime.broadcast && Intrinsics.areEqual(this.prequel, anime.prequel) && Intrinsics.areEqual(this.sequel, anime.sequel) && Intrinsics.areEqual(this.relatedIds, anime.relatedIds) && this.views == anime.views && Intrinsics.areEqual(this.updatedAt, anime.updatedAt) && this.episodeCount == anime.episodeCount;
    }

    public Anime(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, AnimeType type, AnimeStatus status, List<String> list, String rating, double voteAverage, String season, int broadcast, Integer prequel, Integer sequel, List<Integer> list2, long views, String updatedAt, int episodeCount) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(list, "genres");
        Intrinsics.checkNotNullParameter(list2, "relatedIds");
        Intrinsics.checkNotNullParameter(updatedAt, "updatedAt");
        this.id = id;
        this.name = name;
        this.nameAlternative = nameAlternative;
        this.banner = banner;
        this.poster = poster;
        this.overview = overview;
        this.aired = aired;
        this.type = type;
        this.status = status;
        this.genres = list;
        this.rating = rating;
        this.voteAverage = voteAverage;
        this.season = season;
        this.broadcast = broadcast;
        this.prequel = prequel;
        this.sequel = sequel;
        this.relatedIds = list2;
        this.views = views;
        this.updatedAt = updatedAt;
        this.episodeCount = episodeCount;
    }

    public /* synthetic */ Anime(int i, String str, String str2, String str3, String str4, String str5, String str6, AnimeType animeType, AnimeStatus animeStatus, List list, String str7, double d, String str8, int i2, Integer num, Integer num2, List list2, long j, String str9, int i3, int i4) {
        this(i, str, str2, str3, str4, str5, str6, animeType, animeStatus, list, str7, d, str8, i2, num, num2, list2, j, (i4 & User32.WS_THICKFRAME) != 0 ? "" : str9, 0);
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final String getNameAlternative() {
        return this.nameAlternative;
    }

    public final String getBanner() {
        return this.banner;
    }

    public final String getPoster() {
        return this.poster;
    }

    public final String getOverview() {
        return this.overview;
    }

    public final String getAired() {
        return this.aired;
    }

    public final AnimeType getType() {
        return this.type;
    }

    public final AnimeStatus getStatus() {
        return this.status;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final String getRating() {
        return this.rating;
    }

    public final double getVoteAverage() {
        return this.voteAverage;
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

    public final List<Integer> getRelatedIds() {
        return this.relatedIds;
    }

    public final long getViews() {
        return this.views;
    }

    public final String getUpdatedAt() {
        return this.updatedAt;
    }

    public final int getEpisodeCount() {
        return this.episodeCount;
    }

    public static /* synthetic */ Anime copy$default$2e12549b(Anime anime, int i, String str, String str2, String str3, String str4, String str5, String str6, AnimeType animeType, AnimeStatus animeStatus, List list, String str7, double d, String str8, int i2, Integer num, Integer num2, List list2, long j, String str9, int i3, int i4) {
        int i5 = anime.id;
        String str10 = anime.name;
        String str11 = anime.nameAlternative;
        String str12 = anime.banner;
        String str13 = anime.poster;
        String str14 = anime.overview;
        String str15 = anime.aired;
        AnimeType animeType2 = anime.type;
        AnimeStatus animeStatus2 = anime.status;
        List<String> list3 = anime.genres;
        String str16 = anime.rating;
        double d2 = anime.voteAverage;
        String str17 = anime.season;
        int i6 = anime.broadcast;
        Integer num3 = anime.prequel;
        Integer num4 = anime.sequel;
        List<Integer> list4 = anime.relatedIds;
        long j2 = anime.views;
        String str18 = anime.updatedAt;
        Intrinsics.checkNotNullParameter(str10, "name");
        Intrinsics.checkNotNullParameter(animeType2, "type");
        Intrinsics.checkNotNullParameter(animeStatus2, "status");
        Intrinsics.checkNotNullParameter(list3, "genres");
        Intrinsics.checkNotNullParameter(list4, "relatedIds");
        Intrinsics.checkNotNullParameter(str18, "updatedAt");
        return new Anime(i5, str10, str11, str12, str13, str14, str15, animeType2, animeStatus2, list3, str16, d2, str17, i6, num3, num4, list4, j2, str18, i3);
    }
}
