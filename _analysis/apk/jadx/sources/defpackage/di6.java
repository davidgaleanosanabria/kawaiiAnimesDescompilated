package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class di6 implements Cloneable {
    public /* synthetic */ boolean D;
    public /* synthetic */ long[] E;
    public /* synthetic */ Object[] F;
    public /* synthetic */ int G;

    public di6(int i) {
        if (i == 0) {
            this.E = ql6.b;
            this.F = ql6.c;
            return;
        }
        int i2 = i << 3;
        for (int i3 = 4; i3 < 32; i3++) {
            int i4 = (1 << i3) - 12;
            if (i2 <= i4) {
                i2 = i4;
                break;
            }
        }
        int i5 = i2 / 8;
        this.E = new long[i5];
        this.F = new Object[i5];
    }

    public final void a() {
        int i = this.G;
        Object[] objArr = this.F;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.G = 0;
        this.D = false;
    }

    public final Object b(long j) {
        Object obj;
        int iM = ql6.m(this.E, this.G, j);
        if (iM < 0 || (obj = this.F[iM]) == sbc.d) {
            return null;
        }
        return obj;
    }

    public final long c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.G)) {
            fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.D) {
            long[] jArr = this.E;
            Object[] objArr = this.F;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != sbc.d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.D = false;
            this.G = i3;
        }
        return this.E[i];
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        di6 di6Var = (di6) objClone;
        di6Var.E = (long[]) this.E.clone();
        di6Var.F = (Object[]) this.F.clone();
        return di6Var;
    }

    public final void d(Object obj, long j) {
        Object obj2 = sbc.d;
        int iM = ql6.m(this.E, this.G, j);
        if (iM >= 0) {
            this.F[iM] = obj;
            return;
        }
        int i = ~iM;
        int i2 = this.G;
        if (i < i2) {
            Object[] objArr = this.F;
            if (objArr[i] == obj2) {
                this.E[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.D) {
            long[] jArr = this.E;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.F;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.D = false;
                this.G = i3;
                i = ~ql6.m(this.E, i3, j);
            }
        }
        int i5 = this.G;
        if (i5 >= this.E.length) {
            int i6 = (i5 + 1) << 3;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.E = Arrays.copyOf(this.E, i9);
            this.F = Arrays.copyOf(this.F, i9);
        }
        int i10 = this.G;
        if (i10 - i != 0) {
            long[] jArr2 = this.E;
            int i11 = i + 1;
            oj0.X(jArr2, jArr2, i11, i, i10);
            Object[] objArr3 = this.F;
            oj0.V(i11, i, this.G, objArr3, objArr3);
        }
        this.E[i] = j;
        this.F[i] = obj;
        this.G++;
    }

    public final void e(long j) {
        int iM = ql6.m(this.E, this.G, j);
        if (iM >= 0) {
            Object[] objArr = this.F;
            Object obj = objArr[iM];
            Object obj2 = sbc.d;
            if (obj != obj2) {
                objArr[iM] = obj2;
                this.D = true;
            }
        }
    }

    public final int f() {
        if (this.D) {
            int i = this.G;
            long[] jArr = this.E;
            Object[] objArr = this.F;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != sbc.d) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.D = false;
            this.G = i2;
        }
        return this.G;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.G)) {
            fi3.j(dl4.g(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.D) {
            long[] jArr = this.E;
            Object[] objArr = this.F;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != sbc.d) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.D = false;
            this.G = i3;
        }
        return this.F[i];
    }

    public final String toString() {
        if (f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.G * 28);
        sb.append(s1.BEGIN_OBJ);
        int i = this.G;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object objG = g(i2);
            if (objG != sb) {
                sb.append(objG);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append(s1.END_OBJ);
        return sb.toString();
    }

    public /* synthetic */ di6() {
        this(10);
    }
}
