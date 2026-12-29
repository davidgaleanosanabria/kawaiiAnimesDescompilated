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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0007H\u00c6\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0018\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0019\u001a\u00020\u0007H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001b"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity;", "", "episode_id", "", "user_id", "anime_id", "viewed_at", "", "<init>", "(IIILjava/lang/String;)V", "getEpisode_id", "()I", "getUser_id", "getAnime_id", "getViewed_at", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ViewedEpisodeEntity {
    private final int episode_id;
    private final int user_id;
    private final int anime_id;
    private final String viewed_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private ViewedEpisodeEntity(int episode_id, int user_id, int anime_id, String viewed_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)viewed_at, (String)"viewed_at");
        this.episode_id = var1_1;
        this.user_id = var2_2;
        this.anime_id = var3_3;
        this.viewed_at = viewed_at;
    }

    private int getEpisode_id() {
        return this.episode_id;
    }

    private int getUser_id() {
        return this.user_id;
    }

    private int getAnime_id() {
        return this.anime_id;
    }

    private String getViewed_at() {
        return this.viewed_at;
    }

    private int component1() {
        return this.episode_id;
    }

    private int component2() {
        return this.user_id;
    }

    private int component3() {
        return this.anime_id;
    }

    private String component4() {
        return this.viewed_at;
    }

    /*
     * WARNING - void declaration
     */
    private static ViewedEpisodeEntity copy(int episode_id, int user_id, int anime_id, String viewed_at) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)viewed_at, (String)"viewed_at");
        return new ViewedEpisodeEntity(n, (int)var1_1, (int)var2_2, (String)var3_3);
    }

    private static /* synthetic */ ViewedEpisodeEntity copy$default$743339f1(ViewedEpisodeEntity viewedEpisodeEntity, int n, int n2, int n3, String string2, int n4) {
        if ((n4 & 1) != 0) {
            n = viewedEpisodeEntity.episode_id;
        }
        if ((n4 & 2) != 0) {
            n2 = viewedEpisodeEntity.user_id;
        }
        if ((n4 & 4) != 0) {
            n3 = viewedEpisodeEntity.anime_id;
        }
        if ((n4 & 8) != 0) {
            string2 = viewedEpisodeEntity.viewed_at;
        }
        int n5 = n;
        int n6 = n2;
        String string3 = string2;
        n2 = n3;
        n = n6;
        int n7 = n5;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"viewed_at");
        return new ViewedEpisodeEntity(n7, n, n2, string3);
    }

    public final String toString() {
        return "ViewedEpisodeEntity(episode_id=" + this.episode_id + ", user_id=" + this.user_id + ", anime_id=" + this.anime_id + ", viewed_at=" + this.viewed_at + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.episode_id);
        n = n * 31 + Integer.hashCode(this.user_id);
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + this.viewed_at.hashCode();
        return n;
    }

    public final boolean equals(Object other) {
        ViewedEpisodeEntity viewedEpisodeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ViewedEpisodeEntity)) {
            return false;
        }
        viewedEpisodeEntity = viewedEpisodeEntity;
        if (this.episode_id != viewedEpisodeEntity.episode_id) {
            return false;
        }
        if (this.user_id != viewedEpisodeEntity.user_id) {
            return false;
        }
        if (this.anime_id != viewedEpisodeEntity.anime_id) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.viewed_at, (Object)viewedEpisodeEntity.viewed_at);
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BC\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\b\u0010\tR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000b\u00ca\u0001\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u000e"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/ViewedEpisodeEntity$Adapter;", "", "episode_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "user_idAdapter", "anime_idAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getEpisode_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getUser_idAdapter", "getAnime_idAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> episode_idAdapter;
        private final ColumnAdapter<Integer, Long> user_idAdapter;
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> episode_idAdapter, ColumnAdapter<Integer, Long> user_idAdapter, ColumnAdapter<Integer, Long> anime_idAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(episode_idAdapter, (String)"episode_idAdapter");
            Intrinsics.checkNotNullParameter(user_idAdapter, (String)"user_idAdapter");
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            this.episode_idAdapter = var1_1;
            this.user_idAdapter = var2_2;
            this.anime_idAdapter = var3_3;
        }

        public final ColumnAdapter<Integer, Long> getEpisode_idAdapter() {
            return this.episode_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getUser_idAdapter() {
            return this.user_idAdapter;
        }

        public final ColumnAdapter<Integer, Long> getAnime_idAdapter() {
            return this.anime_idAdapter;
        }
    }
}

