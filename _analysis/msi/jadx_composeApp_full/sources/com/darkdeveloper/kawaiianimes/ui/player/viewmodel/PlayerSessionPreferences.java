package com.darkdeveloper.kawaiianimes.ui.player.viewmodel;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerSessionPreferences.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerSessionPreferences.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005J\u000e\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\nJ\u0006\u0010\u0013\u001a\u00020\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u001e\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001e\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\n@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rÊ\u0001\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0014"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/PlayerSessionPreferences;", "", "<init>", "()V", "DEFAULT_PLAYBACK_SPEED", "", "value", "playbackSpeed", "getPlaybackSpeed", "()F", "Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "videoScaleMode", "getVideoScaleMode", "()Lcom/darkdeveloper/kawaiianimes/ui/player/viewmodel/VideoScaleMode;", "retainPlaybackSpeed", "", "speed", "retainVideoScaleMode", "mode", "reset", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final class PlayerSessionPreferences {
    private static float DEFAULT_PLAYBACK_SPEED = 1.0f;

    @JvmField
    private static int $stable;
    public static final PlayerSessionPreferences INSTANCE = new PlayerSessionPreferences();
    private static float playbackSpeed = 1.0f;
    private static VideoScaleMode videoScaleMode = VideoScaleMode.FIT;

    private PlayerSessionPreferences() {
    }

    public static float getPlaybackSpeed() {
        return playbackSpeed;
    }

    public static VideoScaleMode getVideoScaleMode() {
        return videoScaleMode;
    }

    public static void retainPlaybackSpeed(float speed) {
        if (!(Math.abs(speed) <= Float.MAX_VALUE) || speed <= 0.0f) {
            return;
        }
        playbackSpeed = speed;
    }

    public static void retainVideoScaleMode(VideoScaleMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        videoScaleMode = mode;
    }

    public static void reset() {
        playbackSpeed = 1.0f;
        videoScaleMode = VideoScaleMode.FIT;
    }
}
