package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wv3 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ vd4 E;
    public final /* synthetic */ tv3 F;

    public /* synthetic */ wv3(vd4 vd4Var, tv3 tv3Var, byte b) {
        this.D = b;
        this.E = vd4Var;
        this.F = tv3Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        tv3 tv3Var = this.F;
        vd4 vd4Var = this.E;
        n60 n60Var = (n60) obj;
        ae2 ae2Var = (ae2) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        switch (b) {
            case 0:
                return cw3.SharedExploreScreen$lambda$5$20(vd4Var, tv3Var, n60Var, ae2Var, iIntValue);
            case 1:
                return tya.TvAnimeListScreen$lambda$6$6(vd4Var, tv3Var, n60Var, ae2Var, iIntValue);
            default:
                return o0b.TvDirectoryScreen$lambda$4$15(vd4Var, tv3Var, n60Var, ae2Var, iIntValue);
        }
    }
}
