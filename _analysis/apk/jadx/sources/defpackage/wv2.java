package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class wv2 implements cn6 {
    public final /* synthetic */ byte D;
    public final cn6 E;
    public final Enum F;
    public final Enum G;

    public /* synthetic */ wv2(cn6 cn6Var, Enum r2, Enum r3, byte b) {
        this.D = b;
        this.E = cn6Var;
        this.F = r2;
        this.G = r3;
    }

    @Override // defpackage.cn6
    public final fu7 C(long j) {
        byte b = this.D;
        Enum r1 = this.F;
        Enum r2 = this.G;
        cn6 cn6Var = this.E;
        switch (b) {
            case 0:
                sc5 sc5Var = (sc5) r2;
                pc5 pc5Var = (pc5) r1;
                sc5 sc5Var2 = sc5.D;
                pc5 pc5Var2 = pc5.E;
                if (sc5Var == sc5Var2) {
                    return new y24(pc5Var == pc5Var2 ? cn6Var.x(xg2.g(j)) : cn6Var.r(xg2.g(j)), xg2.c(j) ? xg2.g(j) : 32767, (byte) 0);
                }
                return new y24(xg2.d(j) ? xg2.h(j) : 32767, pc5Var == pc5Var2 ? cn6Var.a(xg2.h(j)) : cn6Var.Y(xg2.h(j)), (byte) 0);
            case 1:
                pn6 pn6Var = (pn6) r2;
                on6 on6Var = (on6) r1;
                pn6 pn6Var2 = pn6.D;
                on6 on6Var2 = on6.E;
                if (pn6Var == pn6Var2) {
                    return new y24(on6Var == on6Var2 ? cn6Var.x(xg2.g(j)) : cn6Var.r(xg2.g(j)), xg2.c(j) ? xg2.g(j) : 32767, (byte) 1);
                }
                return new y24(xg2.d(j) ? xg2.h(j) : 32767, on6Var == on6Var2 ? cn6Var.a(xg2.h(j)) : cn6Var.Y(xg2.h(j)), (byte) 1);
            default:
                qc7 qc7Var = (qc7) r2;
                pc7 pc7Var = (pc7) r1;
                qc7 qc7Var2 = qc7.D;
                pc7 pc7Var2 = pc7.E;
                if (qc7Var == qc7Var2) {
                    return new y24(pc7Var == pc7Var2 ? cn6Var.x(xg2.g(j)) : cn6Var.r(xg2.g(j)), xg2.c(j) ? xg2.g(j) : 32767, (byte) 2);
                }
                return new y24(xg2.d(j) ? xg2.h(j) : 32767, pc7Var == pc7Var2 ? cn6Var.a(xg2.h(j)) : cn6Var.Y(xg2.h(j)), (byte) 2);
        }
    }

    @Override // defpackage.cn6
    public final Object I() {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.I();
    }

    @Override // defpackage.cn6
    public final int Y(int i) {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.Y(i);
    }

    @Override // defpackage.cn6
    public final int a(int i) {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.a(i);
    }

    @Override // defpackage.cn6
    public final int r(int i) {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.r(i);
    }

    @Override // defpackage.cn6
    public final int x(int i) {
        switch (this.D) {
            case 0:
                break;
            case 1:
                break;
        }
        return this.E.x(i);
    }
}
