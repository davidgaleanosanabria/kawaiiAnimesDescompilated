package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vx8 implements q03 {
    public int D;
    public float H;
    public float I;
    public float J;
    public float M;
    public boolean Q;
    public pe0 X;
    public float E = 1.0f;
    public float F = 1.0f;
    public float G = 1.0f;
    public long K = -72057594037927936L;
    public long L = -72057594037927936L;
    public float N = 8.0f;
    public long O = zab.a(0.5f, 0.5f);
    public zk9 P = sb7.c;
    public byte R = 0;
    public long S = 9205357640488583168L;
    public iy5 T = iy5.a;
    public q03 U = rk3.a();
    public ny5 V = ny5.D;
    public byte W = 3;

    public final void a() {
        j(1.0f);
        k(1.0f);
        c(1.0f);
        s(0.0f);
        t(0.0f);
        l(0.0f);
        d(-72057594037927936L);
        p(-72057594037927936L);
        h(0.0f);
        if (this.N != 8.0f) {
            this.D |= 2048;
            this.N = 8.0f;
        }
        r(zab.a(0.5f, 0.5f));
        n(sb7.c);
        e(false);
        if (this.W != 3) {
            this.D |= 524288;
            this.W = (byte) 3;
        }
        f(0);
        iy5 iy5Var = iy5.a;
        if (!vc5.c(this.T, iy5Var)) {
            this.D |= 1048576;
            this.T = iy5Var;
        }
        this.S = 9205357640488583168L;
        this.X = null;
        this.D = 0;
    }

    @Override // defpackage.q03
    public final float b() {
        return this.U.b();
    }

    public final void c(float f) {
        if (this.G == f) {
            return;
        }
        this.D |= 4;
        this.G = f;
    }

    public final void d(long j) {
        if (f9b.a(this.K, j)) {
            return;
        }
        this.D |= 64;
        this.K = j;
    }

    public final void e(boolean z) {
        if (this.Q != z) {
            this.D |= c91.BATCH_SIZE;
            this.Q = z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(int i) {
        if (this.R == i) {
            return;
        }
        this.D |= 32768;
        this.R = i;
    }

    public final void h(float f) {
        if (this.M == f) {
            return;
        }
        this.D |= 1024;
        this.M = f;
    }

    public final void j(float f) {
        if (this.E == f) {
            return;
        }
        this.D |= 1;
        this.E = f;
    }

    public final void k(float f) {
        if (this.F == f) {
            return;
        }
        this.D |= 2;
        this.F = f;
    }

    @Override // defpackage.q03
    public final float k0() {
        return this.U.k0();
    }

    public final void l(float f) {
        if (this.J == f) {
            return;
        }
        this.D |= 32;
        this.J = f;
    }

    public final void n(zk9 zk9Var) {
        if (vc5.c(this.P, zk9Var)) {
            return;
        }
        this.D |= 8192;
        this.P = zk9Var;
    }

    public final void p(long j) {
        if (f9b.a(this.L, j)) {
            return;
        }
        this.D |= 128;
        this.L = j;
    }

    public final void r(long j) {
        if (fva.a(this.O, j)) {
            return;
        }
        this.D |= 4096;
        this.O = j;
    }

    public final void s(float f) {
        if (this.H == f) {
            return;
        }
        this.D |= 8;
        this.H = f;
    }

    public final void t(float f) {
        if (this.I == f) {
            return;
        }
        this.D |= 16;
        this.I = f;
    }
}
