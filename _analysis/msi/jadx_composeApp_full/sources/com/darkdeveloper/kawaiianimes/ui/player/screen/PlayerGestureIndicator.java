package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PlayerVerticalGestureControls.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013HÖ\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bÊ\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0016"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "", "gesture", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "value", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;F)V", "getGesture", "()Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "getValue", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class PlayerGestureIndicator {
    private final PlayerVerticalGesture gesture;
    private final float value;

    @JvmField
    private static int $stable;

    private PlayerVerticalGesture component1() {
        return this.gesture;
    }

    private float component2() {
        return this.value;
    }

    private static PlayerGestureIndicator copy(PlayerVerticalGesture gesture, float value) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        return new PlayerGestureIndicator(gesture, value);
    }

    public final String toString() {
        return "PlayerGestureIndicator(gesture=" + this.gesture + ", value=" + this.value + ")";
    }

    public final int hashCode() {
        return (this.gesture.hashCode() * 31) + Float.hashCode(this.value);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerGestureIndicator)) {
            return false;
        }
        PlayerGestureIndicator playerGestureIndicator = (PlayerGestureIndicator) other;
        return this.gesture == playerGestureIndicator.gesture && Float.compare(this.value, playerGestureIndicator.value) == 0;
    }

    private PlayerGestureIndicator(PlayerVerticalGesture gesture, float value) {
        Intrinsics.checkNotNullParameter(gesture, "gesture");
        this.gesture = gesture;
        this.value = value;
    }

    public final PlayerVerticalGesture getGesture() {
        return this.gesture;
    }

    public final float getValue() {
        return this.value;
    }

    private static /* synthetic */ PlayerGestureIndicator copy$default$346f4cce(PlayerGestureIndicator playerGestureIndicator, PlayerVerticalGesture playerVerticalGesture, float f, int i) {
        if ((i & 1) != 0) {
            playerVerticalGesture = playerGestureIndicator.gesture;
        }
        if ((i & 2) != 0) {
            f = playerGestureIndicator.value;
        }
        PlayerVerticalGesture playerVerticalGesture2 = playerVerticalGesture;
        Intrinsics.checkNotNullParameter(playerVerticalGesture2, "gesture");
        return new PlayerGestureIndicator(playerVerticalGesture2, f);
    }
}
