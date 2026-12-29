package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class a76 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ub6 E;
    public final /* synthetic */ String F;

    public /* synthetic */ a76(ub6 ub6Var, String str, byte b) {
        this.D = b;
        this.E = ub6Var;
        this.F = str;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        String str = this.F;
        ub6 ub6Var = this.E;
        switch (b) {
            case 0:
                ub6Var.onClick(str);
                break;
            case 1:
                ub6Var.onStart(str);
                break;
            case 2:
                ub6Var.onLeftApplication(str);
                break;
            default:
                ub6Var.onRewarded(str);
                break;
        }
        return oabVar;
    }
}
