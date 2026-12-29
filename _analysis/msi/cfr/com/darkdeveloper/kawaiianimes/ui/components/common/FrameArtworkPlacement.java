/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.jvm.JvmField
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.jvm.JvmField;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\f\b\u001b\u0012\b\b\u001c\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPlacement;", "", "scale", "", "dx", "dy", "<init>", "(FFF)V", "getScale", "()F", "getDx", "getDy", "x", "value", "y", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class FrameArtworkPlacement {
    private final float scale;
    private final float dx;
    private final float dy;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public FrameArtworkPlacement(float scale, float dx, float dy) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.scale = var1_1;
        this.dx = var2_2;
        this.dy = var3_3;
    }

    public /* synthetic */ FrameArtworkPlacement(float f, float f2, float f3, int n) {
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
        return value * this.scale + this.dx;
    }

    public final float y(float value) {
        return value * this.scale + this.dy;
    }

    private float component1() {
        return this.scale;
    }

    private float component2() {
        return this.dx;
    }

    private float component3() {
        return this.dy;
    }

    /*
     * WARNING - void declaration
     */
    private static FrameArtworkPlacement copy(float scale, float dx, float dy) {
        void var2_2;
        void var1_1;
        float f;
        return new FrameArtworkPlacement(f, (float)var1_1, (float)var2_2);
    }

    private static /* synthetic */ FrameArtworkPlacement copy$default$238ac2c2(FrameArtworkPlacement frameArtworkPlacement, float f, float f2, float f3, int n) {
        if ((n & 1) != 0) {
            f = frameArtworkPlacement.scale;
        }
        if ((n & 2) != 0) {
            f2 = frameArtworkPlacement.dx;
        }
        if ((n & 4) != 0) {
            f3 = frameArtworkPlacement.dy;
        }
        float f4 = f;
        float f5 = f2;
        f2 = f3;
        f = f5;
        float f6 = f4;
        return new FrameArtworkPlacement(f6, f, f2);
    }

    public final String toString() {
        return "FrameArtworkPlacement(scale=" + this.scale + ", dx=" + this.dx + ", dy=" + this.dy + ")";
    }

    public final int hashCode() {
        int n = Float.hashCode(this.scale);
        n = n * 31 + Float.hashCode(this.dx);
        n = n * 31 + Float.hashCode(this.dy);
        return n;
    }

    public final boolean equals(Object other) {
        FrameArtworkPlacement frameArtworkPlacement;
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameArtworkPlacement)) {
            return false;
        }
        frameArtworkPlacement = frameArtworkPlacement;
        if (Float.compare(this.scale, frameArtworkPlacement.scale) != 0) {
            return false;
        }
        if (Float.compare(this.dx, frameArtworkPlacement.dx) != 0) {
            return false;
        }
        return Float.compare(this.dy, frameArtworkPlacement.dy) == 0;
    }

    public FrameArtworkPlacement() {
        this(0.0f, 0.0f, 0.0f, 7);
    }
}

