package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r9a implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ zw6 E;
    public final /* synthetic */ a27 F;
    public final /* synthetic */ zk9 G;
    public final /* synthetic */ long H;
    public final /* synthetic */ float I;
    public final /* synthetic */ n51 J;
    public final /* synthetic */ boolean K;
    public final /* synthetic */ boolean L;
    public final /* synthetic */ float M;
    public final /* synthetic */ ge4 N;
    public final /* synthetic */ he4 O;

    public /* synthetic */ r9a(zw6 zw6Var, a27 a27Var, zk9 zk9Var, long j, float f, n51 n51Var, boolean z, boolean z2, he4 he4Var, float f2, ge4 ge4Var, byte b) {
        this.D = b;
        this.E = zw6Var;
        this.F = a27Var;
        this.G = zk9Var;
        this.H = j;
        this.I = f;
        this.J = n51Var;
        this.K = z;
        this.L = z2;
        this.O = he4Var;
        this.M = f2;
        this.N = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return z9a.Surface_d85dljk$lambda$1(this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (sd4) this.O, this.M, this.N, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return z9a.Surface_d85dljk$lambda$3(this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, (vd4) this.O, this.M, this.N, (ae2) obj, iIntValue2);
        }
    }
}
