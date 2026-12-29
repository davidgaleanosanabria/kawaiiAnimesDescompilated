package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: ProfileScreen.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryStats.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0003HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\rHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\f\u001a\u00020\r8F¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fÊ\u0001\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0018"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileLibraryStats;", "", "uniqueAnimeCount", "", "approximateMinutes", "", "<init>", "(IJ)V", "getUniqueAnimeCount", "()I", "getApproximateMinutes", "()J", "approximateDuration", "", "getApproximateDuration", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileLibraryStats {
    private final int uniqueAnimeCount;
    private final long approximateMinutes;

    @JvmField
    private static int $stable;

    private int component1() {
        return this.uniqueAnimeCount;
    }

    private long component2() {
        return this.approximateMinutes;
    }

    private static ProfileLibraryStats copy(int uniqueAnimeCount, long approximateMinutes) {
        return new ProfileLibraryStats(uniqueAnimeCount, approximateMinutes);
    }

    public final String toString() {
        return "ProfileLibraryStats(uniqueAnimeCount=" + this.uniqueAnimeCount + ", approximateMinutes=" + this.approximateMinutes + ")";
    }

    public final int hashCode() {
        return (Integer.hashCode(this.uniqueAnimeCount) * 31) + Long.hashCode(this.approximateMinutes);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileLibraryStats)) {
            return false;
        }
        ProfileLibraryStats profileLibraryStats = (ProfileLibraryStats) other;
        return this.uniqueAnimeCount == profileLibraryStats.uniqueAnimeCount && this.approximateMinutes == profileLibraryStats.approximateMinutes;
    }

    public ProfileLibraryStats(int uniqueAnimeCount, long approximateMinutes) {
        this.uniqueAnimeCount = uniqueAnimeCount;
        this.approximateMinutes = approximateMinutes;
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

    private static /* synthetic */ ProfileLibraryStats copy$default$60be15bd(ProfileLibraryStats profileLibraryStats, int i, long j, int i2) {
        if ((i2 & 1) != 0) {
            i = profileLibraryStats.uniqueAnimeCount;
        }
        if ((i2 & 2) != 0) {
            j = profileLibraryStats.approximateMinutes;
        }
        return new ProfileLibraryStats(i, j);
    }
}
