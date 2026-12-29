package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rg implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ q03 E;

    public /* synthetic */ rg(q03 q03Var, byte b) {
        this.D = b;
        this.E = q03Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        q03 q03Var = this.E;
        switch (b) {
            case 0:
                return Float.valueOf(q03Var.s0(125.0f));
            default:
                return new zg7(((long) Float.floatToRawIntBits((q03Var.G0(80.0f) - q03Var.G0(56.0f)) / 2.0f)) << 32);
        }
    }
}
