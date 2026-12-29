package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class gg1 extends hg1 {
    public final ah1 a;
    public final mg1 b;

    public gg1(ah1 ah1Var, mg1 mg1Var) {
        this.a = ah1Var;
        this.b = mg1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gg1)) {
            return false;
        }
        gg1 gg1Var = (gg1) obj;
        return this.a.equals(gg1Var.a) && this.b == gg1Var.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Success(cachedFile=" + this.a + ", source=" + this.b + ')';
    }
}
