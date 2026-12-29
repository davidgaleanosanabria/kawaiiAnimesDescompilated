/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/data/download/PersistedDownloadProgress;", "", "progress", "", "downloadedBytes", "", "<init>", "(DJ)V", "getProgress", "()D", "getDownloadedBytes", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PersistedDownloadProgress {
    private final double progress;
    private final long downloadedBytes;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public PersistedDownloadProgress(double progress, long downloadedBytes) {
        void var3_2;
        void var1_1;
        this.progress = var1_1;
        this.downloadedBytes = var3_2;
    }

    private double getProgress() {
        return this.progress;
    }

    private long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    private double component1() {
        return this.progress;
    }

    private long component2() {
        return this.downloadedBytes;
    }

    /*
     * WARNING - void declaration
     */
    private static PersistedDownloadProgress copy(double progress, long downloadedBytes) {
        void var2_1;
        double d;
        return new PersistedDownloadProgress(d, (long)var2_1);
    }

    private static /* synthetic */ PersistedDownloadProgress copy$default$4699632(PersistedDownloadProgress persistedDownloadProgress, double d, long l, int n) {
        if ((n & 1) != 0) {
            d = persistedDownloadProgress.progress;
        }
        if ((n & 2) != 0) {
            l = persistedDownloadProgress.downloadedBytes;
        }
        long l2 = l;
        double d2 = d;
        return new PersistedDownloadProgress(d2, l2);
    }

    public final String toString() {
        return "PersistedDownloadProgress(progress=" + this.progress + ", downloadedBytes=" + this.downloadedBytes + ")";
    }

    public final int hashCode() {
        int n = Double.hashCode(this.progress);
        n = n * 31 + Long.hashCode(this.downloadedBytes);
        return n;
    }

    public final boolean equals(Object other) {
        PersistedDownloadProgress persistedDownloadProgress;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistedDownloadProgress)) {
            return false;
        }
        persistedDownloadProgress = persistedDownloadProgress;
        if (Double.compare(this.progress, persistedDownloadProgress.progress) != 0) {
            return false;
        }
        return this.downloadedBytes == persistedDownloadProgress.downloadedBytes;
    }
}

