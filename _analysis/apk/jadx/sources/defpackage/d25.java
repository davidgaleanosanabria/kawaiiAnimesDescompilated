package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class d25 implements uy3 {
    public final v15 a;
    public final boolean b;
    public final oq2 c;

    public d25(v15 v15Var, boolean z, oq2 oq2Var) {
        this.a = v15Var;
        this.b = z;
        this.c = oq2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d25)) {
            return false;
        }
        d25 d25Var = (d25) obj;
        return this.a.equals(d25Var.a) && this.b == d25Var.b && this.c == d25Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + rz1.e(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "ImageFetchResult(image=" + this.a + ", isSampled=" + this.b + ", dataSource=" + this.c + ")";
    }
}
