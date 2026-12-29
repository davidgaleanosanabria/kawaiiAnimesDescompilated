/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0010\u001a\u00020\u0011H\u00d6\u0081\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0014"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/TouchSeekFeedback;", "", "deltaMs", "", "targetMs", "<init>", "(JJ)V", "getDeltaMs", "()J", "getTargetMs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class TouchSeekFeedback {
    private final long deltaMs;
    private final long targetMs;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public TouchSeekFeedback(long deltaMs, long targetMs) {
        void var3_2;
        void var1_1;
        this.deltaMs = var1_1;
        this.targetMs = var3_2;
    }

    public final long getDeltaMs() {
        return this.deltaMs;
    }

    public final long getTargetMs() {
        return this.targetMs;
    }

    private long component1() {
        return this.deltaMs;
    }

    private long component2() {
        return this.targetMs;
    }

    /*
     * WARNING - void declaration
     */
    private static TouchSeekFeedback copy(long deltaMs, long targetMs) {
        void var2_1;
        long l;
        return new TouchSeekFeedback(l, (long)var2_1);
    }

    private static /* synthetic */ TouchSeekFeedback copy$default$13233bc4(TouchSeekFeedback touchSeekFeedback, long l, long l2, int n) {
        if ((n & 1) != 0) {
            l = touchSeekFeedback.deltaMs;
        }
        if ((n & 2) != 0) {
            l2 = touchSeekFeedback.targetMs;
        }
        long l3 = l2;
        long l4 = l;
        return new TouchSeekFeedback(l4, l3);
    }

    public final String toString() {
        return "TouchSeekFeedback(deltaMs=" + this.deltaMs + ", targetMs=" + this.targetMs + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.deltaMs);
        n = n * 31 + Long.hashCode(this.targetMs);
        return n;
    }

    public final boolean equals(Object other) {
        TouchSeekFeedback touchSeekFeedback;
        if (this == other) {
            return true;
        }
        if (!(other instanceof TouchSeekFeedback)) {
            return false;
        }
        touchSeekFeedback = touchSeekFeedback;
        if (this.deltaMs != touchSeekFeedback.deltaMs) {
            return false;
        }
        return this.targetMs == touchSeekFeedback.targetMs;
    }
}

