package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ux5 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ sd4 E;
    public final /* synthetic */ h37 F;

    public /* synthetic */ ux5(sd4 sd4Var, h37 h37Var, byte b) {
        this.D = b;
        this.E = sd4Var;
        this.F = h37Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        h37 h37Var = this.F;
        sd4 sd4Var = this.E;
        switch (b) {
            case 0:
                wx5.s(h37Var, false);
                sd4Var.invoke();
                break;
            case 1:
                h37Var.setValue(Boolean.FALSE);
                sd4Var.invoke();
                break;
            case 2:
                h37Var.setValue("");
                sd4Var.invoke();
                break;
            case 3:
                h37Var.setValue(new i14());
                sd4Var.invoke();
                break;
            default:
                h37Var.setValue(new i14());
                sd4Var.invoke();
                break;
        }
        return oabVar;
    }
}
