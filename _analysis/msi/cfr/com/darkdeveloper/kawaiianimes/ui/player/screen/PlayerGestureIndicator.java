/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 *  kotlin.jvm.internal.Intrinsics
 */
package com.darkdeveloper.kawaiianimes.ui.player.screen;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.player.screen.PlayerVerticalGesture;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0014\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0012\u001a\u00020\u0013H\u00d6\u0081\u0004J\n\u0010\u0014\u001a\u00020\u0015H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00ca\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0016"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerGestureIndicator;", "", "gesture", "Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "value", "", "<init>", "(Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;F)V", "getGesture", "()Lcom/darkdeveloper/kawaiianimes/ui/player/screen/PlayerVerticalGesture;", "getValue", "()F", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class PlayerGestureIndicator {
    private final PlayerVerticalGesture gesture;
    private final float value;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    private PlayerGestureIndicator(PlayerVerticalGesture gesture, float value) {
        void var2_2;
        void var1_1;
        Intrinsics.checkNotNullParameter((Object)((Object)gesture), (String)"gesture");
        this.gesture = var1_1;
        this.value = var2_2;
    }

    public final PlayerVerticalGesture getGesture() {
        return this.gesture;
    }

    public final float getValue() {
        return this.value;
    }

    private PlayerVerticalGesture component1() {
        return this.gesture;
    }

    private float component2() {
        return this.value;
    }

    /*
     * WARNING - void declaration
     */
    private static PlayerGestureIndicator copy(PlayerVerticalGesture gesture, float value) {
        void var1_1;
        PlayerVerticalGesture playerVerticalGesture;
        Intrinsics.checkNotNullParameter((Object)((Object)gesture), (String)"gesture");
        return new PlayerGestureIndicator(playerVerticalGesture, (float)var1_1);
    }

    private static /* synthetic */ PlayerGestureIndicator copy$default$346f4cce(PlayerGestureIndicator object, PlayerVerticalGesture playerVerticalGesture, float f, int n) {
        if ((n & 1) != 0) {
            playerVerticalGesture = object.gesture;
        }
        if ((n & 2) != 0) {
            f = object.value;
        }
        float f2 = f;
        object = playerVerticalGesture;
        Intrinsics.checkNotNullParameter((Object)object, (String)"gesture");
        return new PlayerGestureIndicator((PlayerVerticalGesture)((Object)object), f2);
    }

    public final String toString() {
        return "PlayerGestureIndicator(gesture=" + this.gesture + ", value=" + this.value + ")";
    }

    public final int hashCode() {
        int n = this.gesture.hashCode();
        n = n * 31 + Float.hashCode(this.value);
        return n;
    }

    public final boolean equals(Object other) {
        PlayerGestureIndicator playerGestureIndicator;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlayerGestureIndicator)) {
            return false;
        }
        playerGestureIndicator = playerGestureIndicator;
        if (this.gesture != playerGestureIndicator.gesture) {
            return false;
        }
        return Float.compare(this.value, playerGestureIndicator.value) == 0;
    }
}

