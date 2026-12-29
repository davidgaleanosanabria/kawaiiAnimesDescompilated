package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class es3 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ os3 E;
    public final /* synthetic */ uk3 F;

    public /* synthetic */ es3(os3 os3Var, uk3 uk3Var, byte b) {
        this.D = b;
        this.E = os3Var;
        this.F = uk3Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        boolean zD;
        byte b = this.D;
        uk3 uk3Var = this.F;
        os3 os3Var = this.E;
        switch (b) {
            case 0:
                ac7 ac7Var = (ac7) obj;
                ac7Var.getClass();
                zD = os3Var.d(uk3Var, ac7Var);
                break;
            default:
                uk3 uk3Var2 = (uk3) obj;
                uk3Var2.getClass();
                zD = os3Var.b(uk3Var, uk3Var2);
                break;
        }
        return Boolean.valueOf(zD);
    }
}
