package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rb8 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ f35 E;
    public final /* synthetic */ String F;
    public final /* synthetic */ long G;
    public final /* synthetic */ sd4 H;
    public final /* synthetic */ zw6 I;
    public final /* synthetic */ int J;
    public final /* synthetic */ int K;

    public /* synthetic */ rb8(f35 f35Var, String str, long j, sd4 sd4Var, zw6 zw6Var, int i, int i2, byte b) {
        this.D = b;
        this.E = f35Var;
        this.F = str;
        this.G = j;
        this.H = sd4Var;
        this.I = zw6Var;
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
                lc8.A(this.E, this.F, this.G, this.H, this.I, (ae2) obj, this.J, this.K);
                break;
            default:
                ((Integer) obj2).getClass();
                u0b.n(this.E, this.F, this.G, this.H, this.I, (ae2) obj, this.J, this.K);
                break;
        }
        return oabVar;
    }
}
