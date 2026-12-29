package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ua implements b38 {
    public static final ua F = new ua(new float[]{0.8951f, -0.7502f, 0.0389f, 0.2664f, 1.7135f, -0.0685f, -0.1614f, 0.0367f, 1.0296f}, 0);
    public final /* synthetic */ byte D;
    public final float[] E;

    public /* synthetic */ ua(float[] fArr, byte b) {
        this.D = b;
        this.E = fArr;
    }

    @Override // defpackage.b38
    public final long a(float f, float f2) {
        long jB = qm6.b((((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), this.E);
        return t44.a(Float.intBitsToFloat((int) (jB >> 32)), Float.intBitsToFloat((int) (jB & 4294967295L)));
    }

    public final String toString() {
        switch (this.D) {
            case 0:
                return "Bradford";
            default:
                return super.toString();
        }
    }
}
