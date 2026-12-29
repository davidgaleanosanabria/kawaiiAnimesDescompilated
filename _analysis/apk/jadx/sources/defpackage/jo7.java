package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public abstract class jo7 {
    public cw D;
    public boolean E;
    public l02 F;
    public float G = 1.0f;
    public ny5 H = ny5.D;

    public boolean b(float f) {
        return false;
    }

    public boolean d(l02 l02Var) {
        return false;
    }

    public final void g(zg3 zg3Var, long j, float f, l02 l02Var) {
        if (this.G != f) {
            if (!b(f)) {
                cw cwVarA = this.D;
                if (f == 1.0f) {
                    if (cwVarA != null) {
                        cwVarA.d(f);
                    }
                    this.E = false;
                } else {
                    if (cwVarA == null) {
                        cwVarA = m8b.a();
                        this.D = cwVarA;
                    }
                    cwVarA.d(f);
                    this.E = true;
                }
            }
            this.G = f;
        }
        if (!vc5.c(this.F, l02Var)) {
            if (!d(l02Var)) {
                cw cwVarA2 = this.D;
                if (l02Var == null) {
                    if (cwVarA2 != null) {
                        cwVarA2.g(null);
                    }
                    this.E = false;
                } else {
                    if (cwVarA2 == null) {
                        cwVarA2 = m8b.a();
                        this.D = cwVarA2;
                    }
                    cwVarA2.g(l02Var);
                    this.E = true;
                }
            }
            this.F = l02Var;
        }
        ny5 layoutDirection = zg3Var.getLayoutDirection();
        if (this.H != layoutDirection) {
            e(layoutDirection);
            this.H = layoutDirection;
        }
        int i = (int) (j >> 32);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (zg3Var.g() >> 32)) - Float.intBitsToFloat(i);
        int i2 = (int) (j & 4294967295L);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (zg3Var.g() & 4294967295L)) - Float.intBitsToFloat(i2);
        ((fnb) zg3Var.x0().E).P(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2);
        if (f > 0.0f) {
            try {
                if (Float.intBitsToFloat(i) > 0.0f && Float.intBitsToFloat(i2) > 0.0f) {
                    if (this.E) {
                        float fIntBitsToFloat3 = Float.intBitsToFloat(i);
                        float fIntBitsToFloat4 = Float.intBitsToFloat(i2);
                        qo8 qo8VarC = s98.c(0L, (((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L));
                        vj1 vj1VarT = zg3Var.x0().t();
                        cw cwVarA3 = this.D;
                        if (cwVarA3 == null) {
                            cwVarA3 = m8b.a();
                            this.D = cwVarA3;
                        }
                        try {
                            vj1VarT.s(qo8VarC, cwVarA3);
                            j(zg3Var);
                            vj1VarT.p();
                        } catch (Throwable th) {
                            vj1VarT.p();
                            throw th;
                        }
                    } else {
                        j(zg3Var);
                    }
                }
            } catch (Throwable th2) {
                ((fnb) zg3Var.x0().E).P(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
                throw th2;
            }
        }
        ((fnb) zg3Var.x0().E).P(-0.0f, -0.0f, -fIntBitsToFloat, -fIntBitsToFloat2);
    }

    public long i() {
        return 9205357640488583168L;
    }

    public void e(ny5 ny5Var) {
    }

    public void j(zg3 zg3Var) {
    }
}
