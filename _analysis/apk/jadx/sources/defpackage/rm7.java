package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rm7 implements ie4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ job G;
    public final /* synthetic */ a27 H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ ge4 J;
    public final /* synthetic */ ge4 K;
    public final /* synthetic */ ge4 L;
    public final /* synthetic */ ge4 M;
    public final /* synthetic */ ge4 N;
    public final /* synthetic */ ge4 O;
    public final /* synthetic */ ge4 P;
    public final /* synthetic */ dga Q;
    public final /* synthetic */ zk9 R;
    public final /* synthetic */ Object S;

    public /* synthetic */ rm7(Object obj, boolean z, boolean z2, job jobVar, a27 a27Var, boolean z3, ge4 ge4Var, ge4 ge4Var2, ge4 ge4Var3, ge4 ge4Var4, ge4 ge4Var5, ge4 ge4Var6, ge4 ge4Var7, dga dgaVar, zk9 zk9Var, byte b) {
        this.D = b;
        this.S = obj;
        this.E = z;
        this.F = z2;
        this.G = jobVar;
        this.H = a27Var;
        this.I = z3;
        this.J = ge4Var;
        this.K = ge4Var2;
        this.L = ge4Var3;
        this.M = ge4Var4;
        this.N = ge4Var5;
        this.O = ge4Var6;
        this.P = ge4Var7;
        this.Q = dgaVar;
        this.R = zk9Var;
    }

    @Override // defpackage.ie4
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.D;
        Object obj4 = this.S;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj3).intValue();
                return um7.OutlinedTextField$lambda$6$0((String) obj4, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, (ge4) obj, (ae2) obj2, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj3).intValue();
                return um7.OutlinedTextField$lambda$10$0((eka) obj4, this.E, this.F, this.G, this.H, this.I, this.J, this.K, this.L, this.M, this.N, this.O, this.P, this.Q, this.R, (ge4) obj, (ae2) obj2, iIntValue2);
        }
    }
}
