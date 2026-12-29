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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0013\u001a\u00020\u0014H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0015"}, d2={"Lcom/darkdeveloper/kawaiianimes/db/CountByAnimeIds;", "", "anime_id", "", "episode_count", "", "<init>", "(IJ)V", "getAnime_id", "()I", "getEpisode_count", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CountByAnimeIds {
    private final int anime_id;
    private final long episode_count;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public CountByAnimeIds(int anime_id, long episode_count) {
        void var2_2;
        void var1_1;
        this.anime_id = var1_1;
        this.episode_count = var2_2;
    }

    public final int getAnime_id() {
        return this.anime_id;
    }

    public final long getEpisode_count() {
        return this.episode_count;
    }

    private int component1() {
        return this.anime_id;
    }

    private long component2() {
        return this.episode_count;
    }

    /*
     * WARNING - void declaration
     */
    private static CountByAnimeIds copy(int anime_id, long episode_count) {
        void var1_1;
        int n;
        return new CountByAnimeIds(n, (long)var1_1);
    }

    private static /* synthetic */ CountByAnimeIds copy$default$8069623(CountByAnimeIds countByAnimeIds2, int n, long l, int n2) {
        if ((n2 & 1) != 0) {
            n = countByAnimeIds2.anime_id;
        }
        if ((n2 & 2) != 0) {
            l = countByAnimeIds2.episode_count;
        }
        long l2 = l;
        int n3 = n;
        return new CountByAnimeIds(n3, l2);
    }

    public final String toString() {
        return "CountByAnimeIds(anime_id=" + this.anime_id + ", episode_count=" + this.episode_count + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.anime_id);
        n = n * 31 + Long.hashCode(this.episode_count);
        return n;
    }

    public final boolean equals(Object other) {
        CountByAnimeIds countByAnimeIds2;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CountByAnimeIds)) {
            return false;
        }
        countByAnimeIds2 = countByAnimeIds2;
        if (this.anime_id != countByAnimeIds2.anime_id) {
            return false;
        }
        return this.episode_count == countByAnimeIds2.episode_count;
    }
}

