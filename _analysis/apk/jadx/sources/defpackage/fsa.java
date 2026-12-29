package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fsa implements n48 {
    public final /* synthetic */ int D;

    public fsa(int i) {
        this.D = i;
    }

    @Override // defpackage.n48
    public final long k(long j, long j2, ia5 ia5Var, ny5 ny5Var) {
        int iD = ia5Var.a;
        int i = (int) (j2 >> 32);
        if (iD + i > ((int) (j >> 32))) {
            int i2 = ia5Var.c - i;
            iD = i2 < 0 ? iD + ((ia5Var.d() - i) / 2) : i2;
        }
        int i3 = ia5Var.b - ((int) (j2 & 4294967295L));
        int i4 = this.D;
        int i5 = i3 - i4;
        if (i5 < 0) {
            i5 = ia5Var.d + i4;
        }
        return (((long) iD) << 32) | (((long) i5) & 4294967295L);
    }
}
