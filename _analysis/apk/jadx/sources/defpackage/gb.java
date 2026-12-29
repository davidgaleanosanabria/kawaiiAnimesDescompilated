package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gb implements dtb {
    public final q96 a;
    public final s24 b;

    public gb(q96 q96Var, s24 s24Var) {
        this.a = q96Var;
        this.b = s24Var;
    }

    @Override // defpackage.dtb
    public final int a(q03 q03Var) {
        return q03Var.G0(0.0f) + this.a.a(q03Var);
    }

    @Override // defpackage.dtb
    public final int b(q03 q03Var, ny5 ny5Var) {
        return q03Var.G0(0.0f) + this.a.b(q03Var, ny5Var);
    }

    @Override // defpackage.dtb
    public final int c(q03 q03Var) {
        return q03Var.G0(this.b.a) + this.a.c(q03Var);
    }

    @Override // defpackage.dtb
    public final int d(q03 q03Var, ny5 ny5Var) {
        return q03Var.G0(0.0f) + this.a.d(q03Var, ny5Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gb)) {
            return false;
        }
        gb gbVar = (gb) obj;
        return gbVar.a.equals(this.a) && gbVar.b.equals(this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " + " + this.b + ")";
    }
}
