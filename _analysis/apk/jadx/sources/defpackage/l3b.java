package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l3b implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ String E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ sd4 G;
    public final /* synthetic */ zw6 H;
    public final /* synthetic */ q94 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ int K;

    public /* synthetic */ l3b(String str, sd4 sd4Var, zw6 zw6Var, boolean z, q94 q94Var, int i, int i2) {
        this.E = str;
        this.G = sd4Var;
        this.H = zw6Var;
        this.F = z;
        this.I = q94Var;
        this.J = i;
        this.K = i2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                m3b.h(this.E, this.G, this.H, this.F, this.I, (ae2) obj, this.J, this.K);
                break;
            default:
                ((Integer) obj2).getClass();
                m3b.i(this.E, this.G, this.H, this.F, this.I, (ae2) obj, this.J, this.K);
                break;
        }
        return oabVar;
    }

    public /* synthetic */ l3b(String str, boolean z, sd4 sd4Var, zw6 zw6Var, q94 q94Var, int i, int i2) {
        this.E = str;
        this.F = z;
        this.G = sd4Var;
        this.H = zw6Var;
        this.I = q94Var;
        this.J = i;
        this.K = i2;
    }
}
