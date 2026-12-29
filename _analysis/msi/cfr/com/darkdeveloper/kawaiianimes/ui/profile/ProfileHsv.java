/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  androidx.compose.runtime.internal.StabilityInferred
 *  kotlin.Metadata
 *  kotlin.Triple
 *  kotlin.jvm.JvmField
 *  kotlin.math.MathKt
 *  kotlin.ranges.RangesKt
 */
package com.darkdeveloper.kawaiianimes.ui.profile;

import androidx.compose.runtime.internal.StabilityInferred;
import com.darkdeveloper.kawaiianimes.ui.profile.ProfileRgb;
import kotlin.Metadata;
import kotlin.Triple;
import kotlin.jvm.JvmField;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\f\u001a\u00020\rJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0015\u001a\u00020\u0016H\u00d6\u0081\u0004J\n\u0010\u0017\u001a\u00020\u0018H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t\u00ca\u0001\f\b\u001a\u0012\b\b\u001b\u0012\u0004\b\u0003\u0010\u0002\u00a8\u0006\u0019"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileHsv;", "", "hue", "", "saturation", "value", "<init>", "(FFF)V", "getHue", "()F", "getSaturation", "getValue", "rgb", "Lcom/darkdeveloper/kawaiianimes/ui/profile/ProfileRgb;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"})
@StabilityInferred(parameters=1)
public final class ProfileHsv {
    private final float hue;
    private final float saturation;
    private final float value;
    @JvmField
    private static int $stable;

    /*
     * WARNING - void declaration
     */
    public ProfileHsv(float hue, float saturation, float value) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.hue = var1_1;
        this.saturation = var2_2;
        this.value = var3_3;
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

    /*
     * WARNING - void declaration
     */
    public final ProfileRgb rgb() {
        void var2_4;
        void var1_3;
        void var3_5;
        float h22 = (this.hue % 360.0f + 360.0f) % 360.0f / 60.0f;
        float v = RangesKt.coerceIn((float)this.value, (float)0.0f, (float)1.0f);
        float chroma = v * RangesKt.coerceIn((float)this.saturation, (float)0.0f, (float)1.0f);
        float x = chroma * (1.0f - Math.abs(h22 % 2.0f - 1.0f));
        float offset = v - chroma;
        Triple triple = switch ((int)h22) {
            case 0 -> new Triple((Object)Float.valueOf(chroma), (Object)Float.valueOf(x), (Object)Float.valueOf(0.0f));
            case 1 -> new Triple((Object)Float.valueOf(x), (Object)Float.valueOf(chroma), (Object)Float.valueOf(0.0f));
            case 2 -> new Triple((Object)Float.valueOf(0.0f), (Object)Float.valueOf(chroma), (Object)Float.valueOf(x));
            case 3 -> new Triple((Object)Float.valueOf(0.0f), (Object)Float.valueOf(x), (Object)Float.valueOf(chroma));
            case 4 -> new Triple((Object)Float.valueOf(x), (Object)Float.valueOf(0.0f), (Object)Float.valueOf(chroma));
            default -> new Triple((Object)Float.valueOf(chroma), (Object)Float.valueOf(0.0f), (Object)Float.valueOf(x));
        };
        Triple h22 = triple;
        float r = ((Number)triple.component1()).floatValue();
        float g = ((Number)h22.component2()).floatValue();
        float b = ((Number)h22.component3()).floatValue();
        return new ProfileRgb(MathKt.roundToInt((float)((var3_5 + offset) * 255.0f)), MathKt.roundToInt((float)((g + offset) * 255.0f)), MathKt.roundToInt((float)((var1_3 + var2_4) * 255.0f)));
    }

    private float component1() {
        return this.hue;
    }

    private float component2() {
        return this.saturation;
    }

    private float component3() {
        return this.value;
    }

    /*
     * WARNING - void declaration
     */
    private static ProfileHsv copy(float hue, float saturation, float value) {
        void var2_2;
        void var1_1;
        float f;
        return new ProfileHsv(f, (float)var1_1, (float)var2_2);
    }

    public static /* synthetic */ ProfileHsv copy$default$1dcb2e1e(ProfileHsv profileHsv, float f, float f2, float f3, int n) {
        if ((n & 1) != 0) {
            f = profileHsv.hue;
        }
        if ((n & 2) != 0) {
            f2 = profileHsv.saturation;
        }
        if ((n & 4) != 0) {
            f3 = profileHsv.value;
        }
        float f4 = f;
        float f5 = f2;
        f2 = f3;
        f = f5;
        float f6 = f4;
        return new ProfileHsv(f6, f, f2);
    }

    public final String toString() {
        return "ProfileHsv(hue=" + this.hue + ", saturation=" + this.saturation + ", value=" + this.value + ")";
    }

    public final int hashCode() {
        int n = Float.hashCode(this.hue);
        n = n * 31 + Float.hashCode(this.saturation);
        n = n * 31 + Float.hashCode(this.value);
        return n;
    }

    public final boolean equals(Object other) {
        ProfileHsv profileHsv;
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProfileHsv)) {
            return false;
        }
        profileHsv = profileHsv;
        if (Float.compare(this.hue, profileHsv.hue) != 0) {
            return false;
        }
        if (Float.compare(this.saturation, profileHsv.saturation) != 0) {
            return false;
        }
        return Float.compare(this.value, profileHsv.value) == 0;
    }
}

