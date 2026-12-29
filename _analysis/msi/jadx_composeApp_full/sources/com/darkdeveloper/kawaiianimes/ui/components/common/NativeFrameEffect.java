package com.darkdeveloper.kawaiianimes.ui.components.common;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: NewPremiumFrameMotion.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/components/common/NativeFrameEffect.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001c\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u001d\u0010\u0014J\t\u0010\u001e\u001a\u00020\u0005HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0005HÆ\u0003JV\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020(HÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0011\u0010\u000b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011Ê\u0001\f\b+\u0012\b\b,\u0012\u0004\b\u0003\u0010\u0002¨\u0006*"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/components/common/NativeFrameEffect;", "", "kind", "", "x", "", "y", "color", "Landroidx/compose/ui/graphics/Color;", "radius", "angle", "phase", "<init>", "(Ljava/lang/String;FFJFFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getKind", "()Ljava/lang/String;", "getX", "()F", "getY", "getColor-0d7_KjU", "()J", "J", "getRadius", "getAngle", "getPhase", "component1", "component2", "component3", "component4", "component4-0d7_KjU", "component5", "component6", "component7", "copy", "copy-ww6aTOc", "(Ljava/lang/String;FFJFFF)Lcom/darkdeveloper/kawaiianimes/ui/components/common/NativeFrameEffect;", "equals", "", "other", "hashCode", "", "toString", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class NativeFrameEffect {
    private final String kind;
    private final float x;
    private final float y;
    private final long color;
    private final float radius;
    private final float angle;
    private final float phase;

    @JvmField
    private static int $stable;

    private String component1() {
        return this.kind;
    }

    private float component2() {
        return this.x;
    }

    private float component3() {
        return this.y;
    }

    /* JADX INFO: renamed from: component4-0d7_KjU, reason: not valid java name */
    private long m1024component40d7_KjU() {
        return this.color;
    }

    private float component5() {
        return this.radius;
    }

    private float component6() {
        return this.angle;
    }

    private float component7() {
        return this.phase;
    }

    /* JADX INFO: renamed from: copy-ww6aTOc, reason: not valid java name */
    private static NativeFrameEffect m1025copyww6aTOc(String kind, float x, float y, long color, float radius, float angle, float phase) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        return new NativeFrameEffect(kind, x, y, color, radius, angle, phase, (byte) 0);
    }

    public final String toString() {
        return "NativeFrameEffect(kind=" + this.kind + ", x=" + this.x + ", y=" + this.y + ", color=" + Color.toString-impl(this.color) + ", radius=" + this.radius + ", angle=" + this.angle + ", phase=" + this.phase + ")";
    }

    public final int hashCode() {
        return (((((((((((this.kind.hashCode() * 31) + Float.hashCode(this.x)) * 31) + Float.hashCode(this.y)) * 31) + Color.hashCode-impl(this.color)) * 31) + Float.hashCode(this.radius)) * 31) + Float.hashCode(this.angle)) * 31) + Float.hashCode(this.phase);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeFrameEffect)) {
            return false;
        }
        NativeFrameEffect nativeFrameEffect = (NativeFrameEffect) other;
        return Intrinsics.areEqual(this.kind, nativeFrameEffect.kind) && Float.compare(this.x, nativeFrameEffect.x) == 0 && Float.compare(this.y, nativeFrameEffect.y) == 0 && Color.equals-impl0(this.color, nativeFrameEffect.color) && Float.compare(this.radius, nativeFrameEffect.radius) == 0 && Float.compare(this.angle, nativeFrameEffect.angle) == 0 && Float.compare(this.phase, nativeFrameEffect.phase) == 0;
    }

    public /* synthetic */ NativeFrameEffect(String kind, float x, float y, long color, float radius, float angle, float phase, byte b) {
        this(kind, x, y, color, radius, angle, phase);
    }

    private NativeFrameEffect(String kind, float x, float y, long color, float radius, float angle, float phase) {
        Intrinsics.checkNotNullParameter(kind, "kind");
        this.kind = kind;
        this.x = x;
        this.y = y;
        this.color = color;
        this.radius = radius;
        this.angle = angle;
        this.phase = phase;
    }

    public final String getKind() {
        return this.kind;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m1023getColor0d7_KjU() {
        return this.color;
    }

    public final float getRadius() {
        return this.radius;
    }

    public final float getAngle() {
        return this.angle;
    }

    public final float getPhase() {
        return this.phase;
    }

    /* JADX INFO: renamed from: copy-ww6aTOc$default$77bf351e, reason: not valid java name */
    private static /* synthetic */ NativeFrameEffect m1026copyww6aTOc$default$77bf351e(NativeFrameEffect nativeFrameEffect, String str, float f, float f2, long j, float f3, float f4, float f5, int i) {
        if ((i & 1) != 0) {
            str = nativeFrameEffect.kind;
        }
        if ((i & 2) != 0) {
            f = nativeFrameEffect.x;
        }
        if ((i & 4) != 0) {
            f2 = nativeFrameEffect.y;
        }
        if ((i & 8) != 0) {
            j = nativeFrameEffect.color;
        }
        if ((i & 16) != 0) {
            f3 = nativeFrameEffect.radius;
        }
        if ((i & 32) != 0) {
            f4 = nativeFrameEffect.angle;
        }
        if ((i & 64) != 0) {
            f5 = nativeFrameEffect.phase;
        }
        String str2 = str;
        Intrinsics.checkNotNullParameter(str2, "kind");
        return new NativeFrameEffect(str2, f, f2, j, f3, f4, f5, (byte) 0);
    }
}
