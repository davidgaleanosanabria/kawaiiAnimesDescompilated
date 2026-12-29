package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class oe3 {
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public oe3(float f, float f2, float f3, float f4) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = f4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe3)) {
            return false;
        }
        oe3 oe3Var = (oe3) obj;
        return ke3.b(this.a, oe3Var.a) && ke3.b(this.b, oe3Var.b) && ke3.b(this.c, oe3Var.c) && ke3.b(this.d, oe3Var.d);
    }

    public final int hashCode() {
        return Float.hashCode(this.d) + rz1.c(this.c, rz1.c(this.b, Float.hashCode(this.a) * 31, 31), 31);
    }

    public final String toString() {
        String strC = ke3.c(this.a);
        String strC2 = ke3.c(this.b);
        return rz1.p(rz1.s("DpRect(left=", strC, ", top=", strC2, ", right="), ke3.c(this.c), ", bottom=", ke3.c(this.d), ")");
    }
}
