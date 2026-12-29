package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vw implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ ox7 E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ sd4 G;

    public /* synthetic */ vw(ox7 ox7Var, sd4 sd4Var, sd4 sd4Var2, byte b) {
        this.D = b;
        this.E = ox7Var;
        this.F = sd4Var;
        this.G = sd4Var2;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        oab oabVar = oab.a;
        sd4 sd4Var = this.G;
        sd4 sd4Var2 = this.F;
        ox7 ox7Var = this.E;
        switch (b) {
            case 0:
                if (!ox7Var.a) {
                    sd4Var.invoke();
                } else {
                    sd4Var2.invoke();
                }
                break;
            default:
                if (!ox7Var.a) {
                    sd4Var.invoke();
                } else {
                    sd4Var2.invoke();
                }
                break;
        }
        return oabVar;
    }
}
