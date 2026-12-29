package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class he2 implements vd4 {
    public final /* synthetic */ byte D;
    public final dc4 E;

    public /* synthetic */ he2(dc4 dc4Var, byte b) {
        this.D = b;
        this.E = dc4Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        dc4 dc4Var = this.E;
        switch (b) {
            case 0:
                ia0 ia0Var = (ia0) obj;
                ia0Var.getClass();
                return ia0Var.m(dc4Var);
            default:
                dc4 dc4Var2 = (dc4) obj;
                dc4Var2.getClass();
                return Boolean.valueOf(!dc4Var2.a.c() && dc4Var2.b().equals(dc4Var));
        }
    }
}
