package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vp5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ String E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ vp5(String str, sd4 sd4Var, sd4 sd4Var2, byte b) {
        this.D = b;
        this.E = str;
        this.F = sd4Var;
        this.G = sd4Var2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        sd4 sd4Var = this.G;
        sd4 sd4Var2 = this.F;
        String str = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return xp5.DeleteConfirmDialog$lambda$0(str, sd4Var2, sd4Var, ae2Var, iIntValue);
            case 1:
                return xp5.DeleteConfirmDialog$lambda$0$0(str, sd4Var2, sd4Var, ae2Var, iIntValue);
            default:
                return x1b.TvDeleteConfirmDialog$lambda$0(str, sd4Var2, sd4Var, ae2Var, iIntValue);
        }
    }
}
