package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface zg3 extends q03 {
    static void E0(zg3 zg3Var, long j, long j2, long j3, float f, int i, int i2) {
        zg3Var.L(j, j2, j3, (i2 & 8) != 0 ? 0.0f : f, (i2 & 16) != 0 ? 0 : i);
    }

    static void J0(zg3 zg3Var, ar7 ar7Var, long j, float f, ah3 ah3Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            ah3Var = d14.a;
        }
        zg3Var.i(ar7Var, j, f2, ah3Var, (i & 32) != 0 ? 3 : 8);
    }

    static void N(zg3 zg3Var, long j, float f, float f2, long j2, long j3, float f3, ah3 ah3Var, int i) {
        long j4 = (i & 16) != 0 ? 0L : j2;
        zg3Var.D(j, f, f2, j4, (i & 32) != 0 ? d0(zg3Var.g(), j4) : j3, (i & 64) != 0 ? 1.0f : f3, ah3Var);
    }

    static void N0(zg3 zg3Var, long j, long j2, long j3, long j4, ah3 ah3Var, int i) {
        zg3Var.q0(j, (i & 2) != 0 ? 0L : j2, j3, j4, ah3Var);
    }

    static void P0(zg3 zg3Var, j81 j81Var, long j, long j2, float f, ah3 ah3Var, int i, int i2) {
        if ((i2 & 2) != 0) {
            j = 0;
        }
        long j3 = j;
        zg3Var.e0(j81Var, j3, (i2 & 4) != 0 ? d0(zg3Var.g(), j3) : j2, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? d14.a : ah3Var, (i2 & 64) != 0 ? 3 : i);
    }

    static void U(zg3 zg3Var, long j, long j2, long j3, float f, c6a c6aVar, l02 l02Var, int i) {
        long j4 = (i & 2) != 0 ? 0L : j2;
        zg3Var.F0(j, j4, (i & 4) != 0 ? d0(zg3Var.g(), j4) : j3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? d14.a : c6aVar, (i & 32) != 0 ? null : l02Var, (i & 64) != 0 ? 3 : 0);
    }

    static void Y0(zg3 zg3Var, w15 w15Var, long j, float f, l02 l02Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j2 = j;
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 16) != 0) {
            l02Var = null;
        }
        zg3Var.B(w15Var, j2, f2, l02Var);
    }

    static void a1(zg3 zg3Var, j81 j81Var, long j, long j2, long j3, ah3 ah3Var, int i) {
        if ((i & 2) != 0) {
            j = 0;
        }
        long j4 = j;
        zg3Var.o0(j81Var, j4, (i & 4) != 0 ? d0(zg3Var.g(), j4) : j2, j3, 1.0f, (i & 32) != 0 ? d14.a : ah3Var);
    }

    static long d0(long j, long j2) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - Float.intBitsToFloat((int) (j2 >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j & 4294967295L)) - Float.intBitsToFloat((int) (j2 & 4294967295L));
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L);
    }

    static void f0(zg3 zg3Var, long j, float f, long j2, float f2, ah3 ah3Var, int i) {
        if ((i & 4) != 0) {
            j2 = zg3Var.L0();
        }
        zg3Var.o(j, f, j2, (i & 8) != 0 ? 1.0f : f2, (i & 16) != 0 ? d14.a : ah3Var);
    }

    static void j0(zg3 zg3Var, ar7 ar7Var, j81 j81Var, float f, ah3 ah3Var, int i) {
        if ((i & 4) != 0) {
            f = 1.0f;
        }
        float f2 = f;
        if ((i & 8) != 0) {
            ah3Var = d14.a;
        }
        zg3Var.c0(ar7Var, j81Var, f2, ah3Var, (i & 32) != 0 ? 3 : 0);
    }

    static void m(zg3 zg3Var, uk9 uk9Var, float f, long j, c6a c6aVar, int i) {
        if ((i & 4) != 0) {
            j = zg3Var.L0();
        }
        long j2 = j;
        ah3 ah3Var = c6aVar;
        if ((i & 16) != 0) {
            ah3Var = d14.a;
        }
        zg3Var.R(uk9Var, f, j2, ah3Var, (i & 64) != 0 ? 3 : 14);
    }

    static void q(zg3 zg3Var, w15 w15Var, long j, long j2, float f, l02 l02Var, int i, int i2) {
        zg3Var.b0(w15Var, 0L, j, (i2 & 16) != 0 ? j : j2, (i2 & 32) != 0 ? 1.0f : f, l02Var, (i2 & 512) != 0 ? 1 : i);
    }

    static void v0(zg3 zg3Var, uk9 uk9Var, float f, float f2, long j, long j2, c6a c6aVar, int i) {
        zg3Var.i0(uk9Var, f, f2, j, j2, c6aVar, (i & 512) != 0 ? 3 : 14);
    }

    void B(w15 w15Var, long j, float f, l02 l02Var);

    default void B0(jl4 jl4Var, long j, vd4 vd4Var) {
        jl4Var.e(this, getLayoutDirection(), j, new y03((Object) this, (Object) vd4Var, (byte) 4));
    }

    void D(long j, float f, float f2, long j2, long j3, float f3, ah3 ah3Var);

    void F0(long j, long j2, long j3, float f, ah3 ah3Var, l02 l02Var, int i);

    void G(long j, long j2, long j3);

    void L(long j, long j2, long j3, float f, int i);

    default long L0() {
        return od7.o(x0().y());
    }

    void R(uk9 uk9Var, float f, long j, ah3 ah3Var, int i);

    void b0(w15 w15Var, long j, long j2, long j3, float f, l02 l02Var, int i);

    void c0(ar7 ar7Var, j81 j81Var, float f, ah3 ah3Var, int i);

    void e0(j81 j81Var, long j, long j2, float f, ah3 ah3Var, int i);

    default long g() {
        return x0().y();
    }

    ny5 getLayoutDirection();

    void i(ar7 ar7Var, long j, float f, ah3 ah3Var, int i);

    void i0(uk9 uk9Var, float f, float f2, long j, long j2, ah3 ah3Var, int i);

    void o(long j, float f, long j2, float f2, ah3 ah3Var);

    void o0(j81 j81Var, long j, long j2, long j3, float f, ah3 ah3Var);

    void q0(long j, long j2, long j3, long j4, ah3 ah3Var);

    jr6 x0();
}
