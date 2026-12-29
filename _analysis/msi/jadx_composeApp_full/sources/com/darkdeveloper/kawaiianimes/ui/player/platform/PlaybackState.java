package com.darkdeveloper.kawaiianimes.ui.player.platform;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlatformPlayer.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J[\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\f\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u001f\u001a\u00020\u00032\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004J\n\u0010#\u001a\u00020$HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\t\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000fÊ\u0001\f\b&\u0012\b\b'\u0012\u0004\b\u0003\u0010\u0002¨\u0006%"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackState;", "", "isPlaying", "", "isBuffering", "isEnded", "positionMs", "", "durationMs", "bufferedPositionMs", "error", "Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "isWaitingForMedia", "<init>", "(ZZZJJJLcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;Z)V", "()Z", "getPositionMs", "()J", "getDurationMs", "getBufferedPositionMs", "getError", "()Lcom/darkdeveloper/kawaiianimes/ui/player/platform/PlaybackError;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlaybackState {
    private final boolean isPlaying;
    private final boolean isBuffering;
    private final boolean isEnded;
    private final long positionMs;
    private final long durationMs;
    private final long bufferedPositionMs;
    private final PlaybackError error;
    private final boolean isWaitingForMedia;

    @JvmField
    public static final int $stable = 0;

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

    private static PlaybackState copy(boolean isPlaying, boolean isBuffering, boolean isEnded, long positionMs, long durationMs, long bufferedPositionMs, PlaybackError error, boolean isWaitingForMedia) {
        return new PlaybackState(isPlaying, isBuffering, isEnded, positionMs, durationMs, bufferedPositionMs, error, isWaitingForMedia);
    }

    public final String toString() {
        boolean z = this.isPlaying;
        boolean z2 = this.isBuffering;
        boolean z3 = this.isEnded;
        long j = this.positionMs;
        long j2 = this.durationMs;
        long j3 = this.bufferedPositionMs;
        PlaybackError playbackError = this.error;
        boolean z4 = this.isWaitingForMedia;
        return "PlaybackState(isPlaying=" + z + ", isBuffering=" + z2 + ", isEnded=" + z3 + ", positionMs=" + j + ", durationMs=" + z + ", bufferedPositionMs=" + j2 + ", error=" + z + ", isWaitingForMedia=" + j3 + ")";
    }

    public final int hashCode() {
        return (((((((((((((Boolean.hashCode(this.isPlaying) * 31) + Boolean.hashCode(this.isBuffering)) * 31) + Boolean.hashCode(this.isEnded)) * 31) + Long.hashCode(this.positionMs)) * 31) + Long.hashCode(this.durationMs)) * 31) + Long.hashCode(this.bufferedPositionMs)) * 31) + (this.error == null ? 0 : this.error.hashCode())) * 31) + Boolean.hashCode(this.isWaitingForMedia);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlaybackState)) {
            return false;
        }
        PlaybackState playbackState = (PlaybackState) other;
        return this.isPlaying == playbackState.isPlaying && this.isBuffering == playbackState.isBuffering && this.isEnded == playbackState.isEnded && this.positionMs == playbackState.positionMs && this.durationMs == playbackState.durationMs && this.bufferedPositionMs == playbackState.bufferedPositionMs && Intrinsics.areEqual(this.error, playbackState.error) && this.isWaitingForMedia == playbackState.isWaitingForMedia;
    }

    public PlaybackState() {
        this(false, false, false, 0L, 0L, 0L, null, false, 255);
    }

    private PlaybackState(boolean isPlaying, boolean isBuffering, boolean isEnded, long positionMs, long durationMs, long bufferedPositionMs, PlaybackError error, boolean isWaitingForMedia) {
        this.isPlaying = isPlaying;
        this.isBuffering = isBuffering;
        this.isEnded = isEnded;
        this.positionMs = positionMs;
        this.durationMs = durationMs;
        this.bufferedPositionMs = bufferedPositionMs;
        this.error = error;
        this.isWaitingForMedia = isWaitingForMedia;
    }

    public /* synthetic */ PlaybackState(boolean z, boolean z2, boolean z3, long j, long j2, long j3, PlaybackError playbackError, boolean z4, int i) {
        this(false, (i & 2) != 0 ? false : z2, false, (i & 8) != 0 ? 0L : j, (i & 16) != 0 ? 0L : j2, (i & 32) != 0 ? 0L : j3, (i & 64) != 0 ? null : playbackError, false);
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

    public static /* synthetic */ PlaybackState copy$default$5b8a5aa(PlaybackState playbackState, boolean z, boolean z2, boolean z3, long j, long j2, long j3, PlaybackError playbackError, boolean z4, int i) {
        if ((i & 1) != 0) {
            z = playbackState.isPlaying;
        }
        if ((i & 2) != 0) {
            z2 = playbackState.isBuffering;
        }
        if ((i & 4) != 0) {
            z3 = playbackState.isEnded;
        }
        if ((i & 8) != 0) {
            j = playbackState.positionMs;
        }
        if ((i & 16) != 0) {
            j2 = playbackState.durationMs;
        }
        if ((i & 32) != 0) {
            j3 = playbackState.bufferedPositionMs;
        }
        if ((i & 64) != 0) {
            playbackError = playbackState.error;
        }
        if ((i & 128) != 0) {
            z4 = playbackState.isWaitingForMedia;
        }
        return new PlaybackState(z, z2, z3, j, j2, j3, playbackError, z4);
    }
}
