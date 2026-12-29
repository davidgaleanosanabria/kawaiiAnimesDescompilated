package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class y68 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public y68(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y68)) {
            return false;
        }
        y68 y68Var = (y68) obj;
        return Float.compare(this.a, y68Var.a) == 0 && Float.compare(this.b, y68Var.b) == 0 && Float.compare(this.c, y68Var.c) == 0 && Float.compare(this.d, y68Var.d) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sbR = rz1.r("PremiumParticle(angleDeg=", this.a, ", radiusMul=", this.b, ", sizeMul=");
        sbR.append(this.c);
        sbR.append(", phase=");
        sbR.append(this.d);
        sbR.append(")");
        return sbR.toString();
    }
}
