package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class g26 implements vd4 {
    public final /* synthetic */ byte D;
    public final h26 E;

    public /* synthetic */ g26(h26 h26Var, byte b) {
        this.D = b;
        this.E = h26Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        h26 h26Var = this.E;
        p47 p47Var = (p47) obj;
        switch (b) {
            case 0:
                p47Var.getClass();
                return h26Var.N(p47Var);
            default:
                p47Var.getClass();
                return h26Var.O(p47Var);
        }
    }
}
