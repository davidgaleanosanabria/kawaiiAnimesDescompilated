package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l97 implements ge4 {
    public final /* synthetic */ byte D = 1;
    public final /* synthetic */ String E;
    public final /* synthetic */ t97 F;
    public final /* synthetic */ ge4 G;

    public /* synthetic */ l97(t97 t97Var, String str, ge4 ge4Var) {
        this.F = t97Var;
        this.E = str;
        this.G = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return s97.NavigationSuiteScaffold_oDdo8iI$lambda$0$1(this.F, this.E, this.G, ae2Var, iIntValue);
            default:
                return s97.NavigationSuiteScaffold_LDyHd3E$lambda$0$1(this.E, this.F, this.G, ae2Var, iIntValue);
        }
    }

    public /* synthetic */ l97(String str, t97 t97Var, ge4 ge4Var) {
        this.E = str;
        this.F = t97Var;
        this.G = ge4Var;
    }
}
