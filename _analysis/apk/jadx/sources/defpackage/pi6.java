package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class pi6 implements my5 {
    public final oi6 D;

    public pi6(oi6 oi6Var) {
        this.D = oi6Var;
    }

    @Override // defpackage.my5
    public final long A(long j) {
        return this.D.X.A(zg7.f(j, a()));
    }

    @Override // defpackage.my5
    public final long E(long j) {
        return zg7.f(this.D.X.E(j), a());
    }

    @Override // defpackage.my5
    public final my5 J() {
        oi6 oi6VarJ1;
        if (!t()) {
            m75.c("LayoutCoordinate operations are only valid when isAttached is true");
        }
        hc7 hc7Var = ((hc7) this.D.X.X.k0.e).b0;
        if (hc7Var == null || (oi6VarJ1 = hc7Var.j1()) == null) {
            return null;
        }
        return oi6VarJ1.a0;
    }

    @Override // defpackage.my5
    public final long O(my5 my5Var, long j) {
        return V(my5Var, j, true);
    }

    @Override // defpackage.my5
    public final long P(long j) {
        return zg7.f(this.D.X.P(j), a());
    }

    @Override // defpackage.my5
    public final qo8 S(my5 my5Var, boolean z) {
        return this.D.X.S(my5Var, z);
    }

    @Override // defpackage.my5
    public final long T(long j) {
        return this.D.X.T(zg7.f(j, a()));
    }

    @Override // defpackage.my5
    public final long V(my5 my5Var, long j, boolean z) {
        boolean z2 = my5Var instanceof pi6;
        oi6 oi6Var = this.D;
        if (!z2) {
            oi6 oi6VarU = s27.u(oi6Var);
            hc7 hc7Var = oi6VarU.X;
            long jV = V(oi6VarU.a0, j, z);
            long j2 = oi6VarU.Y;
            long jE = zg7.e(jV, (((long) Float.floatToRawIntBits((int) (j2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (j2 & 4294967295L))) & 4294967295L));
            if (!hc7Var.l1().Q) {
                m75.c("LayoutCoordinate operations are only valid when isAttached is true");
            }
            hc7Var.v1();
            hc7 hc7Var2 = hc7Var.b0;
            if (hc7Var2 != null) {
                hc7Var = hc7Var2;
            }
            return zg7.f(jE, hc7Var.V(my5Var, 0L, z));
        }
        oi6 oi6Var2 = ((pi6) my5Var).D;
        hc7 hc7Var3 = oi6Var2.X;
        hc7Var3.v1();
        oi6 oi6VarJ1 = oi6Var.X.h1(hc7Var3).j1();
        if (oi6VarJ1 != null) {
            boolean z3 = !z;
            long jB = ea5.b(ea5.c(oi6Var2.d1(oi6VarJ1, z3), kg2.D(j)), oi6Var.d1(oi6VarJ1, z3));
            return (((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L);
        }
        oi6 oi6VarU2 = s27.u(oi6Var2);
        boolean z4 = !z;
        long jC = ea5.c(ea5.c(oi6Var2.d1(oi6VarU2, z4), oi6VarU2.Y), kg2.D(j));
        oi6 oi6VarU3 = s27.u(oi6Var);
        long jB2 = ea5.b(jC, ea5.c(oi6Var.d1(oi6VarU3, z4), oi6VarU3.Y));
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits((int) (jB2 >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB2 & 4294967295L))) & 4294967295L);
        hc7 hc7Var4 = oi6VarU3.X.b0;
        hc7Var4.getClass();
        hc7 hc7Var5 = oi6VarU2.X.b0;
        hc7Var5.getClass();
        return hc7Var4.V(hc7Var5, jFloatToRawIntBits, z);
    }

    public final long a() {
        oi6 oi6Var = this.D;
        oi6 oi6VarU = s27.u(oi6Var);
        return zg7.e(V(oi6VarU.a0, 0L, true), oi6Var.X.V(oi6VarU.X, 0L, true));
    }

    @Override // defpackage.my5
    public final long d(long j) {
        return this.D.X.d(zg7.f(j, a()));
    }

    @Override // defpackage.my5
    public final void l(float[] fArr) {
        this.D.X.l(fArr);
    }

    @Override // defpackage.my5
    public final void n(my5 my5Var, float[] fArr) {
        this.D.X.n(my5Var, fArr);
    }

    @Override // defpackage.my5
    public final long p() {
        oi6 oi6Var = this.D;
        return (((long) oi6Var.D) << 32) | (((long) oi6Var.E) & 4294967295L);
    }

    @Override // defpackage.my5
    public final boolean t() {
        return this.D.X.l1().Q;
    }
}
