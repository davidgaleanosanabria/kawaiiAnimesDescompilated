/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 */
package com.darkdeveloper.kawaiianimes.ui.components.common;

import kotlin.Metadata;

@Metadata(mv={2, 4, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0014\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0083\u0004J\n\u0010\u0016\u001a\u00020\u0017H\u00d6\u0081\u0004J\n\u0010\u0018\u001a\u00020\u0019H\u00d6\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u001a"}, d2={"Lcom/darkdeveloper/kawaiianimes/ui/components/common/PremiumParticle;", "", "angleDeg", "", "radiusMul", "sizeMul", "phase", "<init>", "(FFFF)V", "getAngleDeg", "()F", "getRadiusMul", "getSizeMul", "getPhase", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "KawaiiAnimesKMP:composeApp"})
final class PremiumParticle {
    private final float angleDeg;
    private final float radiusMul;
    private final float sizeMul;
    private final float phase;

    /*
     * WARNING - void declaration
     */
    public PremiumParticle(float angleDeg, float radiusMul, float sizeMul, float phase) {
        void var3_3;
        void var2_2;
        void var1_1;
        this.angleDeg = var1_1;
        this.radiusMul = var2_2;
        this.sizeMul = var3_3;
        this.phase = phase;
    }

    public final float getAngleDeg() {
        return this.angleDeg;
    }

    public final float getRadiusMul() {
        return this.radiusMul;
    }

    public final float getSizeMul() {
        return this.sizeMul;
    }

    public final float getPhase() {
        return this.phase;
    }

    private float component1() {
        return this.angleDeg;
    }

    private float component2() {
        return this.radiusMul;
    }

    private float component3() {
        return this.sizeMul;
    }

    private float component4() {
        return this.phase;
    }

    /*
     * WARNING - void declaration
     */
    private static PremiumParticle copy(float angleDeg, float radiusMul, float sizeMul, float phase) {
        void var3_3;
        void var2_2;
        void var1_1;
        float f;
        return new PremiumParticle(f, (float)var1_1, (float)var2_2, (float)var3_3);
    }

    private static /* synthetic */ PremiumParticle copy$default$763a275c(PremiumParticle premiumParticle, float f, float f2, float f3, float f4, int n) {
        if ((n & 1) != 0) {
            f = premiumParticle.angleDeg;
        }
        if ((n & 2) != 0) {
            f2 = premiumParticle.radiusMul;
        }
        if ((n & 4) != 0) {
            f3 = premiumParticle.sizeMul;
        }
        if ((n & 8) != 0) {
            f4 = premiumParticle.phase;
        }
        float f5 = f;
        float f6 = f2;
        float f7 = f3;
        f3 = f4;
        f2 = f7;
        f = f6;
        float f8 = f5;
        return new PremiumParticle(f8, f, f2, f3);
    }

    public final String toString() {
        return "PremiumParticle(angleDeg=" + this.angleDeg + ", radiusMul=" + this.radiusMul + ", sizeMul=" + this.sizeMul + ", phase=" + this.phase + ")";
    }

    public final int hashCode() {
        int n = Float.hashCode(this.angleDeg);
        n = n * 31 + Float.hashCode(this.radiusMul);
        n = n * 31 + Float.hashCode(this.sizeMul);
        n = n * 31 + Float.hashCode(this.phase);
        return n;
    }

    public final boolean equals(Object other) {
        PremiumParticle premiumParticle;
        if (this == other) {
            return true;
        }
        if (!(other instanceof PremiumParticle)) {
            return false;
        }
        premiumParticle = premiumParticle;
        if (Float.compare(this.angleDeg, premiumParticle.angleDeg) != 0) {
            return false;
        }
        if (Float.compare(this.radiusMul, premiumParticle.radiusMul) != 0) {
            return false;
        }
        if (Float.compare(this.sizeMul, premiumParticle.sizeMul) != 0) {
            return false;
        }
        return Float.compare(this.phase, premiumParticle.phase) == 0;
    }
}

