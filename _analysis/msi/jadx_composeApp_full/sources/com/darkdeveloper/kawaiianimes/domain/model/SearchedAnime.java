package com.darkdeveloper.kawaiianimes.domain.model;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Episode.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/domain/model/SearchedAnime.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/domain/model/SearchedAnime;", "", "animeId", "", "visitedAt", "", "name", "poster", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnimeId", "()I", "getVisitedAt", "()Ljava/lang/String;", "getName", "getPoster", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SearchedAnime {
    private final int animeId;
    private final String visitedAt;
    private final String name;
    private final String poster;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.animeId;
    }

    private String component2() {
        return this.visitedAt;
    }

    private String component3() {
        return this.name;
    }

    private String component4() {
        return this.poster;
    }

    private static SearchedAnime copy(int animeId, String visitedAt, String name, String poster) {
        Intrinsics.checkNotNullParameter(visitedAt, "visitedAt");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SearchedAnime(animeId, visitedAt, name, poster);
    }

    public final String toString() {
        return "SearchedAnime(animeId=" + this.animeId + ", visitedAt=" + this.visitedAt + ", name=" + this.name + ", poster=" + this.poster + ")";
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.animeId) * 31) + this.visitedAt.hashCode()) * 31) + this.name.hashCode()) * 31) + (this.poster == null ? 0 : this.poster.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchedAnime)) {
            return false;
        }
        SearchedAnime searchedAnime = (SearchedAnime) other;
        return this.animeId == searchedAnime.animeId && Intrinsics.areEqual(this.visitedAt, searchedAnime.visitedAt) && Intrinsics.areEqual(this.name, searchedAnime.name) && Intrinsics.areEqual(this.poster, searchedAnime.poster);
    }

    public SearchedAnime(int animeId, String visitedAt, String name, String poster) {
        Intrinsics.checkNotNullParameter(visitedAt, "visitedAt");
        Intrinsics.checkNotNullParameter(name, "name");
        this.animeId = animeId;
        this.visitedAt = visitedAt;
        this.name = name;
        this.poster = poster;
    }

    public final int getAnimeId() {
        return this.animeId;
    }

    private String getVisitedAt() {
        return this.visitedAt;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoster() {
        return this.poster;
    }

    private static /* synthetic */ SearchedAnime copy$default$5e5c0fcb(SearchedAnime searchedAnime, int i, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            i = searchedAnime.animeId;
        }
        if ((i2 & 2) != 0) {
            str = searchedAnime.visitedAt;
        }
        if ((i2 & 4) != 0) {
            str2 = searchedAnime.name;
        }
        if ((i2 & 8) != 0) {
            str3 = searchedAnime.poster;
        }
        String str4 = str;
        String str5 = str2;
        Intrinsics.checkNotNullParameter(str4, "visitedAt");
        Intrinsics.checkNotNullParameter(str5, "name");
        return new SearchedAnime(i, str4, str5, str3);
    }
}
