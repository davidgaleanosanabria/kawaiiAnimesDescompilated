package defpackage;

import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lj46;", "Ldx6;", "Lm46;", "androidx.compose.foundation:foundation"}, k = 1, mv = {2, 2, 0}, xi = 48)
final class j46 extends dx6 {
    public final sd4 D;
    public final f46 E;
    public final sl7 F;
    public final boolean G;
    public final boolean H;

    public j46(sd4 sd4Var, f46 f46Var, sl7 sl7Var, boolean z, boolean z2) {
        this.D = sd4Var;
        this.E = f46Var;
        this.F = sl7Var;
        this.G = z;
        this.H = z2;
    }

    @Override // defpackage.dx6
    public final yw6 a() {
        return new m46(this.D, this.E, this.F, this.G, this.H);
    }

    @Override // defpackage.dx6
    public final void b(yw6 yw6Var) {
        m46 m46Var = (m46) yw6Var;
        m46Var.R = this.D;
        m46Var.S = this.E;
        sl7 sl7Var = m46Var.T;
        sl7 sl7Var2 = this.F;
        if (sl7Var != sl7Var2) {
            m46Var.T = sl7Var2;
            po2.H(m46Var);
        }
        boolean z = m46Var.U;
        boolean z2 = this.G;
        boolean z3 = this.H;
        if (z == z2 && m46Var.V == z3) {
            return;
        }
        m46Var.U = z2;
        m46Var.V = z3;
        m46Var.n1();
        po2.H(m46Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j46)) {
            return false;
        }
        j46 j46Var = (j46) obj;
        return this.D == j46Var.D && vc5.c(this.E, j46Var.E) && this.F == j46Var.F && this.G == j46Var.G && this.H == j46Var.H;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.H) + rz1.e((this.F.hashCode() + ((this.E.hashCode() + (this.D.hashCode() * 31)) * 31)) * 31, 31, this.G);
    }
}
