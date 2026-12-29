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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0005H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity;", "", "anime_id", "", "visited_at", "", "<init>", "(ILjava/lang/String;)V", "getAnime_id", "()I", "getVisited_at", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class SearchedAnimeEntity {
    private final int anime_id;
    private final String visited_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private SearchedAnimeEntity(int anime_id, String visited_at) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)visited_at, (String)"visited_at");
        this.anime_id = var1_1;
        this.visited_at = var2_2;
    }

    private int getAnime_id() {
        return this.anime_id;
    }

    private String getVisited_at() {
        return this.visited_at;
    }

    private int component1() {
        return this.anime_id;
    }

    private String component2() {
        return this.visited_at;
    }

    /*
     * WARNING - void declaration
     */
    private static SearchedAnimeEntity copy(int anime_id, String visited_at) {
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)visited_at, (String)"visited_at");
        return new SearchedAnimeEntity(n, (String)var1_1);
    }

    private static /* synthetic */ SearchedAnimeEntity copy$default$722f947d(SearchedAnimeEntity searchedAnimeEntity, int n, String string2, int n2) {
        if ((n2 & 1) != 0) {
            n = searchedAnimeEntity.anime_id;
        }
        if ((n2 & 2) != 0) {
            string2 = searchedAnimeEntity.visited_at;
        }
        String string3 = string2;
        int n3 = n;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"visited_at");
        return new SearchedAnimeEntity(n3, string3);
    }

    public final String toString() {
        return "SearchedAnimeEntity(anime_id=" + this.anime_id + ", visited_at=" + this.visited_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + this.visited_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        SearchedAnimeEntity searchedAnimeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchedAnimeEntity)) {
            return false;
        }
        searchedAnimeEntity = searchedAnimeEntity;
        if (this.anime_id != searchedAnimeEntity.anime_id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.visited_at, (Object)searchedAnimeEntity.visited_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00ca\u0001\f\b\u000b\u0012\b\b\f\u0012\u0004\b\u0003\u0010\u0000\u00a8\u0006\n"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/SearchedAnimeEntity$Adapter;", "", "anime_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;)V", "getAnime_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=0)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> anime_idAdapter) {
            void var1_1;
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            this.anime_idAdapter = var1_1;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }
    }
}

