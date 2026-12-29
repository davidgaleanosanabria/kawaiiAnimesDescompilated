/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileScreenKt;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\rH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u00ca\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0018"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryStats;", "", "uniqueAnimeCount", "", "approximateMinutes", "", "<init>", "(IJ)V", "getUniqueAnimeCount", "()I", "getApproximateMinutes", "()J", "approximateDuration", "", "getApproximateDuration", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileLibraryStats {
    private final int uniqueAnimeCount;
    private final long approximateMinutes;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ProfileLibraryStats(int uniqueAnimeCount, long approximateMinutes) {
        void var2_2;
        void var1_1;
        this.uniqueAnimeCount = var1_1;
        this.approximateMinutes = var2_2;
    }

    public final int getUniqueAnimeCount() {
        return this.uniqueAnimeCount;
    }

    private long getApproximateMinutes() {
        return this.approximateMinutes;
    }

    public final String getApproximateDuration() {
        return ProfileScreenKt.access$formatApproximateDuration(this.approximateMinutes);
    }

    private int component1() {
        return this.uniqueAnimeCount;
    }

    private long component2() {
        return this.approximateMinutes;
    }

    /*
     * WARNING - void declaration
     */
    private static ProfileLibraryStats copy(int uniqueAnimeCount, long approximateMinutes) {
        void var1_1;
        int n;
        return new ProfileLibraryStats(n, (long)var1_1);
    }

    private static /* synthetic */ ProfileLibraryStats copy$default$60be15bd(ProfileLibraryStats profileLibraryStats, int n, long l, int n2) {
        if ((n2 & 1) != 0) {
            n = profileLibraryStats.uniqueAnimeCount;
        }
        if ((n2 & 2) != 0) {
            l = profileLibraryStats.approximateMinutes;
        }
        long l2 = l;
        int n3 = n;
        return new ProfileLibraryStats(n3, l2);
    }

    public final String toString() {
        return "ProfileLibraryStats(uniqueAnimeCount=" + this.uniqueAnimeCount + ", approximateMinutes=" + this.approximateMinutes + ")";
    }

    public final int hashCode() {
        int n = Integer.hashCode(this.uniqueAnimeCount);
        n = n * 31 + Long.hashCode(this.approximateMinutes);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileLibraryStats profileLibraryStats;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLibraryStats)) {
            return false;
        }
        profileLibraryStats = profileLibraryStats;
        if (this.uniqueAnimeCount != profileLibraryStats.uniqueAnimeCount) {
            return false;
        }
        return this.approximateMinutes == profileLibraryStats.approximateMinutes;
    }
}

