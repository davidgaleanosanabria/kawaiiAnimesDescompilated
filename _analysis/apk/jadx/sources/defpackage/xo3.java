package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final class xo3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ yo3 E;

    public /* synthetic */ xo3(yo3 yo3Var, byte b) {
        this.D = b;
        this.E = yo3Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        ub7 ub7Var = ub7.I;
        yo3 yo3Var = this.E;
        switch (b) {
            case 0:
                p47 p47Var = (p47) obj;
                if (p47Var != null) {
                    return yo3Var.j(p47Var, yo3Var.i().b(p47Var, ub7Var));
                }
                yo3.h(8);
                throw null;
            default:
                p47 p47Var2 = (p47) obj;
                if (p47Var2 != null) {
                    return yo3Var.j(p47Var2, yo3Var.i().f(p47Var2, ub7Var));
                }
                yo3.h(4);
                throw null;
        }
    }
}
