package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sl1 implements ge4 {
    public final /* synthetic */ byte D = 0;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ int G;
    public final /* synthetic */ boolean H;
    public final /* synthetic */ int I;
    public final /* synthetic */ Object J;
    public final /* synthetic */ Object K;
    public final /* synthetic */ Object L;

    public /* synthetic */ sl1(ml1 ml1Var, boolean z, vd4 vd4Var, boolean z2, boolean z3, ru1 ru1Var, int i, int i2) {
        this.J = ml1Var;
        this.E = z;
        this.K = vd4Var;
        this.F = z2;
        this.H = z3;
        this.L = ru1Var;
        this.G = i;
        this.I = i2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        oab oabVar = oab.a;
        Object obj3 = this.L;
        Object obj4 = this.K;
        Object obj5 = this.J;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wl1.e((ml1) obj5, this.E, (vd4) obj4, this.F, this.H, (ru1) obj3, (ae2) obj, this.G, this.I);
                break;
            default:
                ((Integer) obj2).getClass();
                rp5.r(this.E, this.F, this.G, this.H, (Integer) obj5, (Integer) obj4, (sd4) obj3, (ae2) obj, this.I);
                break;
        }
        return oabVar;
    }

    public /* synthetic */ sl1(boolean z, boolean z2, int i, boolean z3, Integer num, Integer num2, sd4 sd4Var, int i2) {
        this.E = z;
        this.F = z2;
        this.G = i;
        this.H = z3;
        this.J = num;
        this.K = num2;
        this.L = sd4Var;
        this.I = i2;
    }
}
