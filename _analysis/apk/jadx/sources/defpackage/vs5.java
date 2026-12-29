package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class vs5 {
    public final ql5 a;

    public vs5(ql5 ql5Var) {
        ql5Var.getClass();
        this.a = ql5Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vs5) {
            return vc5.c(this.a, ((vs5) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d3b.u(this.a).getName();
    }
}
