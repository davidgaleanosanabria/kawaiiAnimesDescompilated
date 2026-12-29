package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xya implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ String F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ xya(boolean z, String str, sd4 sd4Var, byte b) {
        this.D = b;
        this.E = z;
        this.F = str;
        this.G = sd4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return yya.TvApp$lambda$2$0(this.E, this.F, this.G, ae2Var, iIntValue);
            default:
                return yya.TvApp$lambda$2(this.E, this.F, this.G, ae2Var, iIntValue);
        }
    }
}
