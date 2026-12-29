package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class sb9 implements ug1 {
    public final zb3 D;
    public final long E;
    public final int F;
    public long G;
    public int H;

    public sb9(zb3 zb3Var, long j, int i, long j2, int i2) {
        this.D = zb3Var;
        this.E = j;
        this.F = i;
        this.G = j2;
        this.H = i2;
    }

    @Override // defpackage.ug1
    public final void a(long j, long j2, long j3) {
        long j4 = this.G + j3;
        this.G = j4;
        this.D.b(this.E, j4, b());
    }

    public final float b() {
        long j = this.E;
        if (j != -1 && j != 0) {
            return iib.Q(this.G, j);
        }
        int i = this.F;
        if (i != 0) {
            return iib.Q(this.H, i);
        }
        return -1.0f;
    }
}
