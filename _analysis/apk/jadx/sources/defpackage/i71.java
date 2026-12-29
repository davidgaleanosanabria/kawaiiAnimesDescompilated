package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class i71 implements g71 {
    public final yp7 D;
    public final int E;
    public final int F;
    public int G;
    public short H;

    public i71(lz6 lz6Var) {
        yp7 yp7Var = lz6Var.F;
        this.D = yp7Var;
        yp7Var.M(12);
        this.F = yp7Var.D() & 255;
        this.E = yp7Var.D();
    }

    @Override // defpackage.g71
    public final int b() {
        return -1;
    }

    @Override // defpackage.g71
    public final int d() {
        return this.E;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [int, short] */
    @Override // defpackage.g71
    public final int f() {
        yp7 yp7Var = this.D;
        int i = this.F;
        if (i == 8) {
            return yp7Var.z();
        }
        if (i == 16) {
            return yp7Var.G();
        }
        int i2 = this.G;
        this.G = i2 + 1;
        if (i2 % 2 != 0) {
            return this.H & 15;
        }
        ?? Z = yp7Var.z();
        this.H = Z;
        return (Z & 240) >> 4;
    }
}
