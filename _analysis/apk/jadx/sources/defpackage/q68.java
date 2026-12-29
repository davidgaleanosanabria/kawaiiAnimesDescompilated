package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q68 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ yq0 E;

    public /* synthetic */ q68(yq0 yq0Var, byte b) {
        this.D = b;
        this.E = yq0Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        yq0 yq0Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return r68.PremiumDeviceLimitDialog$lambda$6(yq0Var, ae2Var, iIntValue);
            case 1:
                return x68.PremiumLoginDialog$lambda$6(yq0Var, ae2Var, iIntValue);
            default:
                return x68.PremiumLoginDialog$lambda$7(yq0Var, ae2Var, iIntValue);
        }
    }
}
