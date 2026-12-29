package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ub4 {
    public final byte[] a;
    public final lo4 b;

    public ub4(Object obj, lo4 lo4Var) {
        this.a = (byte[]) obj;
        this.b = lo4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub4)) {
            return false;
        }
        ub4 ub4Var = (ub4) obj;
        return this.a.equals(ub4Var.a) && this.b.equals(ub4Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + ((this.a.hashCode() - 635082297) * 31);
    }

    public final String toString() {
        return "FormPart(key=avatar, value=" + this.a + ", headers=" + this.b + ')';
    }
}
