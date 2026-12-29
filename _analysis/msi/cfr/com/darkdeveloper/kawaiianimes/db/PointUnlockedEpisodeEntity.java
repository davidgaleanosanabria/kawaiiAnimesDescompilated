/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.db;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/PointUnlockedEpisodeEntity;", "", "episode_id", "", "unlocked_at", "<init>", "(JJ)V", "getEpisode_id", "()J", "getUnlocked_at", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PointUnlockedEpisodeEntity {
    private final long episode_id;
    private final long unlocked_at;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PointUnlockedEpisodeEntity(long episode_id, long unlocked_at) {
        void var3_2;
        void var1_1;
        this.episode_id = var1_1;
        this.unlocked_at = var3_2;
    }

    private long getEpisode_id() {
        return this.episode_id;
    }

    private long getUnlocked_at() {
        return this.unlocked_at;
    }

    private long component1() {
        return this.episode_id;
    }

    private long component2() {
        return this.unlocked_at;
    }

    /*
     * WARNING - void declaration
     */
    private static PointUnlockedEpisodeEntity copy(long episode_id, long unlocked_at) {
        void var2_1;
        long l;
        return new PointUnlockedEpisodeEntity(l, (long)var2_1);
    }

    private static /* synthetic */ PointUnlockedEpisodeEntity copy$default$4654d780(PointUnlockedEpisodeEntity pointUnlockedEpisodeEntity, long l, long l2, int n) {
        if ((n & 1) != 0) {
            l = pointUnlockedEpisodeEntity.episode_id;
        }
        if ((n & 2) != 0) {
            l2 = pointUnlockedEpisodeEntity.unlocked_at;
        }
        long l3 = l2;
        long l4 = l;
        return new PointUnlockedEpisodeEntity(l4, l3);
    }

    public final String toString() {
        return "PointUnlockedEpisodeEntity(episode_id=" + this.episode_id + ", unlocked_at=" + this.unlocked_at + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.episode_id);
        n = n * 31 + Long.hashCode(this.unlocked_at);
        return n;
    }

    public final boolean equals(Object other) {
        PointUnlockedEpisodeEntity pointUnlockedEpisodeEntity;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PointUnlockedEpisodeEntity)) {
            return false;
        }
        pointUnlockedEpisodeEntity = pointUnlockedEpisodeEntity;
        if (this.episode_id != pointUnlockedEpisodeEntity.episode_id) {
            return false;
        }
        return this.unlocked_at == pointUnlockedEpisodeEntity.unlocked_at;
    }
}

