package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class gsa implements n48 {
    public final /* synthetic */ int D;

    public gsa(int i) {
        this.D = i;
    }

    @Override // defpackage.n48
    public final long k(long j, long j2, ia5 ia5Var, ny5 ny5Var) {
        int i = (int) (j2 >> 32);
        int iD = ((ia5Var.d() - i) / 2) + ia5Var.a;
        if (iD < 0) {
            iD = ia5Var.a;
        } else if (iD + i > ((int) (j >> 32))) {
            iD = ia5Var.c - i;
        }
        int i2 = ia5Var.b - ((int) (j2 & 4294967295L));
        int i3 = this.D;
        int i4 = i2 - i3;
        if (i4 < 0) {
            i4 = ia5Var.d + i3;
        }
        return (((long) iD) << 32) | (((long) i4) & 4294967295L);
    }
}
