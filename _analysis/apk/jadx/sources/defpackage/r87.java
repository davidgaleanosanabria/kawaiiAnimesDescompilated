package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r87 implements sd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ q03 E;
    public final /* synthetic */ float F;
    public final /* synthetic */ z17 G;

    public /* synthetic */ r87(q03 q03Var, float f, z17 z17Var, byte b) {
        this.D = b;
        this.E = q03Var;
        this.F = f;
        this.G = z17Var;
    }

    @Override // defpackage.sd4
    public final Object invoke() {
        byte b = this.D;
        z17 z17Var = this.G;
        float f = this.F;
        q03 q03Var = this.E;
        switch (b) {
            case 0:
                return new zg7((((long) Float.floatToRawIntBits((((pp7) z17Var).g() - q03Var.G0(f)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(q03Var.s0(12.0f))) & 4294967295L));
            default:
                return new zg7((((long) Float.floatToRawIntBits((((pp7) z17Var).g() - q03Var.G0(f)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(q03Var.s0(12.0f))) & 4294967295L));
        }
    }
}
