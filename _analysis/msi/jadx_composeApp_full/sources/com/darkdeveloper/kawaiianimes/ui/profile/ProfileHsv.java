package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.JvmField;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: ProfileColor.kt */
/* JADX INFO: loaded from: composeApp-desktop.jar:com/darkdeveloper/kawaiianimes/ui/profile/ProfileHsv.class */
@StabilityInferred(parameters = 1)
@Metadata(mv = {2, 4, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016HÖ\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tÊ\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002¨\u0006\u0019"}, d2 = {"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileHsv;", "", "hue", "", "saturation", "value", "<init>", "(FFF)V", "getHue", "()F", "getSaturation", "getValue", "rgb", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
public final /* data */ class ProfileHsv {
    private final float hue;
    private final float saturation;
    private final float value;

    @JvmField
    private static int $stable;

    private float component1() {
        return this.hue;
    }

    private float component2() {
        return this.saturation;
    }

    private float component3() {
        return this.value;
    }

    private static ProfileHsv copy(float hue, float saturation, float value) {
        return new ProfileHsv(hue, saturation, value);
    }

    public final String toString() {
        return "ProfileHsv(hue=" + this.hue + ", saturation=" + this.saturation + ", value=" + this.value + ")";
    }

    public final int hashCode() {
        return (((Float.hashCode(this.hue) * 31) + Float.hashCode(this.saturation)) * 31) + Float.hashCode(this.value);
    }

    public final boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileHsv)) {
            return false;
        }
        ProfileHsv profileHsv = (ProfileHsv) other;
        return Float.compare(this.hue, profileHsv.hue) == 0 && Float.compare(this.saturation, profileHsv.saturation) == 0 && Float.compare(this.value, profileHsv.value) == 0;
    }

    public ProfileHsv(float hue, float saturation, float value) {
        this.hue = hue;
        this.saturation = saturation;
        this.value = value;
    }

    public final float getHue() {
        return this.hue;
    }

    public final float getSaturation() {
        return this.saturation;
    }

    public final float getValue() {
        return this.value;
    }

    public final ProfileRgb rgb() {
        Triple triple;
        float h = (((this.hue % 360.0f) + 360.0f) % 360.0f) / 60.0f;
        float v = RangesKt.coerceIn(this.value, 0.0f, 1.0f);
        float chroma = v * RangesKt.coerceIn(this.saturation, 0.0f, 1.0f);
        float x = chroma * (1.0f - Math.abs((h % 2.0f) - 1.0f));
        float offset = v - chroma;
        switch ((int) h) {
            case 0:
                triple = new Triple(Float.valueOf(chroma), Float.valueOf(x), Float.valueOf(0.0f));
                break;
            case 1:
                triple = new Triple(Float.valueOf(x), Float.valueOf(chroma), Float.valueOf(0.0f));
                break;
            case 2:
                triple = new Triple(Float.valueOf(0.0f), Float.valueOf(chroma), Float.valueOf(x));
                break;
            case 3:
                triple = new Triple(Float.valueOf(0.0f), Float.valueOf(x), Float.valueOf(chroma));
                break;
            case 4:
                triple = new Triple(Float.valueOf(x), Float.valueOf(0.0f), Float.valueOf(chroma));
                break;
            default:
                triple = new Triple(Float.valueOf(chroma), Float.valueOf(0.0f), Float.valueOf(x));
                break;
        }
        Triple triple2 = triple;
        float r = ((Number) triple.component1()).floatValue();
        float g = ((Number) triple2.component2()).floatValue();
        float b = ((Number) triple2.component3()).floatValue();
        return new ProfileRgb(MathKt.roundToInt((r + offset) * 255.0f), MathKt.roundToInt((g + offset) * 255.0f), MathKt.roundToInt((b + offset) * 255.0f));
    }

    public static /* synthetic */ ProfileHsv copy$default$1dcb2e1e(ProfileHsv profileHsv, float f, float f2, float f3, int i) {
        if ((i & 1) != 0) {
            f = profileHsv.hue;
        }
        if ((i & 2) != 0) {
            f2 = profileHsv.saturation;
        }
        if ((i & 4) != 0) {
            f3 = profileHsv.value;
        }
        return new ProfileHsv(f, f2, f3);
    }
}
