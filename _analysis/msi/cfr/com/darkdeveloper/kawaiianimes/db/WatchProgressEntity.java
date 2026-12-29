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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\bH\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003J\t\u0010#\u001a\u00020\rH\u00c6\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rH\u00c6\u0001J\u0014\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010'\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010(\u001a\u00020\u000bH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\u00ca\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006*"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity;", "", "episode_id", "", "user_id", "anime_id", "episode_number", "position_ms", "", "duration_ms", "updated_at", "", "completed", "", "<init>", "(IIIIJJLjava/lang/String;Z)V", "getEpisode_id", "()I", "getUser_id", "getAnime_id", "getEpisode_number", "getPosition_ms", "()J", "getDuration_ms", "getUpdated_at", "()Ljava/lang/String;", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class WatchProgressEntity {
    private final int episode_id;
    private final int user_id;
    private final int anime_id;
    private final int episode_number;
    private final long position_ms;
    private final long duration_ms;
    private final String updated_at;
    private final boolean completed;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public WatchProgressEntity(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, String updated_at, boolean completed) {
        void var3_3;
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        this.episode_id = var1_1;
        this.user_id = var2_2;
        this.anime_id = var3_3;
        this.episode_number = episode_number;
        this.position_ms = position_ms;
        this.duration_ms = duration_ms;
        this.updated_at = updated_at;
        this.completed = completed;
    }

    public final int getEpisode_id() {
        return this.episode_id;
    }

    private int getUser_id() {
        return this.user_id;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final int getEpisode_number() {
        return this.episode_number;
    }

    public final long getPosition_ms() {
        return this.position_ms;
    }

    public final long getDuration_ms() {
        return this.duration_ms;
    }

    public final String getUpdated_at() {
        return this.updated_at;
    }

    public final boolean getCompleted() {
        return this.completed;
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

    private int component4() {
        return this.episode_number;
    }

    private long component5() {
        return this.position_ms;
    }

    private long component6() {
        return this.duration_ms;
    }

    private String component7() {
        return this.updated_at;
    }

    private boolean component8() {
        return this.completed;
    }

    /*
     * WARNING - void declaration
     */
    private static WatchProgressEntity copy(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, String updated_at, boolean completed) {
        void var3_3;
        void var2_2;
        void var1_1;
        int n;
        Intrinsics.checkNotNullParameter((Object)updated_at, (String)"updated_at");
        return new WatchProgressEntity(n, (int)var1_1, (int)var2_2, (int)var3_3, position_ms, duration_ms, updated_at, completed);
    }

    private static /* synthetic */ WatchProgressEntity copy$default$753e2308(WatchProgressEntity watchProgressEntity, int n, int n2, int n3, int n4, long l, long l2, String string2, boolean bl, int n5) {
        if ((n5 & 1) != 0) {
            n = watchProgressEntity.episode_id;
        }
        if ((n5 & 2) != 0) {
            n2 = watchProgressEntity.user_id;
        }
        if ((n5 & 4) != 0) {
            n3 = watchProgressEntity.anime_id;
        }
        if ((n5 & 8) != 0) {
            n4 = watchProgressEntity.episode_number;
        }
        if ((n5 & 0x10) != 0) {
            l = watchProgressEntity.position_ms;
        }
        if ((n5 & 0x20) != 0) {
            l2 = watchProgressEntity.duration_ms;
        }
        if ((n5 & 0x40) != 0) {
            string2 = watchProgressEntity.updated_at;
        }
        if ((n5 & 0x80) != 0) {
            bl = watchProgressEntity.completed;
        }
        int n6 = n;
        int n7 = n2;
        int n8 = n3;
        boolean bl2 = bl;
        String string3 = string2;
        long l3 = l2;
        long l4 = l;
        n3 = n4;
        n2 = n8;
        n = n7;
        int n9 = n6;
        Intrinsics.checkNotNullParameter((Object)string3, (String)"updated_at");
        return new WatchProgressEntity(n9, n, n2, n3, l4, l3, string3, bl2);
    }

    public final String toString() {
        return "WatchProgressEntity(episode_id=" + this.episode_id + ", user_id=" + this.user_id + ", anime_id=" + this.anime_id + ", episode_number=" + this.episode_number + ", position_ms=" + this.position_ms + ", duration_ms=" + this.duration_ms + ", updated_at=" + this.updated_at + ", completed=" + this.completed + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.episode_id);
        n = n * 31 + Integer.hashCode(this.user_id);
        n = n * 31 + Integer.hashCode(this.anime_id);
        n = n * 31 + Integer.hashCode(this.episode_number);
        n = n * 31 + Long.hashCode(this.position_ms);
        n = n * 31 + Long.hashCode(this.duration_ms);
        n = n * 31 + this.updated_at.hashCode();
        n = n * 31 + Boolean.hashCode(this.completed);
        return n;
    }

    public final boolean equals(Object other) {
        WatchProgressEntity watchProgressEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProgressEntity)) {
            return false;
        }
        watchProgressEntity = watchProgressEntity;
        if (this.episode_id != watchProgressEntity.episode_id) {
            return false;
        }
        if (this.user_id != watchProgressEntity.user_id) {
            return false;
        }
        if (this.anime_id != watchProgressEntity.anime_id) {
            return false;
        }
        if (this.episode_number != watchProgressEntity.episode_number) {
            return false;
        }
        if (this.position_ms != watchProgressEntity.position_ms) {
            return false;
        }
        if (this.duration_ms != watchProgressEntity.duration_ms) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.updated_at, (Object)watchProgressEntity.updated_at)) {
            return false;
        }
        return this.completed == watchProgressEntity.completed;
    }

    @Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\f\u00ca\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0010"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "", "episode_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "user_idAdapter", "anime_idAdapter", "episode_numberAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getEpisode_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getUser_idAdapter", "getAnime_idAdapter", "getEpisode_numberAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    @StabilityInferred(parameters=1)
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> episode_idAdapter;
        private final ColumnAdapter<Integer, Long> user_idAdapter;
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        private final ColumnAdapter<Integer, Long> episode_numberAdapter;
        @JvmField
        private static int $stable;

        /*
         * WARNING - void declaration
         */
        public Adapter(ColumnAdapter<Integer, Long> episode_idAdapter, ColumnAdapter<Integer, Long> user_idAdapter, ColumnAdapter<Integer, Long> anime_idAdapter, ColumnAdapter<Integer, Long> episode_numberAdapter) {
            void var3_3;
            void var2_2;
            void var1_1;
            Intrinsics.checkNotNullParameter(episode_idAdapter, (String)"episode_idAdapter");
            Intrinsics.checkNotNullParameter(user_idAdapter, (String)"user_idAdapter");
            Intrinsics.checkNotNullParameter(anime_idAdapter, (String)"anime_idAdapter");
            Intrinsics.checkNotNullParameter(episode_numberAdapter, (String)"episode_numberAdapter");
            this.episode_idAdapter = var1_1;
            this.user_idAdapter = var2_2;
            this.anime_idAdapter = var3_3;
            this.episode_numberAdapter = episode_numberAdapter;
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

        public final ColumnAdapter<Integer, Long> getEpisode_numberAdapter() {
            return this.episode_numberAdapter;
        }
    }
}

