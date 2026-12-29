package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class e31 implements hf {
    public final float a;

    public e31(float f) {
        this.a = f;
    }

    @Override // defpackage.hf
    public final int a(int i, int i2, ny5 ny5Var) {
        float f = (i2 - i) / 2.0f;
        ny5 ny5Var2 = ny5.D;
        float f2 = this.a;
        if (ny5Var != ny5Var2) {
            f2 *= -1.0f;
        }
        return Math.round((1.0f + f2) * f);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e31) && Float.compare(this.a, ((e31) obj).a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.a + ")";
    }
}
