package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class r17 extends cp2 {
    public final void g(b38 b38Var, int i) {
        float[] fArr = this.a;
        int i2 = i + 1;
        long jA = b38Var.a(fArr[i], fArr[i2]);
        fArr[i] = Float.intBitsToFloat((int) (jA >> 32));
        fArr[i2] = Float.intBitsToFloat((int) (jA & 4294967295L));
    }
}
