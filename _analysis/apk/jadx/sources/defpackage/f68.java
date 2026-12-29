package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f68 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ h37 G;

    public /* synthetic */ f68(boolean z, sd4 sd4Var, h37 h37Var, byte b) {
        this.D = b;
        this.E = z;
        this.F = sd4Var;
        this.G = h37Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.G;
        sd4 sd4Var = this.F;
        boolean z = this.E;
        switch (b) {
            case 0:
                if (!z) {
                    sd4Var.invoke();
                } else {
                    h37Var.setValue(null);
                }
                break;
            default:
                if (!z) {
                    sd4Var.invoke();
                } else {
                    h37Var.setValue(null);
                }
                break;
        }
        return oabVar;
    }
}
