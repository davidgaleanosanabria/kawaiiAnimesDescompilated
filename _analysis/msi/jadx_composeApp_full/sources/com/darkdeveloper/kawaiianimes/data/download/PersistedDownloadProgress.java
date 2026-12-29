package com.darkdeveloper.kawaiianimes.data.download;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DownloadProgressPolicy.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/download/PersistedDownloadProgress.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/download/PersistedDownloadProgress;", "", "progress", "", "downloadedBytes", "", "<init>", "(DJ)V", "getProgress", "()D", "getDownloadedBytes", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PersistedDownloadProgress {
    private final double progress;
    private final long downloadedBytes;

    @JvmField
    private static int $stable;

    private double component1() {
        return this.progress;
    }

    private long component2() {
        return this.downloadedBytes;
    }

    private static PersistedDownloadProgress copy(double progress, long downloadedBytes) {
        return new PersistedDownloadProgress(progress, downloadedBytes);
    }

    public final String toString() {
        double d = this.progress;
        long j = this.downloadedBytes;
        return "PersistedDownloadProgress(progress=" + d + ", downloadedBytes=" + d + ")";
    }

    public final int hashCode() {
        return (Double.hashCode(this.progress) * 31) + Long.hashCode(this.downloadedBytes);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersistedDownloadProgress)) {
            return false;
        }
        PersistedDownloadProgress persistedDownloadProgress = (PersistedDownloadProgress) other;
        return Double.compare(this.progress, persistedDownloadProgress.progress) == 0 && this.downloadedBytes == persistedDownloadProgress.downloadedBytes;
    }

    public PersistedDownloadProgress(double progress, long downloadedBytes) {
        this.progress = progress;
        this.downloadedBytes = downloadedBytes;
    }

    private double getProgress() {
        return this.progress;
    }

    private long getDownloadedBytes() {
        return this.downloadedBytes;
    }

    private static /* synthetic */ PersistedDownloadProgress copy$default$4699632(PersistedDownloadProgress persistedDownloadProgress, double d, long j, int i) {
        if ((i & 1) != 0) {
            d = persistedDownloadProgress.progress;
        }
        if ((i & 2) != 0) {
            j = persistedDownloadProgress.downloadedBytes;
        }
        return new PersistedDownloadProgress(d, j);
    }
}
