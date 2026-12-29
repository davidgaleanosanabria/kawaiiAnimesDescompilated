package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import app.cash.sqldelight.ColumnAdapter;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: WatchProgressEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/WatchProgressEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001:\u0001)BG\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\bHÆ\u0003J\t\u0010!\u001a\u00020\bHÆ\u0003J\t\u0010\"\u001a\u00020\u000bHÆ\u0003J\t\u0010#\u001a\u00020\rHÆ\u0003JY\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\rHÆ\u0001J\u0014\u0010%\u001a\u00020\r2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010(\u001a\u00020\u000bHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\t\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bÊ\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity;", "", "episode_id", "", "user_id", "anime_id", "episode_number", "position_ms", "", "duration_ms", "updated_at", "", "completed", "", "<init>", "(IIIIJJLjava/lang/String;Z)V", "getEpisode_id", "()I", "getUser_id", "getAnime_id", "getEpisode_number", "getPosition_ms", "()J", "getDuration_ms", "getUpdated_at", "()Ljava/lang/String;", "getCompleted", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "toString", "Adapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class WatchProgressEntity {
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

    private static WatchProgressEntity copy(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, String updated_at, boolean completed) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        return new WatchProgressEntity(episode_id, user_id, anime_id, episode_number, position_ms, duration_ms, updated_at, completed);
    }

    public final String toString() {
        int i = this.episode_id;
        int i2 = this.user_id;
        int i3 = this.anime_id;
        int i4 = this.episode_number;
        long j = this.position_ms;
        long j2 = this.duration_ms;
        String str = this.updated_at;
        boolean z = this.completed;
        return "WatchProgressEntity(episode_id=" + i + ", user_id=" + i2 + ", anime_id=" + i3 + ", episode_number=" + i4 + ", position_ms=" + j + ", duration_ms=" + i + ", updated_at=" + j2 + ", completed=" + i + ")";
    }

    public final int hashCode() {
        return (((((((((((((Integer.hashCode(this.episode_id) * 31) + Integer.hashCode(this.user_id)) * 31) + Integer.hashCode(this.anime_id)) * 31) + Integer.hashCode(this.episode_number)) * 31) + Long.hashCode(this.position_ms)) * 31) + Long.hashCode(this.duration_ms)) * 31) + this.updated_at.hashCode()) * 31) + Boolean.hashCode(this.completed);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WatchProgressEntity)) {
            return false;
        }
        WatchProgressEntity watchProgressEntity = (WatchProgressEntity) other;
        return this.episode_id == watchProgressEntity.episode_id && this.user_id == watchProgressEntity.user_id && this.anime_id == watchProgressEntity.anime_id && this.episode_number == watchProgressEntity.episode_number && this.position_ms == watchProgressEntity.position_ms && this.duration_ms == watchProgressEntity.duration_ms && Intrinsics.areEqual(this.updated_at, watchProgressEntity.updated_at) && this.completed == watchProgressEntity.completed;
    }

    public WatchProgressEntity(int episode_id, int user_id, int anime_id, int episode_number, long position_ms, long duration_ms, String updated_at, boolean completed) {
        Intrinsics.checkNotNullParameter(updated_at, "updated_at");
        this.episode_id = episode_id;
        this.user_id = user_id;
        this.anime_id = anime_id;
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

    /* JADX INFO: compiled from: WatchProgressEntity.kt */
    /* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter.class */
    @StabilityInferred(parameters = 1)
    @Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001BW\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\t\u0010\nR\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fÊ\u0001\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0010"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/WatchProgressEntity$Adapter;", "", "episode_idAdapter", "Lapp/cash/sqldelight/ColumnAdapter;", "", "", "user_idAdapter", "anime_idAdapter", "episode_numberAdapter", "<init>", "(Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;Lapp/cash/sqldelight/ColumnAdapter;)V", "getEpisode_idAdapter", "()Lapp/cash/sqldelight/ColumnAdapter;", "getUser_idAdapter", "getAnime_idAdapter", "getEpisode_numberAdapter", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
    public static final class Adapter {
        private final ColumnAdapter<Integer, Long> episode_idAdapter;
        private final ColumnAdapter<Integer, Long> user_idAdapter;
        private final ColumnAdapter<Integer, Long> anime_idAdapter;
        private final ColumnAdapter<Integer, Long> episode_numberAdapter;

        @JvmField
        private static int $stable;

        public Adapter(ColumnAdapter<Integer, Long> columnAdapter, ColumnAdapter<Integer, Long> columnAdapter2, ColumnAdapter<Integer, Long> columnAdapter3, ColumnAdapter<Integer, Long> columnAdapter4) {
            Intrinsics.checkNotNullParameter(columnAdapter, "episode_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter2, "user_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter3, "anime_idAdapter");
            Intrinsics.checkNotNullParameter(columnAdapter4, "episode_numberAdapter");
            this.episode_idAdapter = columnAdapter;
            this.user_idAdapter = columnAdapter2;
            this.anime_idAdapter = columnAdapter3;
            this.episode_numberAdapter = columnAdapter4;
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

    private static /* synthetic */ WatchProgressEntity copy$default$753e2308(WatchProgressEntity watchProgressEntity, int i, int i2, int i3, int i4, long j, long j2, String str, boolean z, int i5) {
        if ((i5 & 1) != 0) {
            i = watchProgressEntity.episode_id;
        }
        if ((i5 & 2) != 0) {
            i2 = watchProgressEntity.user_id;
        }
        if ((i5 & 4) != 0) {
            i3 = watchProgressEntity.anime_id;
        }
        if ((i5 & 8) != 0) {
            i4 = watchProgressEntity.episode_number;
        }
        if ((i5 & 16) != 0) {
            j = watchProgressEntity.position_ms;
        }
        if ((i5 & 32) != 0) {
            j2 = watchProgressEntity.duration_ms;
        }
        if ((i5 & 64) != 0) {
            str = watchProgressEntity.updated_at;
        }
        if ((i5 & 128) != 0) {
            z = watchProgressEntity.completed;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "updated_at");
        return new WatchProgressEntity(i, i2, i3, i4, j, j2, str2, z);
    }
}
