package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class q23 implements sd4 {
    public final /* synthetic */ byte D;
    public final s23 E;

    public /* synthetic */ q23(s23 s23Var, byte b) {
        this.D = b;
        this.E = s23Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        s23 s23Var = this.E;
        switch (b) {
            case 0:
                return s23Var.E(s23Var.E);
            default:
                return s23Var;
        }
    }
}
