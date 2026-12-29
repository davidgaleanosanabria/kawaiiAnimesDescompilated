package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class s05 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ vd4 F;
    public final /* synthetic */ zw6 G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ c15 I;
    public final /* synthetic */ n51 J;
    public final /* synthetic */ a27 K;
    public final /* synthetic */ ge4 L;
    public final /* synthetic */ int M;
    public final /* synthetic */ Object N;

    public /* synthetic */ s05(boolean z, vd4 vd4Var, zw6 zw6Var, boolean z2, Object obj, c15 c15Var, n51 n51Var, a27 a27Var, ge4 ge4Var, int i, byte b) {
        this.D = b;
        this.E = z;
        this.F = vd4Var;
        this.G = zw6Var;
        this.H = z2;
        this.N = obj;
        this.I = c15Var;
        this.J = n51Var;
        this.K = a27Var;
        this.L = ge4Var;
        this.M = i;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        Object obj3 = this.N;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                v05.g(this.E, this.F, this.G, this.H, (zk9) obj3, this.I, this.J, this.K, this.L, (ae2) obj, this.M);
                break;
            default:
                ((Integer) obj2).getClass();
                v05.h(this.E, this.F, this.G, this.H, (d15) obj3, this.I, this.J, this.K, this.L, (ae2) obj, this.M);
                break;
        }
        return oabVar;
    }
}
