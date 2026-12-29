package defpackage;

import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jz5 implements zg3 {
    public final yj1 D = new yj1();
    public xg3 E;

    @Override // defpackage.zg3
    public final void B(w15 w15Var, long j, float f, l02 l02Var) {
        this.D.B(w15Var, j, f, l02Var);
    }

    @Override // defpackage.zg3
    public final void B0(jl4 jl4Var, long j, vd4 vd4Var) {
        jl4Var.e(this, getLayoutDirection(), j, new r5((Object) this, (Object) this.E, vd4Var, (byte) 29));
    }

    @Override // defpackage.zg3
    public final void D(long j, float f, float f2, long j2, long j3, float f3, ah3 ah3Var) {
        this.D.D(j, f, f2, j2, j3, f3, ah3Var);
    }

    @Override // defpackage.q03
    public final float F(long j) {
        return this.D.F(j);
    }

    @Override // defpackage.zg3
    public final void F0(long j, long j2, long j3, float f, ah3 ah3Var, l02 l02Var, int i) {
        this.D.F0(j, j2, j3, f, ah3Var, l02Var, i);
    }

    @Override // defpackage.zg3
    public final void G(long j, long j2, long j3) {
        this.D.G(j, j2, j3);
    }

    @Override // defpackage.q03
    public final int G0(float f) {
        return this.D.G0(f);
    }

    @Override // defpackage.zg3
    public final void L(long j, long j2, long j3, float f, int i) {
        this.D.L(j, j2, j3, f, i);
    }

    @Override // defpackage.zg3
    public final long L0() {
        return this.D.L0();
    }

    @Override // defpackage.q03
    public final long O0(long j) {
        return this.D.O0(j);
    }

    @Override // defpackage.q03
    public final long Q(float f) {
        return this.D.Q(f);
    }

    @Override // defpackage.zg3
    public final void R(uk9 uk9Var, float f, long j, ah3 ah3Var, int i) {
        this.D.R(uk9Var, f, j, ah3Var, i);
    }

    @Override // defpackage.q03
    public final float R0(long j) {
        return this.D.R0(j);
    }

    @Override // defpackage.q03
    public final float X(int i) {
        return this.D.X(i);
    }

    public final void a() {
        yj1 yj1Var = this.D;
        jr6 jr6Var = yj1Var.E;
        vj1 vj1VarT = yj1Var.E.t();
        jz2 jz2Var = this.E;
        if (jz2Var == null) {
            throw hb6.e("Attempting to drawContent for a `null` node. This usually means that a call to ContentDrawScope#drawContent() has been captured inside a lambda, and is being invoked outside of the draw pass. Capturing the scope this way is unsupported - if you are trying to record drawContent with graphicsLayer.record(), make sure you are using the GraphicsLayer#record function within DrawScope, instead of the member function on GraphicsLayer.");
        }
        yw6 yw6Var = (yw6) jz2Var;
        yw6 yw6VarF = yw6Var.D.I;
        if (yw6VarF != null && (yw6VarF.G & 4) != 0) {
            while (true) {
                if (yw6VarF != null) {
                    int i = yw6VarF.F;
                    if ((i & 2) == 0) {
                        if ((i & 4) != 0) {
                            break;
                        } else {
                            yw6VarF = yw6VarF.I;
                        }
                    }
                }
                yw6VarF = null;
                break;
            }
        } else {
            yw6VarF = null;
            break;
        }
        if (yw6VarF == null) {
            hc7 hc7VarM = sm2.M(jz2Var, 4);
            if (hc7VarM.l1() == yw6Var.D) {
                hc7VarM = hc7VarM.a0;
                hc7VarM.getClass();
            }
            hc7VarM.B1(vj1VarT, (jl4) jr6Var.F);
            return;
        }
        m37 m37Var = null;
        while (yw6VarF != null) {
            if (yw6VarF instanceof xg3) {
                xg3 xg3Var = (xg3) yw6VarF;
                jl4 jl4Var = (jl4) jr6Var.F;
                hc7 hc7VarM2 = sm2.M(xg3Var, 4);
                long jK = no2.K(hc7VarM2.F);
                hz5 hz5Var = hc7VarM2.X;
                hz5Var.getClass();
                ((fl) kz5.a(hz5Var)).getSharedDrawScope().c(vj1VarT, jK, hc7VarM2, xg3Var, jl4Var);
            } else if ((yw6VarF.F & 4) != 0 && (yw6VarF instanceof oz2)) {
                int i2 = 0;
                for (yw6 yw6Var2 = ((oz2) yw6VarF).S; yw6Var2 != null; yw6Var2 = yw6Var2.I) {
                    if ((yw6Var2.F & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            yw6VarF = yw6Var2;
                        } else {
                            if (m37Var == null) {
                                m37Var = new m37(0, new yw6[16]);
                            }
                            if (yw6VarF != null) {
                                m37Var.b(yw6VarF);
                                yw6VarF = null;
                            }
                            m37Var.b(yw6Var2);
                        }
                    }
                }
                if (i2 != 1) {
                }
            }
            yw6VarF = sm2.F(m37Var);
        }
    }

    @Override // defpackage.q03
    public final float a0(float f) {
        return this.D.a0(f);
    }

    @Override // defpackage.q03
    public final float b() {
        return this.D.b();
    }

    @Override // defpackage.zg3
    public final void b0(w15 w15Var, long j, long j2, long j3, float f, l02 l02Var, int i) {
        this.D.b0(w15Var, j, j2, j3, f, l02Var, i);
    }

    public final void c(vj1 vj1Var, long j, hc7 hc7Var, xg3 xg3Var, jl4 jl4Var) {
        xg3 xg3Var2 = this.E;
        this.E = xg3Var;
        ny5 ny5Var = hc7Var.X.e0;
        jr6 jr6Var = this.D.E;
        q03 q03VarV = jr6Var.v();
        ny5 ny5VarW = jr6Var.w();
        vj1 vj1VarT = jr6Var.t();
        long jY = jr6Var.y();
        jl4 jl4Var2 = (jl4) jr6Var.F;
        jr6Var.J(hc7Var);
        jr6Var.K(ny5Var);
        jr6Var.I(vj1Var);
        jr6Var.M(j);
        jr6Var.F = jl4Var;
        vj1Var.i();
        try {
            xg3Var.D0(this);
            vj1Var.p();
            jr6Var.J(q03VarV);
            jr6Var.K(ny5VarW);
            jr6Var.I(vj1VarT);
            jr6Var.M(jY);
            jr6Var.F = jl4Var2;
            this.E = xg3Var2;
        } catch (Throwable th) {
            vj1Var.p();
            jr6Var.J(q03VarV);
            jr6Var.K(ny5VarW);
            jr6Var.I(vj1VarT);
            jr6Var.M(jY);
            jr6Var.F = jl4Var2;
            throw th;
        }
    }

    @Override // defpackage.zg3
    public final void c0(ar7 ar7Var, j81 j81Var, float f, ah3 ah3Var, int i) {
        this.D.c0(ar7Var, j81Var, f, ah3Var, i);
    }

    public final void d(j81 j81Var, long j, long j2, float f, float f2) {
        yj1 yj1Var = this.D;
        vj1 vj1Var = yj1Var.D.c;
        cw cwVarA = yj1Var.G;
        if (cwVarA == null) {
            cwVarA = m8b.a();
            cwVarA.n(1);
            yj1Var.G = cwVarA;
        }
        Paint paint = cwVarA.a;
        if (j81Var != null) {
            j81Var.a(f2, yj1Var.g(), cwVarA);
        } else if (paint.getAlpha() / 255.0f != f2) {
            cwVarA.d(f2);
        }
        if (!vc5.c(cwVarA.d, null)) {
            cwVarA.g(null);
        }
        if (cwVarA.b != 3) {
            cwVarA.e(3);
        }
        if (paint.getStrokeWidth() != f) {
            cwVarA.m(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            paint.setStrokeMiter(4.0f);
        }
        if (cwVarA.b() != 0) {
            cwVarA.k(0);
        }
        if (cwVarA.c() != 0) {
            cwVarA.l(0);
        }
        if (!vc5.c(null, null)) {
            cwVarA.i(null);
        }
        if (!paint.isFilterBitmap()) {
            cwVarA.h(1);
        }
        vj1Var.j(j, j2, cwVarA);
    }

    @Override // defpackage.zg3
    public final void e0(j81 j81Var, long j, long j2, float f, ah3 ah3Var, int i) {
        this.D.e0(j81Var, j, j2, f, ah3Var, i);
    }

    @Override // defpackage.zg3
    public final long g() {
        return this.D.g();
    }

    @Override // defpackage.zg3
    public final ny5 getLayoutDirection() {
        return this.D.D.b;
    }

    @Override // defpackage.zg3
    public final void i(ar7 ar7Var, long j, float f, ah3 ah3Var, int i) {
        this.D.i(ar7Var, j, f, ah3Var, i);
    }

    @Override // defpackage.zg3
    public final void i0(uk9 uk9Var, float f, float f2, long j, long j2, ah3 ah3Var, int i) {
        this.D.i0(uk9Var, f, f2, j, j2, ah3Var, i);
    }

    @Override // defpackage.q03
    public final float k0() {
        return this.D.k0();
    }

    @Override // defpackage.zg3
    public final void o(long j, float f, long j2, float f2, ah3 ah3Var) {
        this.D.o(j, f, j2, f2, ah3Var);
    }

    @Override // defpackage.zg3
    public final void o0(j81 j81Var, long j, long j2, long j3, float f, ah3 ah3Var) {
        this.D.o0(j81Var, j, j2, j3, f, ah3Var);
    }

    @Override // defpackage.zg3
    public final void q0(long j, long j2, long j3, long j4, ah3 ah3Var) {
        this.D.q0(j, j2, j3, j4, ah3Var);
    }

    @Override // defpackage.q03
    public final float s0(float f) {
        return this.D.b() * f;
    }

    @Override // defpackage.q03
    public final long u(float f) {
        return this.D.u(f);
    }

    @Override // defpackage.q03
    public final long v(long j) {
        return this.D.v(j);
    }

    @Override // defpackage.zg3
    public final jr6 x0() {
        return this.D.E;
    }
}
