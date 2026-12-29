package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SelectSearchedAnimes.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SelectSearchedAnimes.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J3\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SelectSearchedAnimes;", "", "anime_id", "", "visited_at", "", "name", "poster", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnime_id", "()I", "getVisited_at", "()Ljava/lang/String;", "getName", "getPoster", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SelectSearchedAnimes {
    private final int anime_id;
    private final String visited_at;
    private final String name;
    private final String poster;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.visited_at;
    }

    private String component3() {
        return this.name;
    }

    private String component4() {
        return this.poster;
    }

    private static SelectSearchedAnimes copy(int anime_id, String visited_at, String name, String poster) {
        Intrinsics.checkNotNullParameter(visited_at, "visited_at");
        Intrinsics.checkNotNullParameter(name, "name");
        return new SelectSearchedAnimes(anime_id, visited_at, name, poster);
    }

    public final String toString() {
        return "SelectSearchedAnimes(anime_id=" + this.anime_id + ", visited_at=" + this.visited_at + ", name=" + this.name + ", poster=" + this.poster + ")";
    }

    public final int hashCode() {
        return (((((Integer.hashCode(this.anime_id) * 31) + this.visited_at.hashCode()) * 31) + this.name.hashCode()) * 31) + (this.poster == null ? 0 : this.poster.hashCode());
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectSearchedAnimes)) {
            return false;
        }
        SelectSearchedAnimes selectSearchedAnimes = (SelectSearchedAnimes) other;
        return this.anime_id == selectSearchedAnimes.anime_id && Intrinsics.areEqual(this.visited_at, selectSearchedAnimes.visited_at) && Intrinsics.areEqual(this.name, selectSearchedAnimes.name) && Intrinsics.areEqual(this.poster, selectSearchedAnimes.poster);
    }

    public SelectSearchedAnimes(int anime_id, String visited_at, String name, String poster) {
        Intrinsics.checkNotNullParameter(visited_at, "visited_at");
        Intrinsics.checkNotNullParameter(name, "name");
        this.anime_id = anime_id;
        this.visited_at = visited_at;
        this.name = name;
        this.poster = poster;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final String getVisited_at() {
        return this.visited_at;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPoster() {
        return this.poster;
    }

    private static /* synthetic */ SelectSearchedAnimes copy$default$6efa663d(SelectSearchedAnimes selectSearchedAnimes, int i, String str, String str2, String str3, int i2) {
        if ((i2 & 1) != 0) {
            i = selectSearchedAnimes.anime_id;
        }
        if ((i2 & 2) != 0) {
            str = selectSearchedAnimes.visited_at;
        }
        if ((i2 & 4) != 0) {
            str2 = selectSearchedAnimes.name;
        }
        if ((i2 & 8) != 0) {
            str3 = selectSearchedAnimes.poster;
        }
        String str4 = str;
        String str5 = str2;
        Intrinsics.checkNotNullParameter(str4, "visited_at");
        Intrinsics.checkNotNullParameter(str5, "name");
        return new SelectSearchedAnimes(i, str4, str5, str3);
    }
}
