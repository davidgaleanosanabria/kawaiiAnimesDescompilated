package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vq9 implements nx3 {
    public final int a;
    public final int b;
    public final String c;
    public int d;
    public byte e;
    public px3 f;
    public wta g;

    public vq9(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    @Override // defpackage.nx3
    public final void g(px3 px3Var) {
        this.f = px3Var;
        wta wtaVarN = px3Var.n(1024, 4);
        this.g = wtaVarN;
        vb4 vb4Var = new vb4();
        String str = this.c;
        vb4Var.n = tv6.n(str);
        vb4Var.o = tv6.n(str);
        oib.e(vb4Var, wtaVarN);
        this.f.m();
        this.f.w(new wq9());
        this.e = (byte) 1;
    }

    @Override // defpackage.nx3
    public final boolean h(ox3 ox3Var) {
        int i = this.b;
        int i2 = this.a;
        i6c.z((i2 == -1 || i == -1) ? false : true);
        yp7 yp7Var = new yp7(i);
        ((av2) ox3Var).k(yp7Var.a, 0, i, false);
        return yp7Var.G() == i2;
    }

    @Override // defpackage.nx3
    public final int i(ox3 ox3Var, ty tyVar) {
        byte b = this.e;
        if (b != 1) {
            if (b == 2) {
                return -1;
            }
            nb9.p();
            return 0;
        }
        wta wtaVar = this.g;
        wtaVar.getClass();
        int iF = wtaVar.f(ox3Var, 1024, true);
        if (iF != -1) {
            this.d += iF;
            return 0;
        }
        this.e = (byte) 2;
        this.g.a(0L, 1, this.d, 0, null);
        this.d = 0;
        return 0;
    }

    @Override // defpackage.nx3
    public final void j(long j, long j2) {
        if (j == 0 || this.e == 1) {
            this.e = (byte) 1;
            this.d = 0;
        }
    }

    @Override // defpackage.nx3
    public final void release() {
    }
}
