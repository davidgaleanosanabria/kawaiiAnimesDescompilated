package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: DesktopPlaybackFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "", "deltaMs", "", "issuedAtNanos", "<init>", "(JJ)V", "getDeltaMs", "()J", "getIssuedAtNanos", "next", "now", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class DesktopSeekFeedback {
    private final long deltaMs;
    private final long issuedAtNanos;

    @JvmField
    public static final int $stable = 0;

    private long component1() {
        return this.deltaMs;
    }

    private long component2() {
        return this.issuedAtNanos;
    }

    private static DesktopSeekFeedback copy(long deltaMs, long issuedAtNanos) {
        return new DesktopSeekFeedback(deltaMs, issuedAtNanos);
    }

    public final String toString() {
        long j = this.deltaMs;
        long j2 = this.issuedAtNanos;
        return "DesktopSeekFeedback(deltaMs=" + j + ", issuedAtNanos=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.deltaMs) * 31) + Long.hashCode(this.issuedAtNanos);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopSeekFeedback)) {
            return false;
        }
        DesktopSeekFeedback desktopSeekFeedback = (DesktopSeekFeedback) other;
        return this.deltaMs == desktopSeekFeedback.deltaMs && this.issuedAtNanos == desktopSeekFeedback.issuedAtNanos;
    }

    public DesktopSeekFeedback(long deltaMs, long issuedAtNanos) {
        this.deltaMs = deltaMs;
        this.issuedAtNanos = issuedAtNanos;
    }

    public final long getDeltaMs() {
        return this.deltaMs;
    }

    private long getIssuedAtNanos() {
        return this.issuedAtNanos;
    }

    public final DesktopSeekFeedback next(long deltaMs, long now) {
        boolean combine = ((this.deltaMs > 0L ? 1 : (this.deltaMs == 0L ? 0 : -1)) > 0) == ((deltaMs > 0L ? 1 : (deltaMs == 0L ? 0 : -1)) > 0) && now - this.issuedAtNanos < 750000000;
        return new DesktopSeekFeedback(combine ? this.deltaMs + deltaMs : deltaMs, now);
    }

    private static /* synthetic */ DesktopSeekFeedback copy$default$306d841c(DesktopSeekFeedback desktopSeekFeedback, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = desktopSeekFeedback.deltaMs;
        }
        if ((i & 2) != 0) {
            j2 = desktopSeekFeedback.issuedAtNanos;
        }
        return new DesktopSeekFeedback(j, j2);
    }
}
