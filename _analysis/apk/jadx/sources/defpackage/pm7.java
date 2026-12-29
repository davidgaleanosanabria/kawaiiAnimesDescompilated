package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pm7 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ boolean E;
    public final /* synthetic */ boolean F;
    public final /* synthetic */ a27 G;
    public final /* synthetic */ dga H;
    public final /* synthetic */ zk9 I;

    public /* synthetic */ pm7(boolean z, boolean z2, a27 a27Var, dga dgaVar, zk9 zk9Var, byte b) {
        this.D = b;
        this.E = z;
        this.F = z2;
        this.G = a27Var;
        this.H = dgaVar;
        this.I = zk9Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        switch (this.D) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                return um7.OutlinedTextField$lambda$10$0$0(this.E, this.F, this.G, this.H, this.I, (ae2) obj, iIntValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                return um7.OutlinedTextField$lambda$6$0$0(this.E, this.F, this.G, this.H, this.I, (ae2) obj, iIntValue2);
            default:
                int iIntValue3 = ((Integer) obj2).intValue();
                return um7.OutlinedTextField$lambda$2$0(this.E, this.F, this.G, this.H, this.I, (ae2) obj, iIntValue3);
        }
    }
}
