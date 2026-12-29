package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h93 implements vd4 {
    public final /* synthetic */ byte D;
    public final /* synthetic */ float E;
    public final /* synthetic */ long F;

    public /* synthetic */ h93(float f, long j, byte b) {
        this.D = b;
        this.E = f;
        this.F = j;
    }

    @Override // defpackage.vd4
    public final Object invoke(Object obj) {
        byte b = this.D;
        oab oabVar = oab.a;
        float f = this.E;
        switch (b) {
            case 0:
                zg3 zg3Var = (zg3) obj;
                float fS0 = zg3Var.s0(f);
                long jFloatToRawIntBits = ((long) Float.floatToRawIntBits(zg3Var.s0(f) / 2.0f)) << 32;
                float fS1 = zg3Var.s0(f) / 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (zg3Var.g() & 4294967295L));
                zg3.E0(zg3Var, this.F, jFloatToRawIntBits, (((long) Float.floatToRawIntBits(fS1)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), fS0, 0, 496);
                break;
            default:
                zg3 zg3Var2 = (zg3) obj;
                float fS2 = zg3Var2.s0(f);
                long jFloatToRawIntBits2 = ((long) Float.floatToRawIntBits(zg3Var2.s0(f) / 2.0f)) & 4294967295L;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zg3Var2.g() >> 32));
                float fS3 = zg3Var2.s0(f) / 2.0f;
                zg3.E0(zg3Var2, this.F, jFloatToRawIntBits2, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(fS3)) & 4294967295L), fS2, 0, 496);
                break;
        }
        return oabVar;
    }
}
