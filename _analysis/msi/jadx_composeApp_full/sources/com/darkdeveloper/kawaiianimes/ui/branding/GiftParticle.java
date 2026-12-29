package com.darkdeveloper.kawaiianimes.ui.branding;

import androidx.compose.ui.graphics.Color;
import kotlin.Metadata;

/* JADX INFO: compiled from: ChristmasGiftDialog.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/branding/GiftParticle.class */
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0011JB\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0014\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001f\u001a\u00020 HÖ\u0081\u0004J\n\u0010!\u001a\u00020\"HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0013\u0010\u0007\u001a\u00020\b¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/branding/GiftParticle;", "", "x", "", "speed", "phase", "size", "color", "Landroidx/compose/ui/graphics/Color;", "<init>", "(FFFFJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getX", "()F", "getSpeed", "getPhase", "getSize", "getColor-0d7_KjU", "()J", "J", "component1", "component2", "component3", "component4", "component5", "component5-0d7_KjU", "copy", "copy-xwkQ0AY", "(FFFFJ)Lcom/darkdeveloper/kawaiianimes/ui/branding/GiftParticle;", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final /* data */ class GiftParticle {
    private final float x;
    private final float speed;
    private final float phase;
    private final float size;
    private final long color;

    private float component1() {
        return this.x;
    }

    private float component2() {
        return this.speed;
    }

    private float component3() {
        return this.phase;
    }

    private float component4() {
        return this.size;
    }

    /* JADX INFO: renamed from: component5-0d7_KjU, reason: not valid java name */
    private long m923component50d7_KjU() {
        return this.color;
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY, reason: not valid java name */
    private static GiftParticle m924copyxwkQ0AY(float x, float speed, float phase, float size, long color) {
        return new GiftParticle(x, speed, phase, size, color, (byte) 0);
    }

    public final String toString() {
        return "GiftParticle(x=" + this.x + ", speed=" + this.speed + ", phase=" + this.phase + ", size=" + this.size + ", color=" + Color.toString-impl(this.color) + ")";
    }

    public final int hashCode() {
        return (((((((Float.hashCode(this.x) * 31) + Float.hashCode(this.speed)) * 31) + Float.hashCode(this.phase)) * 31) + Float.hashCode(this.size)) * 31) + Color.hashCode-impl(this.color);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GiftParticle)) {
            return false;
        }
        GiftParticle giftParticle = (GiftParticle) other;
        return Float.compare(this.x, giftParticle.x) == 0 && Float.compare(this.speed, giftParticle.speed) == 0 && Float.compare(this.phase, giftParticle.phase) == 0 && Float.compare(this.size, giftParticle.size) == 0 && Color.equals-impl0(this.color, giftParticle.color);
    }

    public /* synthetic */ GiftParticle(float x, float speed, float phase, float size, long color, byte b) {
        this(x, speed, phase, size, color);
    }

    private GiftParticle(float x, float speed, float phase, float size, long color) {
        this.x = x;
        this.speed = speed;
        this.phase = phase;
        this.size = size;
        this.color = color;
    }

    public final float getX() {
        return this.x;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final float getPhase() {
        return this.phase;
    }

    public final float getSize() {
        return this.size;
    }

    /* JADX INFO: renamed from: getColor-0d7_KjU, reason: not valid java name */
    public final long m922getColor0d7_KjU() {
        return this.color;
    }

    /* JADX INFO: renamed from: copy-xwkQ0AY$default$3ea9144c, reason: not valid java name */
    private static /* synthetic */ GiftParticle m925copyxwkQ0AY$default$3ea9144c(GiftParticle giftParticle, float f, float f2, float f3, float f4, long j, int i) {
        if ((i & 1) != 0) {
            f = giftParticle.x;
        }
        if ((i & 2) != 0) {
            f2 = giftParticle.speed;
        }
        if ((i & 4) != 0) {
            f3 = giftParticle.phase;
        }
        if ((i & 8) != 0) {
            f4 = giftParticle.size;
        }
        if ((i & 16) != 0) {
            j = giftParticle.color;
        }
        return new GiftParticle(f, f2, f3, f4, j, (byte) 0);
    }
}
