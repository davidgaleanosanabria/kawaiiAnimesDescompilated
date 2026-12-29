package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Anime.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate.class */
@StabilityInferred(parameters = 0)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007HÆ\u0001J\u0014\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0017\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/AnimeRecommendationCandidate;", "", "id", "", "name", "", "genres", "", "<init>", "(ILjava/lang/String;Ljava/util/List;)V", "getId", "()I", "getName", "()Ljava/lang/String;", "getGenres", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class AnimeRecommendationCandidate {
    private final int id;
    private final String name;
    private final List<String> genres;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.id;
    }

    private String component2() {
        return this.name;
    }

    private List<String> component3() {
        return this.genres;
    }

    private static AnimeRecommendationCandidate copy(int id, String name, List<String> genres) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(genres, "genres");
        return new AnimeRecommendationCandidate(id, name, genres);
    }

    public final String toString() {
        return "AnimeRecommendationCandidate(id=" + this.id + ", name=" + this.name + ", genres=" + this.genres + ")";
    }

    public final int hashCode() {
        return (((Integer.hashCode(this.id) * 31) + this.name.hashCode()) * 31) + this.genres.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AnimeRecommendationCandidate)) {
            return false;
        }
        AnimeRecommendationCandidate animeRecommendationCandidate = (AnimeRecommendationCandidate) other;
        return this.id == animeRecommendationCandidate.id && Intrinsics.areEqual(this.name, animeRecommendationCandidate.name) && Intrinsics.areEqual(this.genres, animeRecommendationCandidate.genres);
    }

    public AnimeRecommendationCandidate(int id, String name, List<String> list) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(list, "genres");
        this.id = id;
        this.name = name;
        this.genres = list;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    private static /* synthetic */ AnimeRecommendationCandidate copy$default$7c309fe0(AnimeRecommendationCandidate animeRecommendationCandidate, int i, String str, List list, int i2) {
        if ((i2 & 1) != 0) {
            i = animeRecommendationCandidate.id;
        }
        if ((i2 & 2) != 0) {
            str = animeRecommendationCandidate.name;
        }
        if ((i2 & 4) != 0) {
            list = animeRecommendationCandidate.genres;
        }
        String str2 = str;
        List list2 = list;
        Intrinsics.checkNotNullParameter(str2, "name");
        Intrinsics.checkNotNullParameter(list2, "genres");
        return new AnimeRecommendationCandidate(i, str2, list2);
    }
}
