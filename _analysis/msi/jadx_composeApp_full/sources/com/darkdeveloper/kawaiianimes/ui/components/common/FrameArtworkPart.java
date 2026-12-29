package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: FrameArtworkParts.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0010J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b \u0010\u0010JB\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0014\u0010$\u001a\u00020\u00172\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010&\u001a\u00020'HÖ\u0081\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0013\u0010\t\u001a\u00020\n¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00178F¢\u0006\u0006\u001a\u0004\b\u0018\u0010\u0019Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart;", "", "bounds", "Landroidx/compose/ui/geometry/Rect;", "pivot", "Landroidx/compose/ui/geometry/Offset;", "angle", "", "lift", "tint", "Landroidx/compose/ui/graphics/Color;", "<init>", "(Landroidx/compose/ui/geometry/Rect;JFFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "getPivot-F1C5BW0", "()J", "J", "getAngle", "()F", "getLift", "getTint-0d7_KjU", "moves", "", "getMoves", "()Z", "component1", "component2", "component2-F1C5BW0", "component3", "component4", "component5", "component5-0d7_KjU", "copy", "copy-iZkvYq4", "(Landroidx/compose/ui/geometry/Rect;JFFJ)Lcom/darkdeveloper/kawaiianimes/ui/components/common/FrameArtworkPart;", "equals", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class FrameArtworkPart {
    private final Rect bounds;
    private final long pivot;
    private final float angle;
    private final float lift;
    private final long tint;

    @JvmField
    private static int $stable;

    private Rect component1() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: component2-F1C5BW0, reason: not valid java name */
    private long m996component2F1C5BW0() {
        return this.pivot;
    }

    private float component3() {
        return this.angle;
    }

    private float component4() {
        return this.lift;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    private long m997component50d7_KjU() {
        return this.tint;
    }

    /* JADX INFO: renamed from: copy-iZkvYq4, reason: not valid java name */
    private static FrameArtworkPart m998copyiZkvYq4(Rect bounds, long pivot, float angle, float lift, long tint) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return new FrameArtworkPart(bounds, pivot, angle, lift, tint, (byte) 0);
    }

    public final String toString() {
        return "FrameArtworkPart(bounds=" + this.bounds + ", pivot=" + Offset.toString-impl(this.pivot) + ", angle=" + this.angle + ", lift=" + this.lift + ", tint=" + Color.toString-impl(this.tint) + ")";
    }

    public final int hashCode() {
        return (((((((this.bounds.hashCode() * 31) + Offset.hashCode-impl(this.pivot)) * 31) + Float.hashCode(this.angle)) * 31) + Float.hashCode(this.lift)) * 31) + Color.hashCode-impl(this.tint);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FrameArtworkPart)) {
            return false;
        }
        FrameArtworkPart frameArtworkPart = (FrameArtworkPart) other;
        return Intrinsics.areEqual(this.bounds, frameArtworkPart.bounds) && Offset.equals-impl0(this.pivot, frameArtworkPart.pivot) && Float.compare(this.angle, frameArtworkPart.angle) == 0 && Float.compare(this.lift, frameArtworkPart.lift) == 0 && Color.equals-impl0(this.tint, frameArtworkPart.tint);
    }

    public /* synthetic */ FrameArtworkPart(Rect bounds, long pivot, float angle, float lift, long tint, byte b) {
        this(bounds, pivot, angle, lift, tint);
    }

    private FrameArtworkPart(Rect bounds, long pivot, float angle, float lift, long tint) {
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        this.bounds = bounds;
        this.pivot = pivot;
        this.angle = angle;
        this.lift = lift;
        this.tint = tint;
    }

    public /* synthetic */ FrameArtworkPart(Rect rect, long j, float f, float f2, long j2, int i) {
        this(rect, (i & 2) != 0 ? rect.getCenter-F1C5BW0() : j, (i & 4) != 0 ? 0.0f : f, (i & 8) != 0 ? 0.0f : f2, (i & 16) != 0 ? Color.Companion.getTransparent-0d7_KjU() : j2, (byte) 0);
    }

    public final Rect getBounds() {
        return this.bounds;
    }

    /* JADX INFO: renamed from: getPivot-F1C5BW0, reason: not valid java name */
    public final long m994getPivotF1C5BW0() {
        return this.pivot;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final float getLift() {
        return this.lift;
    }

    /* JADX INFO: renamed from: getTint-0d7_KjU, reason: not valid java name */
    public final long m995getTint0d7_KjU() {
        return this.tint;
    }

    public final boolean getMoves() {
        if (this.angle == 0.0f) {
            return !((this.lift > 0.0f ? 1 : (this.lift == 0.0f ? 0 : -1)) == 0);
        }
        return true;
    }

    /* JADX INFO: renamed from: copy-iZkvYq4$default$540e28a6, reason: not valid java name */
    public static /* synthetic */ FrameArtworkPart m999copyiZkvYq4$default$540e28a6(FrameArtworkPart frameArtworkPart, Rect rect, long j, float f, float f2, long j2, int i) {
        float f3 = frameArtworkPart.angle;
        long j3 = frameArtworkPart.tint;
        Intrinsics.checkNotNullParameter(rect, "bounds");
        return new FrameArtworkPart(rect, j, f3, f2, j3, (byte) 0);
    }
}
