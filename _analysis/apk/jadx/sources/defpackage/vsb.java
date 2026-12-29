package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vsb implements wt6 {
    public final c31 a;

    public vsb(c31 c31Var) {
        this.a = c31Var;
    }

    @Override // defpackage.wt6
    public final int a(ia5 ia5Var, long j, int i, ny5 ny5Var) {
        return this.a.a(i, (int) (j >> 32), ny5Var);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof vsb) && this.a.equals(((vsb) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    public final String toString() {
        return "Horizontal(alignment=" + this.a + ")";
    }
}
