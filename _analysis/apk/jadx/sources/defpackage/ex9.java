package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class ex9 {
    public final int a;
    public final int b;
    public final float c;
    public final float d;
    public final float e;
    public final int f;
    public final int g;
    public final int h;
    public final cx9 i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public double q;

    public ex9(int i, int i2, float f, float f2, int i3, boolean z) {
        this.a = i;
        this.b = i2;
        this.c = f;
        this.d = f2;
        this.e = i / i3;
        this.f = i / 400;
        int i4 = i / 65;
        this.g = i4;
        this.h = i4 << 1;
        this.i = z ? new bx9(this) : new dx9(this);
    }

    public final void a(int i, int i2) {
        cx9 cx9Var = this.i;
        cx9Var.j(i2);
        Object objH = cx9Var.h();
        int i3 = this.b;
        System.arraycopy(objH, i * i3, cx9Var.i(), this.k * i3, i3 * i2);
        this.k += i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void b() {
        float f;
        int iQ;
        double d;
        int i;
        int iRound;
        int i2;
        int iRound2;
        int i3;
        int i4;
        long j;
        long j2;
        int i5;
        int i6 = this.k;
        float f2 = this.c;
        float f3 = this.d;
        double d2 = f2 / f3;
        float f4 = this.e * f3;
        int i7 = this.a;
        int i8 = 1;
        cx9 cx9Var = this.i;
        int i9 = this.b;
        if (d2 > 1.0000100135803223d || d2 < 0.9999899864196777d) {
            int i10 = this.j;
            int i11 = this.h;
            if (i10 >= i11) {
                int i12 = 0;
                while (true) {
                    int i13 = this.o;
                    if (i13 > 0) {
                        int iMin = Math.min(i11, i13);
                        a(i12, iMin);
                        this.o -= iMin;
                        i12 += iMin;
                        f = f4;
                        d = d2;
                        i2 = i8;
                        i = i11;
                    } else {
                        int i14 = i7 > 4000 ? i7 / 4000 : i8;
                        int i15 = this.g;
                        int i16 = this.f;
                        if (i9 == i8 && i14 == i8) {
                            iQ = cx9Var.f(i12, i16, i15);
                            f = f4;
                        } else {
                            cx9Var.e(i12, i14);
                            f = f4;
                            int iQ2 = cx9Var.q(i16 / i14, i15 / i14);
                            if (i14 != i8) {
                                int i17 = iQ2 * i14;
                                int i18 = i14 << 2;
                                int i19 = i17 - i18;
                                int i20 = i17 + i18;
                                if (i19 >= i16) {
                                    i16 = i19;
                                }
                                if (i20 <= i15) {
                                    i15 = i20;
                                }
                                if (i9 == i8) {
                                    iQ = cx9Var.f(i12, i16, i15);
                                } else {
                                    cx9Var.e(i12, i8);
                                    iQ = cx9Var.q(i16, i15);
                                }
                            } else {
                                iQ = iQ2;
                            }
                        }
                        int i21 = cx9Var.k() ? this.p : iQ;
                        cx9Var.g();
                        this.p = iQ;
                        double d3 = this.q;
                        if (d2 > 1.0d) {
                            if (d2 >= 2.0d) {
                                double d4 = (((double) i21) / (d2 - 1.0d)) + d3;
                                iRound2 = (int) Math.round(d4);
                                d = d2;
                                this.q = d4 - ((double) iRound2);
                                cx9Var = cx9Var;
                            } else {
                                d = d2;
                                double d5 = (((2.0d - d) * ((double) i21)) / (d - 1.0d)) + d3;
                                int iRound3 = (int) Math.round(d5);
                                this.o = iRound3;
                                this.q = d5 - ((double) iRound3);
                                iRound2 = i21;
                            }
                            cx9Var.j(iRound2);
                            int i22 = i11;
                            int i23 = iRound2;
                            cx9Var.m(i23, this.b, this.k, i12, i12 + i21);
                            this.k += i23;
                            i12 = i21 + i23 + i12;
                            i = i22;
                            i2 = i8;
                        } else {
                            d = d2;
                            int i24 = i8;
                            i = i11;
                            if (d < 0.5d) {
                                double d6 = ((((double) i21) * d) / (1.0d - d)) + d3;
                                iRound = (int) Math.round(d6);
                                this.q = d6 - ((double) iRound);
                            } else {
                                double d7 = ((((2.0d * d) - 1.0d) * ((double) i21)) / (1.0d - d)) + d3;
                                int iRound4 = (int) Math.round(d7);
                                this.o = iRound4;
                                this.q = d7 - ((double) iRound4);
                                iRound = i21;
                            }
                            int i25 = i21 + iRound;
                            cx9Var.j(i25);
                            i2 = i24;
                            System.arraycopy(cx9Var.h(), i12 * i9, cx9Var.i(), this.k * i9, i21 * i9);
                            int i26 = i12;
                            cx9Var.m(iRound, this.b, this.k + i21, i21 + i12, i26);
                            this.k += i25;
                            i12 = i26 + iRound;
                        }
                    }
                    if (i12 + i > i10) {
                        break;
                    }
                    i11 = i;
                    f4 = f;
                    i8 = i2;
                    d2 = d;
                }
                int i27 = this.j - i12;
                System.arraycopy(cx9Var.h(), i12 * i9, cx9Var.h(), 0, i27 * i9);
                this.j = i27;
            }
            if (f != 1.0f || this.k == i6) {
            }
            long j3 = (long) (i7 / f);
            long j4 = i7;
            while (j3 != 0 && j4 != 0 && j3 % 2 == 0 && j4 % 2 == 0) {
                j3 /= 2;
                j4 /= 2;
            }
            int i28 = this.k - i6;
            cx9Var.n(i28);
            System.arraycopy(cx9Var.i(), i6 * i9, cx9Var.l(), this.l * i9, i28 * i9);
            this.k = i6;
            this.l += i28;
            int i29 = 0;
            while (true) {
                i3 = this.l - 1;
                if (i29 >= i3) {
                    break;
                }
                while (true) {
                    i4 = this.m + 1;
                    j = i4;
                    long j5 = j * j3;
                    j2 = this.n;
                    i5 = i2;
                    if (j5 <= j2 * j4) {
                        break;
                    }
                    cx9Var.j(i5);
                    cx9Var.c(i29, j4, j3);
                    this.n += i5;
                    this.k += i5;
                }
                this.m = i4;
                if (j == j4) {
                    this.m = 0;
                    i6c.z(j2 == j3 ? i5 : 0);
                    this.n = 0;
                }
                i29++;
                i2 = i5;
            }
            if (i3 != 0) {
                System.arraycopy(cx9Var.l(), i3 * i9, cx9Var.l(), 0, (this.l - i3) * i9);
                this.l -= i3;
                return;
            }
            return;
        }
        a(0, this.j);
        this.j = 0;
        f = f4;
        i2 = 1;
        if (f != 1.0f) {
        }
    }
}
