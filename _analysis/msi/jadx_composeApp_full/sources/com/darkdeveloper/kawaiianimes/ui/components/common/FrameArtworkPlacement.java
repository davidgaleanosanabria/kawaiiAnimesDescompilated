package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

/* JADX INFO: compiled from: FrameArtworkParts.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPlacement.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017HÖ\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u001a"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPlacement;", "", "scale", "", "dx", "dy", "<init>", "(FFF)V", "getScale", "()F", "getDx", "getDy", "x", "value", "y", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class FrameArtworkPlacement {
    private final float scale;
    private final float dx;
    private final float dy;

    @JvmField
    private static int $stable;

    private float component1() {
        return this.scale;
    }

    private float component2() {
        return this.dx;
    }

    private float component3() {
        return this.dy;
    }

    private static FrameArtworkPlacement copy(float scale, float dx, float dy) {
        return new FrameArtworkPlacement(scale, dx, dy);
    }

    public final String toString() {
        return "FrameArtworkPlacement(scale=" + this.scale + ", dx=" + this.dx + ", dy=" + this.dy + ")";
    }

    public final int hashCode() {
        return (((Float.hashCode(this.scale) * 31) + Float.hashCode(this.dx)) * 31) + Float.hashCode(this.dy);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameArtworkPlacement)) {
            return false;
        }
        FrameArtworkPlacement frameArtworkPlacement = (FrameArtworkPlacement) other;
        return Float.compare(this.scale, frameArtworkPlacement.scale) == 0 && Float.compare(this.dx, frameArtworkPlacement.dx) == 0 && Float.compare(this.dy, frameArtworkPlacement.dy) == 0;
    }

    public FrameArtworkPlacement() {
        this(0.0f, 0.0f, 0.0f, 7);
    }

    public FrameArtworkPlacement(float scale, float dx, float dy) {
        this.scale = scale;
        this.dx = dx;
        this.dy = dy;
    }

    public /* synthetic */ FrameArtworkPlacement(float f, float f2, float f3, int i) {
        this(1.0f, 0.0f, 0.0f);
    }

    public final float getScale() {
        return this.scale;
    }

    public final float getDx() {
        return this.dx;
    }

    public final float getDy() {
        return this.dy;
    }

    public final float x(float value) {
        return (value * this.scale) + this.dx;
    }

    public final float y(float value) {
        return (value * this.scale) + this.dy;
    }

    private static /* synthetic */ FrameArtworkPlacement copy$default$238ac2c2(FrameArtworkPlacement frameArtworkPlacement, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = frameArtworkPlacement.scale;
        }
        if ((i & 2) != 0) {
            f2 = frameArtworkPlacement.dx;
        }
        if ((i & 4) != 0) {
            f3 = frameArtworkPlacement.dy;
        }
        return new FrameArtworkPlacement(f, f2, f3);
    }
}
