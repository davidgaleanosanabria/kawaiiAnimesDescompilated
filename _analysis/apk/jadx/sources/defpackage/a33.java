package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class a33 implements vd4 {
    public final /* synthetic */ byte D;
    public final b33 E;

    public /* synthetic */ a33(b33 b33Var, byte b) {
        this.D = b;
        this.E = b33Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        b33 b33Var = this.E;
        switch (b) {
            case 0:
                e7b e7bVar = (e7b) obj;
                e7bVar.getClass();
                if (e7bVar.c()) {
                    return "*";
                }
                bw5 bw5VarB = e7bVar.b();
                bw5VarB.getClass();
                String strX = b33Var.X(bw5VarB);
                if (e7bVar.a() == vjb.INVARIANT) {
                    return strX;
                }
                return e7bVar.a() + ' ' + strX;
            default:
                bw5 bw5Var = (bw5) obj;
                bw5Var.getClass();
                return b33Var.X(bw5Var);
        }
    }
}
