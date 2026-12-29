package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class a93 {
    public final float a;
    public final yd8 b;
    public final yd8 c;

    public a93(float f, yd8 yd8Var, yd8 yd8Var2) {
        this.a = f;
        this.b = yd8Var;
        this.c = yd8Var2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a93)) {
            return false;
        }
        a93 a93Var = (a93) obj;
        return Float.compare(this.a, a93Var.a) == 0 && this.b.equals(a93Var.b) && this.c.equals(a93Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (Float.hashCode(this.a) * 31)) * 31);
    }

    public final String toString() {
        return "DistanceVertex(distance=" + this.a + ", f1=" + this.b + ", f2=" + this.c + ')';
    }
}
