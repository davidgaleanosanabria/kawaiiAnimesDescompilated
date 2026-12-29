package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class esa implements n48 {
    public final /* synthetic */ int D;

    public esa(int i) {
        this.D = i;
    }

    @Override // defpackage.n48
    public final long k(long j, long j2, ia5 ia5Var, ny5 ny5Var) {
        int iD = ((ia5Var.d() - ((int) (j2 >> 32))) / 2) + ia5Var.a;
        int i = ia5Var.b - ((int) (j2 & 4294967295L));
        int i2 = this.D;
        int i3 = i - i2;
        if (i3 < 0) {
            i3 = ia5Var.d + i2;
        }
        return (((long) iD) << 32) | (((long) i3) & 4294967295L);
    }
}
