package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class mg implements xt6 {
    public final f31 a;
    public final f31 b;

    public mg(f31 f31Var, f31 f31Var2) {
        this.a = f31Var;
        this.b = f31Var2;
    }

    @Override // defpackage.xt6
    public final int a(ia5 ia5Var, long j, int i) {
        int iA = this.b.a(0, ia5Var.b());
        return ia5Var.b + iA + (-this.a.a(0, i));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mg)) {
            return false;
        }
        mg mgVar = (mg) obj;
        return this.a.equals(mgVar.a) && this.b.equals(mgVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (Float.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Vertical(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ")";
    }
}
