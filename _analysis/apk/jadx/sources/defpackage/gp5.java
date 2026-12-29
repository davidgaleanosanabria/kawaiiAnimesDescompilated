package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gp5 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;

    public /* synthetic */ gp5(boolean z, boolean z2, byte b) {
        this.D = b;
        this.E = z;
        this.F = z2;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        q19 q19Var = (q19) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return rp5.EarnPointSection$lambda$0$0$0(this.E, this.F, q19Var, ae2Var, iIntValue);
            default:
                return lc8.EditProfileDialog$lambda$13$1(this.E, this.F, q19Var, ae2Var, iIntValue);
        }
    }
}
