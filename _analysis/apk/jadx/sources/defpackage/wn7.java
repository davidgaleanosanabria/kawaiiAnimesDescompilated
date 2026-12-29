package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class wn7 extends ts2 implements vn7 {
    public final dc4 H;
    public final String I;

    /* JADX WARN: Illegal instructions before constructor call */
    public wn7(ix6 ix6Var, dc4 dc4Var) {
        ix6Var.getClass();
        dc4Var.getClass();
        ha0 ha0Var = no4.E;
        ec4 ec4Var = dc4Var.a;
        super(ix6Var, ha0Var, ec4Var.c() ? ec4.e : ec4Var.g(), mx9.n);
        this.H = dc4Var;
        this.I = "package " + dc4Var + " of " + ix6Var;
    }

    @Override // defpackage.qs2
    public final Object B(us2 us2Var, Object obj) {
        return us2Var.A(this, obj);
    }

    @Override // defpackage.ts2, defpackage.ss2
    public mx9 d() {
        return mx9.n;
    }

    @Override // defpackage.ts2, defpackage.qs2
    /* JADX INFO: renamed from: i1, reason: merged with bridge method [inline-methods] */
    public final ix6 h() {
        qs2 qs2VarH = super.h();
        qs2VarH.getClass();
        return (ix6) qs2VarH;
    }

    @Override // defpackage.rs2
    public String toString() {
        return this.I;
    }
}
