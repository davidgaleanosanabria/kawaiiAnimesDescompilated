package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class g31 implements kf {
    public final float a;
    public final float b;

    public g31(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    @Override // defpackage.kf
    public final long a(long j, long j2, ny5 ny5Var) {
        float f = (((int) (j2 >> 32)) - ((int) (j >> 32))) / 2.0f;
        float f2 = (((int) (j2 & 4294967295L)) - ((int) (j & 4294967295L))) / 2.0f;
        ny5 ny5Var2 = ny5.D;
        float f3 = this.a;
        if (ny5Var != ny5Var2) {
            f3 *= -1.0f;
        }
        return (((long) Math.round((f3 + 1.0f) * f)) << 32) | (((long) Math.round((1.0f + this.b) * f2)) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g31)) {
            return false;
        }
        g31 g31Var = (g31) obj;
        return Float.compare(this.a, g31Var.a) == 0 && Float.compare(this.b, g31Var.b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "BiasAlignment(horizontalBias=" + this.a + ", verticalBias=" + this.b + ")";
    }
}
