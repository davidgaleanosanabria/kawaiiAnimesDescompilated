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

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0005\u0010\u0006J\u0016\u0010\n\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/DesktopSeekFeedback;", "", "deltaMs", "", "issuedAtNanos", "<init>", "(JJ)V", "getDeltaMs", "()J", "getIssuedAtNanos", "next", "now", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class DesktopSeekFeedback {
    private final long deltaMs;
    private final long issuedAtNanos;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    public DesktopSeekFeedback(long deltaMs, long issuedAtNanos) {
        void var3_2;
        void var1_1;
        this.deltaMs = var1_1;
        this.issuedAtNanos = var3_2;
    }

    public final long getDeltaMs() {
        return this.deltaMs;
    }

    private long getIssuedAtNanos() {
        return this.issuedAtNanos;
    }

    /*
     * WARNING - void declaration
     */
    public final DesktopSeekFeedback next(long deltaMs, long now) {
        void var3_2;
        void var1_1;
        boolean combine2 = this.deltaMs > 0L == deltaMs > 0L && now - this.issuedAtNanos < 750000000L;
        return new DesktopSeekFeedback(combine2 ? this.deltaMs + deltaMs : var1_1, (long)var3_2);
    }

    private long component1() {
        return this.deltaMs;
    }

    private long component2() {
        return this.issuedAtNanos;
    }

    /*
     * WARNING - void declaration
     */
    private static DesktopSeekFeedback copy(long deltaMs, long issuedAtNanos) {
        void var2_1;
        long l;
        return new DesktopSeekFeedback(l, (long)var2_1);
    }

    private static /* synthetic */ DesktopSeekFeedback copy$default$306d841c(DesktopSeekFeedback desktopSeekFeedback, long l, long l2, int n) {
        if ((n & 1) != 0) {
            l = desktopSeekFeedback.deltaMs;
        }
        if ((n & 2) != 0) {
            l2 = desktopSeekFeedback.issuedAtNanos;
        }
        long l3 = l2;
        long l4 = l;
        return new DesktopSeekFeedback(l4, l3);
    }

    public final String toString() {
        return "DesktopSeekFeedback(deltaMs=" + this.deltaMs + ", issuedAtNanos=" + this.issuedAtNanos + ")";
    }

    public final int hashCode() {
        int n = Long.hashCode(this.deltaMs);
        n = n * 31 + Long.hashCode(this.issuedAtNanos);
        return n;
    }

    public final boolean equals(Object other) {
        DesktopSeekFeedback desktopSeekFeedback;
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesktopSeekFeedback)) {
            return false;
        }
        desktopSeekFeedback = desktopSeekFeedback;
        if (this.deltaMs != desktopSeekFeedback.deltaMs) {
            return false;
        }
        return this.issuedAtNanos == desktopSeekFeedback.issuedAtNanos;
    }
}

