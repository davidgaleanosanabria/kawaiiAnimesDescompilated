/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.platform.PlaybackError;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u00a2\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0007H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010!\u001a\u00020\"H\u00d6\u0081\u0004J\n\u0010#\u001a\u00020$H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000f\u00ca\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006%"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "", "isPlaying", "", "isBuffering", "isEnded", "positionMs", "", "durationMs", "bufferedPositionMs", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "isWaitingForMedia", "<init>", "(ZZZJJJLcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;Z)V", "()Z", "getPositionMs", "()J", "getDurationMs", "getBufferedPositionMs", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlaybackState {
    private final boolean isPlaying;
    private final boolean isBuffering;
    private final boolean isEnded;
    private final long positionMs;
    private final long durationMs;
    private final long bufferedPositionMs;
    private final PlaybackError error;
    private final boolean isWaitingForMedia;
    @JvmField
    public static final int $stable;

    /*
     * WARNING - void declaration
     */
    private PlaybackState(boolean isPlaying, boolean isBuffering, boolean isEnded, long positionMs, long durationMs, long bufferedPositionMs, PlaybackError error, boolean isWaitingForMedia) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.isPlaying = var1_1;
        this.isBuffering = var2_2;
        this.isEnded = var3_3;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.bufferedPositionMs = bufferedPositionMs;
        this.error = error;
        this.isWaitingForMedia = isWaitingForMedia;
    }

    public /* synthetic */ PlaybackState(boolean bl, boolean bl2, boolean bl3, long l, long l2, long l3, PlaybackError playbackError, boolean bl4, int n) {
        if ((n & 2) != 0) {
            bl2 = false;
        }
        if ((n & 8) != 0) {
            l = 0L;
        }
        if ((n & 0x10) != 0) {
            l2 = 0L;
        }
        if ((n & 0x20) != 0) {
            l3 = 0L;
        }
        if ((n & 0x40) != 0) {
            playbackError = null;
        }
        this(false, bl2, false, l, l2, l3, playbackError, false);
    }

    public final boolean isPlaying() {
        return this.isPlaying;
    }

    public final boolean isBuffering() {
        return this.isBuffering;
    }

    public final boolean isEnded() {
        return this.isEnded;
    }

    public final long getPositionMs() {
        return this.positionMs;
    }

    public final long getDurationMs() {
        return this.durationMs;
    }

    public final long getBufferedPositionMs() {
        return this.bufferedPositionMs;
    }

    public final PlaybackError getError() {
        return this.error;
    }

    public final boolean isWaitingForMedia() {
        return this.isWaitingForMedia;
    }

    private boolean component1() {
        return this.isPlaying;
    }

    private boolean component2() {
        return this.isBuffering;
    }

    private boolean component3() {
        return this.isEnded;
    }

    private long component4() {
        return this.positionMs;
    }

    private long component5() {
        return this.durationMs;
    }

    private long component6() {
        return this.bufferedPositionMs;
    }

    private PlaybackError component7() {
        return this.error;
    }

    private boolean component8() {
        return this.isWaitingForMedia;
    }

    /*
     * WARNING - void declaration
     */
    private static PlaybackState copy(boolean isPlaying, boolean isBuffering, boolean isEnded, long positionMs, long durationMs, long bufferedPositionMs, PlaybackError error, boolean isWaitingForMedia) {
        void var3_3;
        void var2_2;
        void var1_1;
        boolean bl;
        return new PlaybackState(bl, (boolean)var1_1, (boolean)var2_2, (long)var3_3, durationMs, bufferedPositionMs, error, isWaitingForMedia);
    }

    public static /* synthetic */ PlaybackState copy$default$5b8a5aa(PlaybackState playbackState, boolean bl, boolean bl2, boolean bl3, long l, long l2, long l3, PlaybackError playbackError, boolean bl4, int n) {
        if ((n & 1) != 0) {
            bl = playbackState.isPlaying;
        }
        if ((n & 2) != 0) {
            bl2 = playbackState.isBuffering;
        }
        if ((n & 4) != 0) {
            bl3 = playbackState.isEnded;
        }
        if ((n & 8) != 0) {
            l = playbackState.positionMs;
        }
        if ((n & 0x10) != 0) {
            l2 = playbackState.durationMs;
        }
        if ((n & 0x20) != 0) {
            l3 = playbackState.bufferedPositionMs;
        }
        if ((n & 0x40) != 0) {
            playbackError = playbackState.error;
        }
        if ((n & 0x80) != 0) {
            bl4 = playbackState.isWaitingForMedia;
        }
        boolean bl5 = bl;
        boolean bl6 = bl2;
        boolean bl7 = bl4;
        PlaybackError playbackError2 = playbackError;
        long l4 = l3;
        long l5 = l2;
        long l6 = l;
        bl2 = bl3;
        bl = bl6;
        boolean bl8 = bl5;
        return new PlaybackState(bl8, bl, bl2, l6, l5, l4, playbackError2, bl7);
    }

    public final String toString() {
        return "PlaybackState(isPlaying=" + this.isPlaying + ", isBuffering=" + this.isBuffering + ", isEnded=" + this.isEnded + ", positionMs=" + this.positionMs + ", durationMs=" + this.durationMs + ", bufferedPositionMs=" + this.bufferedPositionMs + ", error=" + this.error + ", isWaitingForMedia=" + this.isWaitingForMedia + ")";
    }

    public final int hashCode() {
        int n = Boolean.hashCode(this.isPlaying);
        n = n * 31 + Boolean.hashCode(this.isBuffering);
        n = n * 31 + Boolean.hashCode(this.isEnded);
        n = n * 31 + Long.hashCode(this.positionMs);
        n = n * 31 + Long.hashCode(this.durationMs);
        n = n * 31 + Long.hashCode(this.bufferedPositionMs);
        n = n * 31 + (this.error == null ? 0 : this.error.hashCode());
        n = n * 31 + Boolean.hashCode(this.isWaitingForMedia);
        return n;
    }

    public final boolean equals(Object other) {
        PlaybackState playbackState;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackState)) {
            return false;
        }
        playbackState = playbackState;
        if (this.isPlaying != playbackState.isPlaying) {
            return false;
        }
        if (this.isBuffering != playbackState.isBuffering) {
            return false;
        }
        if (this.isEnded != playbackState.isEnded) {
            return false;
        }
        if (this.positionMs != playbackState.positionMs) {
            return false;
        }
        if (this.durationMs != playbackState.durationMs) {
            return false;
        }
        if (this.bufferedPositionMs != playbackState.bufferedPositionMs) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.error, (Object)playbackState.error)) {
            return false;
        }
        return this.isWaitingForMedia == playbackState.isWaitingForMedia;
    }

    public PlaybackState() {
        this(false, false, false, 0L, 0L, 0L, null, false, 255);
    }
}

