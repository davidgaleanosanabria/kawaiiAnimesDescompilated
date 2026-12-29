package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z67 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ r14 G;
    public final /* synthetic */ ge4 H;
    public final /* synthetic */ boolean I;
    public final /* synthetic */ ge4 J;
    public final /* synthetic */ Object K;

    public /* synthetic */ z67(Object obj, boolean z, boolean z2, r14 r14Var, ge4 ge4Var, boolean z3, ge4 ge4Var2, byte b) {
        this.D = b;
        this.K = obj;
        this.E = z;
        this.F = z2;
        this.G = r14Var;
        this.H = ge4Var;
        this.I = z3;
        this.J = ge4Var2;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return d77.NavigationBarItem$lambda$1((t67) this.K, this.E, this.F, this.G, this.H, this.I, this.J, (ae2) obj, iIntValue);
            default:
                int iIntValue2 = ((Integer) obj2).intValue();
                return e97.NavigationRailItem$lambda$1((c97) this.K, this.E, this.F, this.G, this.H, this.I, this.J, (ae2) obj, iIntValue2);
        }
    }
}
