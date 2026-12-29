package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DesktopCastManager.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/data/cast/CastTiming.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fÊ\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002¨\u0006 "}, d2 = {"Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;", "", "discoveryWindowMs", "", "loadTimeoutMs", "pollIntervalMs", "seekPollIntervalMs", "volumeSyncIntervalMs", "volumeWriteSettleMs", "<init>", "(JJJJJJ)V", "getDiscoveryWindowMs", "()J", "getLoadTimeoutMs", "getPollIntervalMs", "getSeekPollIntervalMs", "getVolumeSyncIntervalMs", "getVolumeWriteSettleMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class CastTiming {
    private final long discoveryWindowMs;
    private final long loadTimeoutMs;
    private final long pollIntervalMs;
    private final long seekPollIntervalMs;
    private final long volumeSyncIntervalMs;
    private final long volumeWriteSettleMs;

    @JvmField
    private static int $stable;

    private long component1() {
        return this.discoveryWindowMs;
    }

    private long component2() {
        return this.loadTimeoutMs;
    }

    private long component3() {
        return this.pollIntervalMs;
    }

    private long component4() {
        return this.seekPollIntervalMs;
    }

    private long component5() {
        return this.volumeSyncIntervalMs;
    }

    private long component6() {
        return this.volumeWriteSettleMs;
    }

    private static CastTiming copy(long discoveryWindowMs, long loadTimeoutMs, long pollIntervalMs, long seekPollIntervalMs, long volumeSyncIntervalMs, long volumeWriteSettleMs) {
        return new CastTiming(discoveryWindowMs, loadTimeoutMs, pollIntervalMs, seekPollIntervalMs, volumeSyncIntervalMs, volumeWriteSettleMs);
    }

    public final String toString() {
        long j = this.discoveryWindowMs;
        long j2 = this.loadTimeoutMs;
        long j3 = this.pollIntervalMs;
        long j4 = this.seekPollIntervalMs;
        long j5 = this.volumeSyncIntervalMs;
        long j6 = this.volumeWriteSettleMs;
        return "CastTiming(discoveryWindowMs=" + j + ", loadTimeoutMs=" + j + ", pollIntervalMs=" + j2 + ", seekPollIntervalMs=" + j + ", volumeSyncIntervalMs=" + j3 + ", volumeWriteSettleMs=" + j + ")";
    }

    public final int hashCode() {
        return (((((((((Long.hashCode(this.discoveryWindowMs) * 31) + Long.hashCode(this.loadTimeoutMs)) * 31) + Long.hashCode(this.pollIntervalMs)) * 31) + Long.hashCode(this.seekPollIntervalMs)) * 31) + Long.hashCode(this.volumeSyncIntervalMs)) * 31) + Long.hashCode(this.volumeWriteSettleMs);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastTiming)) {
            return false;
        }
        CastTiming castTiming = (CastTiming) other;
        return this.discoveryWindowMs == castTiming.discoveryWindowMs && this.loadTimeoutMs == castTiming.loadTimeoutMs && this.pollIntervalMs == castTiming.pollIntervalMs && this.seekPollIntervalMs == castTiming.seekPollIntervalMs && this.volumeSyncIntervalMs == castTiming.volumeSyncIntervalMs && this.volumeWriteSettleMs == castTiming.volumeWriteSettleMs;
    }

    public CastTiming() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 63);
    }

    private CastTiming(long discoveryWindowMs, long loadTimeoutMs, long pollIntervalMs, long seekPollIntervalMs, long volumeSyncIntervalMs, long volumeWriteSettleMs) {
        this.discoveryWindowMs = discoveryWindowMs;
        this.loadTimeoutMs = loadTimeoutMs;
        this.pollIntervalMs = pollIntervalMs;
        this.seekPollIntervalMs = seekPollIntervalMs;
        this.volumeSyncIntervalMs = volumeSyncIntervalMs;
        this.volumeWriteSettleMs = volumeWriteSettleMs;
    }

    public /* synthetic */ CastTiming(long j, long j2, long j3, long j4, long j5, long j6, int i) {
        this(30000L, 30000L, 1000L, 400L, 2000L, 1500L);
    }

    public final long getDiscoveryWindowMs() {
        return this.discoveryWindowMs;
    }

    public final long getLoadTimeoutMs() {
        return this.loadTimeoutMs;
    }

    public final long getPollIntervalMs() {
        return this.pollIntervalMs;
    }

    public final long getSeekPollIntervalMs() {
        return this.seekPollIntervalMs;
    }

    public final long getVolumeSyncIntervalMs() {
        return this.volumeSyncIntervalMs;
    }

    public final long getVolumeWriteSettleMs() {
        return this.volumeWriteSettleMs;
    }

    private static /* synthetic */ CastTiming copy$default$2b1e15bc(CastTiming castTiming, long j, long j2, long j3, long j4, long j5, long j6, int i) {
        if ((i & 1) != 0) {
            j = castTiming.discoveryWindowMs;
        }
        if ((i & 2) != 0) {
            j2 = castTiming.loadTimeoutMs;
        }
        if ((i & 4) != 0) {
            j3 = castTiming.pollIntervalMs;
        }
        if ((i & 8) != 0) {
            j4 = castTiming.seekPollIntervalMs;
        }
        if ((i & 16) != 0) {
            j5 = castTiming.volumeSyncIntervalMs;
        }
        if ((i & 32) != 0) {
            j6 = castTiming.volumeWriteSettleMs;
        }
        return new CastTiming(j, j2, j3, j4, j5, j6);
    }
}
