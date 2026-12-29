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
import com.darkdeveloper.kawaiianimes.domain.model.AnimeStatus;
import com.darkdeveloper.kawaiianimes.domain.model.AnimeType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b8\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u00c9\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u0003\u00a2\u0006\u0004\b\u001d\u0010\u001eJ\t\u0010<\u001a\u00020\u0003H\u00c6\u0003J\t\u0010=\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010C\u001a\u00020\fH\u00c6\u0003J\t\u0010D\u001a\u00020\u000eH\u00c6\u0003J\u000f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010G\u001a\u00020\u0013H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\t\u0010I\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u00104J\u0010\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u00104J\u000f\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010H\u00c6\u0003J\t\u0010M\u001a\u00020\u001aH\u00c6\u0003J\t\u0010N\u001a\u00020\u0005H\u00c6\u0003J\t\u0010O\u001a\u00020\u0003H\u00c6\u0003J\u00f4\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u00102\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010QJ\u0014\u0010R\u001a\u00020S2\b\u0010T\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010U\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010V\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\"R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\"R\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010+R\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010\"R\u0011\u0010\u0012\u001a\u00020\u0013\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0011\u0010\u0015\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010 R\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b3\u00104R\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u00105\u001a\u0004\b6\u00104R\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010-R\u0011\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u0011\u0010\u001b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0011\u0010\u001c\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010 \u00ca\u0001\f\bX\u0012\b\bY\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006W"}, d2={"Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "", "id", "", "name", "", "nameAlternative", "banner", "poster", "overview", "aired", "type", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "status", "Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "genres", "", "rating", "voteAverage", "", "season", "broadcast", "prequel", "sequel", "relatedIds", "views", "", "updatedAt", "episodeCount", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;JLjava/lang/String;I)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getNameAlternative", "getBanner", "getPoster", "getOverview", "getAired", "getType", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;", "getStatus", "()Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;", "getGenres", "()Ljava/util/List;", "getRating", "getVoteAverage", "()D", "getSeason", "getBroadcast", "getPrequel", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getSequel", "getRelatedIds", "getViews", "()J", "getUpdatedAt", "getEpisodeCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeType;Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeStatus;Ljava/util/List;Ljava/lang/String;DLjava/lang/String;ILjava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;JLjava/lang/String;I)Lcom/darkdeveloper/kawaiianimes/domain/model/Anime;", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class Anime {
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
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public Anime(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, AnimeType type, AnimeStatus status, List<String> genres, String rating, double voteAverage, String season, int broadcast, Integer prequel, Integer sequel, List<Integer> relatedIds, long views, String updatedAt, int episodeCount) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Intrinsics.checkNotNullParameter(relatedIds, (String)"relatedIds");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        this.id = var1_1;
        this.name = var2_2;
        this.nameAlternative = var3_3;
        this.banner = banner;
        this.poster = poster;
        this.overview = overview;
        this.aired = aired;
        this.type = type;
        this.status = status;
        this.genres = genres;
        this.rating = rating;
        this.voteAverage = voteAverage;
        this.season = season;
        this.broadcast = broadcast;
        this.prequel = prequel;
        this.sequel = sequel;
        this.relatedIds = relatedIds;
        this.views = views;
        this.updatedAt = updatedAt;
        this.episodeCount = episodeCount;
    }

    public /* synthetic */ Anime(int n, String string2, String string3, String string4, String string5, String string6, String string7, AnimeType animeType, AnimeStatus animeStatus, List list, String string8, double d, String string9, int n2, Integer n3, Integer n4, List list2, long l, String string10, int n5, int n6) {
        if ((n6 & 0x40000) != 0) {
            string10 = "";
        }
        this(n, string2, string3, string4, string5, string6, string7, animeType, animeStatus, list, string8, d, string9, n2, n3, n4, list2, l, string10, 0);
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

    /*
     * WARNING - void declaration
     */
    private static Anime copy(int id, String name, String nameAlternative, String banner, String poster, String overview, String aired, AnimeType type, AnimeStatus status, List<String> genres, String rating, double voteAverage, String season, int broadcast, Integer prequel, Integer sequel, List<Integer> relatedIds, long views, String updatedAt, int episodeCount) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)type), (String)"type");
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        Intrinsics.checkNotNullParameter(genres, (String)"genres");
        Intrinsics.checkNotNullParameter(relatedIds, (String)"relatedIds");
        Intrinsics.checkNotNullParameter((Object)updatedAt, (String)"updatedAt");
        return new Anime(n, (String)var1_1, (String)var2_2, (String)var3_3, poster, overview, aired, type, status, genres, rating, voteAverage, season, broadcast, prequel, sequel, relatedIds, views, updatedAt, episodeCount);
    }

    public static /* synthetic */ Anime copy$default$2e12549b(Anime anime, int n, String string2, String string3, String string4, String string5, String string6, String object, AnimeType enum_, AnimeStatus object2, List object3, String string7, double d, String object4, int n2, Integer object5, Integer n3, List list, long l, String string8, int n4, int n5) {
        n = anime.id;
        string2 = anime.name;
        string3 = anime.nameAlternative;
        string4 = anime.banner;
        string5 = anime.poster;
        string6 = anime.overview;
        object = anime.aired;
        enum_ = anime.type;
        object2 = anime.status;
        object3 = anime.genres;
        string7 = anime.rating;
        d = anime.voteAverage;
        object4 = anime.season;
        n2 = anime.broadcast;
        object5 = anime.prequel;
        n3 = anime.sequel;
        list = anime.relatedIds;
        l = anime.views;
        string8 = anime.updatedAt;
        String string9 = string2;
        String string10 = string3;
        String string11 = string4;
        String string12 = string5;
        String string13 = string6;
        String string14 = object;
        AnimeType animeType = enum_;
        AnimeStatus animeStatus = object2;
        List<String> list2 = object3;
        String string15 = string7;
        String string16 = object4;
        Integer n6 = object5;
        int n7 = n4;
        object5 = string8;
        long l2 = l;
        List<Integer> list3 = list;
        object4 = n3;
        Integer n8 = n6;
        int n9 = n2;
        string7 = string16;
        double d2 = d;
        object3 = string15;
        object2 = list2;
        enum_ = animeStatus;
        object = animeType;
        string6 = string14;
        string5 = string13;
        string4 = string12;
        string3 = string11;
        string2 = string10;
        String string17 = string9;
        int n10 = n;
        Intrinsics.checkNotNullParameter((Object)string17, (String)"name");
        Intrinsics.checkNotNullParameter((Object)object, (String)"type");
        Intrinsics.checkNotNullParameter((Object)enum_, (String)"status");
        Intrinsics.checkNotNullParameter((Object)object2, (String)"genres");
        Intrinsics.checkNotNullParameter(list3, (String)"relatedIds");
        Intrinsics.checkNotNullParameter((Object)object5, (String)"updatedAt");
        return new Anime(n10, string17, string2, string3, string4, string5, string6, (AnimeType)((Object)object), (AnimeStatus)enum_, (List<String>)object2, (String)object3, d2, string7, n9, n8, (Integer)object4, list3, l2, (String)object5, n7);
    }

    public final String toString() {
        return "Anime(id=" + this.id + ", name=" + this.name + ", nameAlternative=" + this.nameAlternative + ", banner=" + this.banner + ", poster=" + this.poster + ", overview=" + this.overview + ", aired=" + this.aired + ", type=" + this.type + ", status=" + this.status + ", genres=" + this.genres + ", rating=" + this.rating + ", voteAverage=" + this.voteAverage + ", season=" + this.season + ", broadcast=" + this.broadcast + ", prequel=" + this.prequel + ", sequel=" + this.sequel + ", relatedIds=" + this.relatedIds + ", views=" + this.views + ", updatedAt=" + this.updatedAt + ", episodeCount=" + this.episodeCount + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.id);
        n = n * 31 + this.name.hashCode();
        n = n * 31 + (this.nameAlternative == null ? 0 : this.nameAlternative.hashCode());
        n = n * 31 + (this.banner == null ? 0 : this.banner.hashCode());
        n = n * 31 + (this.poster == null ? 0 : this.poster.hashCode());
        n = n * 31 + (this.overview == null ? 0 : this.overview.hashCode());
        n = n * 31 + (this.aired == null ? 0 : this.aired.hashCode());
        n = n * 31 + this.type.hashCode();
        n = n * 31 + this.status.hashCode();
        n = n * 31 + ((Object)this.genres).hashCode();
        n = n * 31 + (this.rating == null ? 0 : this.rating.hashCode());
        n = n * 31 + Double.hashCode(this.voteAverage);
        n = n * 31 + (this.season == null ? 0 : this.season.hashCode());
        n = n * 31 + Integer.hashCode(this.broadcast);
        n = n * 31 + (this.prequel == null ? 0 : ((Object)this.prequel).hashCode());
        n = n * 31 + (this.sequel == null ? 0 : ((Object)this.sequel).hashCode());
        n = n * 31 + ((Object)this.relatedIds).hashCode();
        n = n * 31 + Long.hashCode(this.views);
        n = n * 31 + this.updatedAt.hashCode();
        n = n * 31 + Integer.hashCode(this.episodeCount);
        return n;
    }

    public final boolean equals(Object other) {
        Anime anime;
        if (this == other) {
            return true;
        }
        if (!(other instanceof Anime)) {
            return false;
        }
        anime = anime;
        if (this.id != anime.id) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)anime.name)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.nameAlternative, (Object)anime.nameAlternative)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.banner, (Object)anime.banner)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.poster, (Object)anime.poster)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.overview, (Object)anime.overview)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.aired, (Object)anime.aired)) {
            return false;
        }
        if (this.type != anime.type) {
            return false;
        }
        if (this.status != anime.status) {
            return false;
        }
        if (!Intrinsics.areEqual(this.genres, anime.genres)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.rating, (Object)anime.rating)) {
            return false;
        }
        if (Double.compare(this.voteAverage, anime.voteAverage) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.season, (Object)anime.season)) {
            return false;
        }
        if (this.broadcast != anime.broadcast) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.prequel, (Object)anime.prequel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sequel, (Object)anime.sequel)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.relatedIds, anime.relatedIds)) {
            return false;
        }
        if (this.views != anime.views) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updatedAt, (Object)anime.updatedAt)) {
            return false;
        }
        return this.episodeCount == anime.episodeCount;
    }
}

