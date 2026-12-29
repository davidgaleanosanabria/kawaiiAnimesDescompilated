package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class yla {
    public static final i95 e = new i95(new am9(8), new lha(24), 23);
    public final v95 a;
    public int b;
    public int c;
    public final boolean d;

    public yla(yla ylaVar, boolean z) {
        v95 v95Var;
        int i;
        int i2;
        v95 v95Var2;
        if (ylaVar == null || (v95Var2 = ylaVar.a) == null) {
            v95Var = new v95(null);
        } else {
            v95Var2.b();
            v95Var = new v95(v95Var2);
        }
        if (ylaVar != null) {
            i = ylaVar.b;
            i2 = ylaVar.c;
        } else {
            i = 0;
            i2 = 1000;
        }
        this(v95Var, i, i2, z);
    }

    /* JADX WARN: Code duplicated, block: B:55:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00d0  */
    public final void a(int i) {
        int I;
        if (i == 0) {
            return;
        }
        int i2 = this.c;
        int i3 = i2 + i;
        v95 v95Var = this.a;
        w17 w17VarO = v95Var.o();
        int i4 = v95Var.c;
        if (i4 != 0 && v95Var.i(i4) >= i2 && v95Var.j(v95Var.c) <= i3) {
            int iK = v95Var.c;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == 0) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (v95Var.h(iK) != 0 && v95Var.i(v95Var.h(iK)) >= i2) {
                            iK = v95Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (v95Var.m(iK) <= i3 && v95Var.g(iK) >= i2) {
                            w17VarO.a(iK);
                        }
                        if (v95Var.l(iK) != 0 && v95Var.i(v95Var.l(iK)) >= i2 && v95Var.j(v95Var.l(iK)) <= i3) {
                            iK = v95Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (v95Var.k(iK) != 0) {
                            c = iK == v95Var.h(v95Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = v95Var.k(iK);
                    }
                }
            }
        }
        int i5 = w17VarO.b;
        int i6 = i2;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int iC = w17VarO.c(i8);
            long jN = v95Var.n(iC);
            int I2 = is2.I(jN);
            int i9 = this.c;
            if (I2 == i9) {
                I = i3;
            } else {
                int I3 = is2.I(jN);
                if (i9 > I3 || I3 > i3) {
                    I = is2.I(jN);
                } else if (is2.G(jN)) {
                    I = this.b;
                } else {
                    I = i3;
                }
            }
            int i10 = (int) (jN & 2147483647L);
            int i11 = this.c;
            if (i10 == i11) {
                i10 = i3;
            } else if (i11 <= i10 && i10 <= i3) {
                if (is2.H(jN)) {
                    i10 = i3;
                } else {
                    i10 = this.b;
                }
            }
            long jY = (I >= i10 || (I == this.b && i10 == i3)) ? is2.y(false, I, false, I) : is2.y(is2.G(jN), I, is2.H(jN), i10);
            int iM = v95Var.m(iC);
            v95Var.b.f(iC + 2, jY);
            v95Var.y(iC);
            int I4 = is2.I(jY);
            if (I4 >= ((int) (jY & 2147483647L))) {
                v95Var.d(iC);
                v95Var.e(iC);
            } else if (I4 < i6 || I4 > i3 || (I4 != iM && iM < i2)) {
                v95Var.d(iC);
                w17VarO.g(i7, w17VarO.c(i8));
                i7++;
            } else {
                i6 = I4;
            }
        }
        for (int i12 = 0; i12 < i7; i12++) {
            int iC2 = w17VarO.c(i12);
            v95Var.s(iC2, 0);
            v95Var.u(iC2, v95Var.n(iC2));
            v95Var.t(iC2, 0);
            v95Var.w(iC2, 0);
            v95Var.a(iC2);
        }
        w17VarO.b = 0;
        v95Var.c();
        this.c += i;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d3  */
    public final void b(int i) {
        int I;
        if (i == 0) {
            return;
        }
        int i2 = this.b;
        int i3 = i2 - i;
        v95 v95Var = this.a;
        w17 w17VarO = v95Var.o();
        int i4 = v95Var.c;
        if (i4 != 0 && v95Var.i(i4) >= i3 && v95Var.j(v95Var.c) <= i2) {
            int iK = v95Var.c;
            loop0: while (true) {
                char c = 0;
                while (true) {
                    if (iK == 0) {
                        break loop0;
                    }
                    if (c == 0) {
                        if (v95Var.h(iK) != 0 && v95Var.i(v95Var.h(iK)) >= i3) {
                            iK = v95Var.h(iK);
                            break;
                        }
                        c = 1;
                    } else if (c == 1) {
                        if (v95Var.m(iK) <= i2 && v95Var.g(iK) >= i3) {
                            w17VarO.a(iK);
                        }
                        if (v95Var.l(iK) != 0 && v95Var.i(v95Var.l(iK)) >= i3 && v95Var.j(v95Var.l(iK)) <= i2) {
                            iK = v95Var.l(iK);
                            break;
                        }
                        c = 2;
                    } else if (c == 2) {
                        if (v95Var.k(iK) != 0) {
                            c = iK == v95Var.h(v95Var.k(iK)) ? (char) 1 : (char) 2;
                        }
                        iK = v95Var.k(iK);
                    }
                }
            }
        }
        int i5 = w17VarO.b;
        int i6 = i3;
        int i7 = 0;
        for (int i8 = 0; i8 < i5; i8++) {
            int iC = w17VarO.c(i8);
            long jN = v95Var.n(iC);
            int I2 = is2.I(jN);
            int i9 = this.b;
            if (I2 == i9) {
                I = i3;
            } else {
                int I3 = is2.I(jN);
                if (i3 > I3 || I3 >= i9) {
                    I = is2.I(jN);
                } else if (is2.G(jN)) {
                    I = i3;
                } else {
                    I = this.c;
                }
            }
            int i10 = (int) (jN & 2147483647L);
            int i11 = this.b;
            if (i10 == i11) {
                i10 = i3;
            } else if (i3 <= i10 && i10 < i11) {
                if (is2.H(jN)) {
                    i10 = this.c;
                } else {
                    i10 = i3;
                }
            }
            long jY = (I >= i10 || (I == i3 && i10 == this.c)) ? is2.y(false, I, false, I) : is2.y(is2.G(jN), I, is2.H(jN), i10);
            int iM = v95Var.m(iC);
            v95Var.b.f(iC + 2, jY);
            v95Var.y(iC);
            int I4 = is2.I(jY);
            if (I4 >= ((int) (jY & 2147483647L))) {
                v95Var.d(iC);
                v95Var.e(iC);
            } else if (I4 < i6 || I4 > i2 || (I4 != iM && iM < i3)) {
                v95Var.d(iC);
                w17VarO.g(i7, w17VarO.c(i8));
                i7++;
            } else {
                i6 = I4;
            }
        }
        for (int i12 = 0; i12 < i7; i12++) {
            int iC2 = w17VarO.c(i12);
            v95Var.s(iC2, 0);
            v95Var.u(iC2, v95Var.n(iC2));
            v95Var.t(iC2, 0);
            v95Var.w(iC2, 0);
            v95Var.a(iC2);
        }
        w17VarO.b = 0;
        v95Var.c();
        this.b -= i;
    }

    public final int c() {
        return this.c - this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yla)) {
            return false;
        }
        yla ylaVar = (yla) obj;
        if (this.b == ylaVar.b && this.c == ylaVar.c) {
            return vc5.c(this.a, ylaVar.a);
        }
        return false;
    }

    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b) * 31) + this.c;
    }

    public yla(v95 v95Var, int i, int i2, boolean z) {
        this.a = v95Var;
        this.b = i;
        this.c = i2;
        this.d = z;
    }
}
