package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SearchedAnimeEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0015"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity;", "", "anime_id", "", "visited_at", "", "<init>", "(ILjava/lang/String;)V", "getAnime_id", "()I", "getVisited_at", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class SearchedAnimeEntity {
    private final int anime_id;
    private final String visited_at;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.visited_at;
    }

    private static SearchedAnimeEntity copy(int anime_id, String visited_at) {
        Intrinsics.checkNotNullParameter(visited_at, "visited_at");
        return new SearchedAnimeEntity(anime_id, visited_at);
    }

    public final String toString() {
        return "SearchedAnimeEntity(anime_id=" + this.anime_id + ", visited_at=" + this.visited_at + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.anime_id) * 31) + this.visited_at.hashCode();
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchedAnimeEntity)) {
            return false;
        }
        SearchedAnimeEntity searchedAnimeEntity = (SearchedAnimeEntity) other;
        return this.anime_id == searchedAnimeEntity.anime_id && Intrinsics.areEqual(this.visited_at, searchedAnimeEntity.visited_at);
    }

    private SearchedAnimeEntity(int anime_id, String visited_at) {
        Intrinsics.checkNotNullParameter(visited_at, "visited_at");
        this.anime_id = anime_id;
        this.visited_at = visited_at;
    }

    private int getAnime_id() {
        return this.anime_id;
    }

    private String getVisited_at() {
        return this.visited_at;
    }

    /* JADX INFO: compiled from: SearchedAnimeEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter.class */
    @StabilityInferred(parameters = 0)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tÊ\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000¨\u0006\n"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> anime_idAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter) {
            Intrinsics.checkNotNullParameter(columnAdapter, "anime_idAdapter");
            this.anime_idAdapter = columnAdapter;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }
    }

    private static /* synthetic */ SearchedAnimeEntity copy$default$722f947d(SearchedAnimeEntity searchedAnimeEntity, int i, String str, int i2) {
        if ((i2 & 1) != 0) {
            i = searchedAnimeEntity.anime_id;
        }
        if ((i2 & 2) != 0) {
            str = searchedAnimeEntity.visited_at;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "visited_at");
        return new SearchedAnimeEntity(i, str2);
    }
}
