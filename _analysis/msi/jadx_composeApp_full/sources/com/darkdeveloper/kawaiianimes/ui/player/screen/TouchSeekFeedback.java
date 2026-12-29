package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: TouchSeekFeedback.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011HÖ\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "", "deltaMs", "", "targetMs", "<init>", "(JJ)V", "getDeltaMs", "()J", "getTargetMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class TouchSeekFeedback {
    private final long deltaMs;
    private final long targetMs;

    @JvmField
    private static int $stable;

    private long component1() {
        return this.deltaMs;
    }

    private long component2() {
        return this.targetMs;
    }

    private static TouchSeekFeedback copy(long deltaMs, long targetMs) {
        return new TouchSeekFeedback(deltaMs, targetMs);
    }

    public final String toString() {
        long j = this.deltaMs;
        long j2 = this.targetMs;
        return "TouchSeekFeedback(deltaMs=" + j + ", targetMs=" + j + ")";
    }

    public final int hashCode() {
        return (Long.hashCode(this.deltaMs) * 31) + Long.hashCode(this.targetMs);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TouchSeekFeedback)) {
            return false;
        }
        TouchSeekFeedback touchSeekFeedback = (TouchSeekFeedback) other;
        return this.deltaMs == touchSeekFeedback.deltaMs && this.targetMs == touchSeekFeedback.targetMs;
    }

    public TouchSeekFeedback(long deltaMs, long targetMs) {
        this.deltaMs = deltaMs;
        this.targetMs = targetMs;
    }

    public final long getDeltaMs() {
        return this.deltaMs;
    }

    public final long getTargetMs() {
        return this.targetMs;
    }

    private static /* synthetic */ TouchSeekFeedback copy$default$13233bc4(TouchSeekFeedback touchSeekFeedback, long j, long j2, int i) {
        if ((i & 1) != 0) {
            j = touchSeekFeedback.deltaMs;
        }
        if ((i & 2) != 0) {
            j2 = touchSeekFeedback.targetMs;
        }
        return new TouchSeekFeedback(j, j2);
    }
}
