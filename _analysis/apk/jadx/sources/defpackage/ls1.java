package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ls1 implements ge4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ float E;
    public final /* synthetic */ zk9 F;
    public final /* synthetic */ ge4 G;

    public /* synthetic */ ls1(float f, zk9 zk9Var, ge4 ge4Var, byte b) {
        this.D = b;
        this.E = f;
        this.F = zk9Var;
        this.G = ge4Var;
    }

    @Override // defpackage.ge4
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.D;
        ge4 ge4Var = this.G;
        zk9 zk9Var = this.F;
        float f = this.E;
        ae2 ae2Var = (ae2) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (b) {
            case 0:
                return ht1.InputChip$lambda$0(f, zk9Var, ge4Var, ae2Var, iIntValue);
            case 1:
                return ht1.InputChip$lambda$2(f, zk9Var, ge4Var, ae2Var, iIntValue);
            default:
                return ht1.InputChip$lambda$4(f, zk9Var, ge4Var, ae2Var, iIntValue);
        }
    }
}
