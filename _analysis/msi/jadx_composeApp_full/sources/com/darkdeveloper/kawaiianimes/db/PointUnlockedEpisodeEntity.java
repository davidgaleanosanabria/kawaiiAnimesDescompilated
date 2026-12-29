package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: PointUnlockedEpisodeEntity.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeEntity.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeEntity;", "", "episode_id", "", "unlocked_at", "<init>", "(JJ)V", "getEpisode_id", "()J", "getUnlocked_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PointUnlockedEpisodeEntity {
    private final long episode_id;
    private final long unlocked_at;

    @JvmField
    private static int $stable;

    private long component1() {
        return this.episode_id;
    }

    private long component2() {
        return this.unlocked_at;
    }

    private static PointUnlockedEpisodeEntity copy(long episode_id, long unlocked_at) {
        return new PointUnlockedEpisodeEntity(episode_id, unlocked_at);
    }

    public final String toString() {
        long j = this.episode_id;
        long j2 = this.unlocked_at;
        return "PointUnlockedEpisodeEntity(episode_id=" + j + ", unlocked_at=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.episode_id) * 31) + Long.hashCode(this.unlocked_at);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointUnlockedEpisodeEntity)) {
            return false;
        }
        PointUnlockedEpisodeEntity pointUnlockedEpisodeEntity = (PointUnlockedEpisodeEntity) other;
        return this.episode_id == pointUnlockedEpisodeEntity.episode_id && this.unlocked_at == pointUnlockedEpisodeEntity.unlocked_at;
    }

    private PointUnlockedEpisodeEntity(long episode_id, long unlocked_at) {
        this.episode_id = episode_id;
        this.unlocked_at = unlocked_at;
    }

    private long getEpisode_id() {
        return this.episode_id;
    }

    private long getUnlocked_at() {
        return this.unlocked_at;
    }

    private static /* synthetic */ PointUnlockedEpisodeEntity copy$default$4654d780(PointUnlockedEpisodeEntity pointUnlockedEpisodeEntity, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = pointUnlockedEpisodeEntity.episode_id;
        }
        if ((i & 2) != 0) {
            j2 = pointUnlockedEpisodeEntity.unlocked_at;
        }
        return new PointUnlockedEpisodeEntity(j, j2);
    }
}
