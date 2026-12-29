package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ip5 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ ip5(sd4 sd4Var, h37 h37Var, byte b) {
        this.D = b;
        this.E = sd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        h37 h37Var = this.F;
        sd4 sd4Var = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return rp5.SharedKawaiiPointsScreen$lambda$6$0(sd4Var, h37Var, ae2Var, iIntValue);
            default:
                return lc8.ProfileContent$lambda$9(sd4Var, h37Var, ae2Var, iIntValue);
        }
    }
}
