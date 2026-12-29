package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fu7 {
    public int D;
    public int E;
    public long F = 0;
    public long G = yg2.b(0, 0, 0, 0, 15);
    public long H = 0;

    public Object I() {
        return null;
    }

    public abstract int Z(lf lfVar);

    public int g0() {
        return (int) (this.F & 4294967295L);
    }

    public int h0() {
        return (int) (this.F >> 32);
    }

    public final void l0() {
        this.D = uc5.k((int) (this.F >> 32), xg2.j(this.G), xg2.h(this.G));
        int iK = uc5.k((int) (this.F & 4294967295L), xg2.i(this.G), xg2.g(this.G));
        this.E = iK;
        int i = this.D;
        long j = this.F;
        this.H = (((long) ((i - ((int) (j >> 32))) / 2)) << 32) | (((long) ((iK - ((int) (j & 4294967295L))) / 2)) & 4294967295L);
    }

    public abstract void m0(long j, float f, vd4 vd4Var);

    public final void p0(long j) {
        if (ma5.b(this.F, j)) {
            return;
        }
        this.F = j;
        l0();
    }

    public final void t0(long j) {
        if (xg2.b(this.G, j)) {
            return;
        }
        this.G = j;
        l0();
    }
}
