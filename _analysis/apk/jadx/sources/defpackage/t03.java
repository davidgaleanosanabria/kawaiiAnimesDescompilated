package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class t03 implements q03 {
    public final float D;
    public final float E;

    public t03(float f, float f2) {
        this.D = f;
        this.E = f2;
    }

    @Override // defpackage.q03
    public final float b() {
        return this.D;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t03)) {
            return false;
        }
        t03 t03Var = (t03) obj;
        return Float.compare(this.D, t03Var.D) == 0 && Float.compare(this.E, t03Var.E) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.E) + (Float.hashCode(this.D) * 31);
    }

    @Override // defpackage.q03
    public final float k0() {
        return this.E;
    }

    public final String toString() {
        return "DensityImpl(density=" + this.D + ", fontScale=" + this.E + ")";
    }
}
