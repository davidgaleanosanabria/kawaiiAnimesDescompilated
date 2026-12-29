package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lg implements wt6 {
    public final e31 a;
    public final e31 b;

    public lg(e31 e31Var, e31 e31Var2) {
        this.a = e31Var;
        this.b = e31Var2;
    }

    @Override // defpackage.wt6
    public final int a(ia5 ia5Var, long j, int i, ny5 ny5Var) {
        int iA = this.b.a(0, ia5Var.d(), ny5Var);
        return ia5Var.a + iA + (-this.a.a(0, i, ny5Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lg)) {
            return false;
        }
        lg lgVar = (lg) obj;
        return this.a.equals(lgVar.a) && this.b.equals(lgVar.b);
    }

    public final int hashCode() {
        return Float.hashCode(this.b.a) + (Float.hashCode(this.a.a) * 31);
    }

    public final String toString() {
        return "Horizontal(menuAlignment=" + this.a + ", anchorAlignment=" + this.b + ")";
    }
}
