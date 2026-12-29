package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class b44 extends v1 {
    public final v1 E;
    public final v1 F;
    public final boolean G;

    public b44(v1 v1Var, v1 v1Var2, boolean z, sd4 sd4Var) {
        super(sd4Var);
        this.E = v1Var;
        this.F = v1Var2;
        this.G = z;
    }

    @Override // defpackage.v1
    public final v1 A() {
        return this.E;
    }

    @Override // defpackage.v1
    public final v1 B(boolean z) {
        v1 v1VarB = this.E.B(z);
        v1 v1VarB2 = this.F.B(z);
        return v1VarB.equals(v1VarB2) ? v1VarB : new b44(v1VarB, v1VarB2, this.G, null);
    }

    @Override // defpackage.v1
    public final v1 C(boolean z) {
        v1 v1VarC = this.E.C(z);
        v1 v1VarC2 = this.F.C(z);
        return v1VarC.equals(v1VarC2) ? v1VarC : new b44(v1VarC, v1VarC2, this.G, null);
    }

    @Override // defpackage.v1
    public final v1 D() {
        return this.F;
    }

    @Override // defpackage.v1
    public final ln5 c() {
        return null;
    }

    @Override // defpackage.ml5
    public final List getAnnotations() {
        return this.E.getAnnotations();
    }

    @Override // defpackage.ln5
    public final boolean k() {
        return this.E.k();
    }

    @Override // defpackage.v1
    public final ql5 n() {
        return this.E.n();
    }

    @Override // defpackage.v1
    public final boolean r() {
        return false;
    }

    @Override // defpackage.ln5
    public final List t() {
        return this.E.t();
    }

    @Override // defpackage.ln5
    public final gm5 u() {
        return this.E.u();
    }

    @Override // defpackage.v1
    public final boolean v() {
        return false;
    }

    @Override // defpackage.v1
    public final boolean w() {
        return this.G;
    }

    @Override // defpackage.v1
    public final boolean z() {
        return false;
    }
}
