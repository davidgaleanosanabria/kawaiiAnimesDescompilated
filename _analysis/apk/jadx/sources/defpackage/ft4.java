package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ft4 {
    public final ge4 a;
    public final /* synthetic */ byte b;

    public ft4(ge4 ge4Var, byte b) {
        this.b = b;
        this.a = ge4Var;
    }

    public final float a(float f, my5 my5Var, my5 my5Var2) {
        switch (this.b) {
            case 0:
                return Float.intBitsToFloat((int) (my5Var2.O(my5Var, (((long) Float.floatToRawIntBits(((int) (my5Var.p() >> 32)) / 2.0f)) << 32) | (((long) Float.floatToRawIntBits(f)) & 4294967295L)) & 4294967295L));
            default:
                return Float.intBitsToFloat((int) (my5Var2.O(my5Var, (((long) Float.floatToRawIntBits(f)) << 32) | (((long) Float.floatToRawIntBits(((int) (my5Var.p() & 4294967295L)) / 2.0f)) & 4294967295L)) >> 32));
        }
    }
}
