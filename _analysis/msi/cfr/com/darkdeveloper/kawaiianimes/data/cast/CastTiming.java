/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.data.cast;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u001c\u001a\u00020\u001dH\u00d6\u0081\u0004J\n\u0010\u001e\u001a\u00020\u001fH\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00ca\u0001\f\b!\u0012\b\b\"\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006 "}, d2={"Lcom/darkdeveloper/kawaiianimes/data/cast/CastTiming;", "", "discoveryWindowMs", "", "loadTimeoutMs", "pollIntervalMs", "seekPollIntervalMs", "volumeSyncIntervalMs", "volumeWriteSettleMs", "<init>", "(JJJJJJ)V", "getDiscoveryWindowMs", "()J", "getLoadTimeoutMs", "getPollIntervalMs", "getSeekPollIntervalMs", "getVolumeSyncIntervalMs", "getVolumeWriteSettleMs", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class CastTiming {
    private final long discoveryWindowMs;
    private final long loadTimeoutMs;
    private final long pollIntervalMs;
    private final long seekPollIntervalMs;
    private final long volumeSyncIntervalMs;
    private final long volumeWriteSettleMs;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private CastTiming(long discoveryWindowMs, long loadTimeoutMs, long pollIntervalMs, long seekPollIntervalMs, long volumeSyncIntervalMs, long volumeWriteSettleMs) {
        void var3_2;
        void var1_1;
        this.discoveryWindowMs = var1_1;
        this.loadTimeoutMs = var3_2;
        this.pollIntervalMs = pollIntervalMs;
        this.seekPollIntervalMs = seekPollIntervalMs;
        this.volumeSyncIntervalMs = volumeSyncIntervalMs;
        this.volumeWriteSettleMs = volumeWriteSettleMs;
    }

    public /* synthetic */ CastTiming(long l, long l2, long l3, long l4, long l5, long l6, int n) {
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

    /*
     * WARNING - void declaration
     */
    private static CastTiming copy(long discoveryWindowMs, long loadTimeoutMs, long pollIntervalMs, long seekPollIntervalMs, long volumeSyncIntervalMs, long volumeWriteSettleMs) {
        void var2_2;
        long l;
        return new CastTiming(l, (long)var2_2, pollIntervalMs, seekPollIntervalMs, volumeSyncIntervalMs, volumeWriteSettleMs);
    }

    private static /* synthetic */ CastTiming copy$default$2b1e15bc(CastTiming castTiming, long l, long l2, long l3, long l4, long l5, long l6, int n) {
        if ((n & 1) != 0) {
            l = castTiming.discoveryWindowMs;
        }
        if ((n & 2) != 0) {
            l2 = castTiming.loadTimeoutMs;
        }
        if ((n & 4) != 0) {
            l3 = castTiming.pollIntervalMs;
        }
        if ((n & 8) != 0) {
            l4 = castTiming.seekPollIntervalMs;
        }
        if ((n & 0x10) != 0) {
            l5 = castTiming.volumeSyncIntervalMs;
        }
        if ((n & 0x20) != 0) {
            l6 = castTiming.volumeWriteSettleMs;
        }
        long l7 = l6;
        long l8 = l5;
        long l9 = l4;
        long l10 = l3;
        long l11 = l2;
        long l12 = l;
        return new CastTiming(l12, l11, l10, l9, l8, l7);
    }

    public final String toString() {
        return "CastTiming(discoveryWindowMs=" + this.discoveryWindowMs + ", loadTimeoutMs=" + this.loadTimeoutMs + ", pollIntervalMs=" + this.pollIntervalMs + ", seekPollIntervalMs=" + this.seekPollIntervalMs + ", volumeSyncIntervalMs=" + this.volumeSyncIntervalMs + ", volumeWriteSettleMs=" + this.volumeWriteSettleMs + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.discoveryWindowMs);
        n = n * 31 + Long.hashCode(this.loadTimeoutMs);
        n = n * 31 + Long.hashCode(this.pollIntervalMs);
        n = n * 31 + Long.hashCode(this.seekPollIntervalMs);
        n = n * 31 + Long.hashCode(this.volumeSyncIntervalMs);
        n = n * 31 + Long.hashCode(this.volumeWriteSettleMs);
        return n;
    }

    public final boolean equals(Object other) {
        CastTiming castTiming;
        if (this == other) {
            return true;
        }
        if (!(other instanceof CastTiming)) {
            return false;
        }
        castTiming = castTiming;
        if (this.discoveryWindowMs != castTiming.discoveryWindowMs) {
            return false;
        }
        if (this.loadTimeoutMs != castTiming.loadTimeoutMs) {
            return false;
        }
        if (this.pollIntervalMs != castTiming.pollIntervalMs) {
            return false;
        }
        if (this.seekPollIntervalMs != castTiming.seekPollIntervalMs) {
            return false;
        }
        if (this.volumeSyncIntervalMs != castTiming.volumeSyncIntervalMs) {
            return false;
        }
        return this.volumeWriteSettleMs == castTiming.volumeWriteSettleMs;
    }

    public CastTiming() {
        this(0L, 0L, 0L, 0L, 0L, 0L, 63);
    }
}

