package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l68 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ yq0 E;

    public /* synthetic */ l68(yq0 yq0Var, byte b) {
        this.D = b;
        this.E = yq0Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        yq0 yq0Var = this.E;
        q19 q19Var = (q19) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return r68.PremiumDeviceLimitDialog$lambda$4$0(yq0Var, q19Var, ae2Var, iIntValue);
            default:
                return x68.PremiumLoginDialog$lambda$4$0(yq0Var, q19Var, ae2Var, iIntValue);
        }
    }
}
