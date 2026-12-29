package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec1 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ wb1 E;
    public final /* synthetic */ wb1 F;

    public /* synthetic */ ec1(wb1 wb1Var, wb1 wb1Var2, byte b) {
        this.D = b;
        this.E = wb1Var;
        this.F = wb1Var2;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        wb1 wb1Var = this.F;
        wb1 wb1Var2 = this.E;
        Throwable th = (Throwable) obj;
        switch (b) {
            case 0:
                if (th != null) {
                    wb1Var2.a(th);
                    wb1Var.a(th);
                }
                break;
            default:
                if (th != null) {
                    wb1Var2.a(th);
                    wb1Var.a(th);
                }
                break;
        }
        return oabVar;
    }
}
