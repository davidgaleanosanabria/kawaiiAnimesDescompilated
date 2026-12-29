package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wsb implements xt6 {
    public final f31 a;

    public wsb(f31 f31Var) {
        this.a = f31Var;
    }

    @Override // defpackage.xt6
    public final int a(ia5 ia5Var, long j, int i) {
        return this.a.a(i, (int) (j & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof wsb) && this.a.equals(((wsb) obj).a);
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.a.a);
    }

    public final String toString() {
        return "Vertical(alignment=" + this.a + ")";
    }
}
