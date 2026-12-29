package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i44 {
    public final float a;
    public final float b;
    public final long c;

    public i44(float f, float f2, long j) {
        this.a = f;
        this.b = f2;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i44)) {
            return false;
        }
        i44 i44Var = (i44) obj;
        return Float.compare(this.a, i44Var.a) == 0 && Float.compare(this.b, i44Var.b) == 0 && this.c == i44Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + rz1.c(this.b, Float.hashCode(this.a) * 31, 31);
    }

    public final String toString() {
        return dl4.j(this.c, ")", rz1.r("FlingInfo(initialVelocity=", this.a, ", distance=", this.b, ", duration="));
    }
}
