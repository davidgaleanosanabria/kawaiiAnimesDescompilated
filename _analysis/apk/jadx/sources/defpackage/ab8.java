package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ab8 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ la8 E;
    public final /* synthetic */ sd4 F;
    public final /* synthetic */ int G;

    public /* synthetic */ ab8(la8 la8Var, sd4 sd4Var, int i, byte b) {
        this.D = b;
        this.E = la8Var;
        this.F = sd4Var;
        this.G = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        int i = this.G;
        sd4 sd4Var = this.F;
        la8 la8Var = this.E;
        ae2 ae2Var = (ae2) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                cb8.d(la8Var, sd4Var, ae2Var, i);
                break;
            default:
                lc8.C(la8Var, sd4Var, ae2Var, i);
                break;
        }
        return oabVar;
    }
}
