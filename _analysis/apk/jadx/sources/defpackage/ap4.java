package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ap4 {
    public final qo8 a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;

    public ap4(qo8 qo8Var, boolean z, boolean z2, boolean z3, boolean z4) {
        this.a = qo8Var;
        this.b = z;
        this.c = z2;
        this.d = z3;
        this.e = z4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ap4)) {
            return false;
        }
        ap4 ap4Var = (ap4) obj;
        return this.a.equals(ap4Var.a) && this.b == ap4Var.b && this.c == ap4Var.c && this.d == ap4Var.d && this.e == ap4Var.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + rz1.e(rz1.e(rz1.e(this.a.hashCode() * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HingeInfo(bounds=");
        sb.append(this.a);
        sb.append(", isFlat=");
        sb.append(this.b);
        sb.append(", isVertical=");
        ll7.u(sb, this.c, ", isSeparating=", this.d, ", isOccluding=");
        return ll7.p(")", sb, this.e);
    }
}
