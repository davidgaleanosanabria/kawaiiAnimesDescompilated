package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lab implements dtb {
    public final dtb a;
    public final dtb b;

    public lab(dtb dtbVar, dtb dtbVar2) {
        this.a = dtbVar;
        this.b = dtbVar2;
    }

    @Override // defpackage.dtb
    public final int a(q03 q03Var) {
        return Math.max(this.a.a(q03Var), this.b.a(q03Var));
    }

    @Override // defpackage.dtb
    public final int b(q03 q03Var, ny5 ny5Var) {
        return Math.max(this.a.b(q03Var, ny5Var), this.b.b(q03Var, ny5Var));
    }

    @Override // defpackage.dtb
    public final int c(q03 q03Var) {
        return Math.max(this.a.c(q03Var), this.b.c(q03Var));
    }

    @Override // defpackage.dtb
    public final int d(q03 q03Var, ny5 ny5Var) {
        return Math.max(this.a.d(q03Var, ny5Var), this.b.d(q03Var, ny5Var));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lab)) {
            return false;
        }
        lab labVar = (lab) obj;
        return vc5.c(labVar.a, this.a) && vc5.c(labVar.b, this.b);
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    public final String toString() {
        return "(" + this.a + " ∪ " + this.b + ")";
    }
}
