package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p68 implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ yq0 E;
    public final /* synthetic */ q94 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ p68(yq0 yq0Var, q94 q94Var, sd4 sd4Var) {
        this.E = yq0Var;
        this.F = q94Var;
        this.G = sd4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        sd4 sd4Var = this.G;
        q94 q94Var = this.F;
        yq0 yq0Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return r68.PremiumDeviceLimitDialog$lambda$5(q94Var, yq0Var, sd4Var, ae2Var, iIntValue);
            default:
                return x68.PremiumLoginDialog$lambda$5(yq0Var, q94Var, sd4Var, ae2Var, iIntValue);
        }
    }

    public /* synthetic */ p68(q94 q94Var, yq0 yq0Var, sd4 sd4Var) {
        this.F = q94Var;
        this.E = yq0Var;
        this.G = sd4Var;
    }
}
