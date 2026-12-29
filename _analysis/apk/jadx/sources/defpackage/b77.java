package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b77 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ z17 E;

    public /* synthetic */ b77(z17 z17Var, byte b) {
        this.D = b;
        this.E = z17Var;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        z17 z17Var = this.E;
        ma5 ma5Var = (ma5) obj;
        switch (b) {
            case 0:
                ((pp7) z17Var).i((int) (ma5Var.a >> 32));
                break;
            case 1:
                ((pp7) z17Var).i((int) (ma5Var.a >> 32));
                break;
            default:
                ((pp7) z17Var).i((int) (ma5Var.a >> 32));
                break;
        }
        return oabVar;
    }
}
