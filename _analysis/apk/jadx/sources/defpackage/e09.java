package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class e09 extends g09 {
    public final double h;
    public final pz4 i;

    public e09(double d, pz4 pz4Var) {
        pz4Var.getClass();
        this.h = d;
        this.i = pz4Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e09)) {
            return false;
        }
        e09 e09Var = (e09) obj;
        return Double.compare(this.h, e09Var.h) == 0 && vc5.c(this.i, e09Var.i);
    }

    public final int hashCode() {
        return Integer.hashCode(this.i.D) + (Double.hashCode(this.h) * 31);
    }

    public final String toString() {
        return "Failure(quality=" + this.h + ", failureStatusCode=" + this.i + ')';
    }
}
