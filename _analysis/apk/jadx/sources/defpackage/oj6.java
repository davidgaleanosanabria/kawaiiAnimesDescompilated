package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oj6 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ pj6 E;

    public /* synthetic */ oj6(pj6 pj6Var, byte b) {
        this.D = b;
        this.E = pj6Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        pj6 pj6Var = this.E;
        switch (b) {
            case 0:
                my5 my5Var = (my5) pj6Var.d0.getValue();
                return new zg7(my5Var != null ? my5Var.T(0L) : 9205357640488583168L);
            case 1:
                pj6Var.p1();
                return oab.a;
            default:
                return new zg7(pj6Var.f0);
        }
    }
}
