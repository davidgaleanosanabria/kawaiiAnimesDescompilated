package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public interface q03 {
    default float F(long j) {
        if (!gma.a(fma.b(j), 4294967296L)) {
            o75.b("Only Sp can convert to Px");
        }
        float[] fArr = db4.a;
        if (k0() < 1.03f) {
            return k0() * fma.c(j);
        }
        cb4 cb4VarA = db4.a(k0());
        if (cb4VarA != null) {
            return cb4VarA.b(fma.c(j));
        }
        return k0() * fma.c(j);
    }

    default int G0(float f) {
        float fS0 = s0(f);
        if (Float.isInfinite(fS0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fS0);
    }

    default long O0(long j) {
        if (j == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fS0 = s0(pe3.c(j));
        float fS1 = s0(pe3.b(j));
        return (((long) Float.floatToRawIntBits(fS0)) << 32) | (((long) Float.floatToRawIntBits(fS1)) & 4294967295L);
    }

    default long Q(float f) {
        return u(a0(f));
    }

    default float R0(long j) {
        if (!gma.a(fma.b(j), 4294967296L)) {
            o75.b("Only Sp can convert to Px");
        }
        return s0(F(j));
    }

    default float X(int i) {
        return (i / b()) + 0.0f;
    }

    default float a0(float f) {
        return (f / b()) + 0.0f;
    }

    float b();

    float k0();

    default float s0(float f) {
        return b() * f;
    }

    default long u(float f) {
        float[] fArr = db4.a;
        if (k0() < 1.03f) {
            return pm6.C(f / k0(), 4294967296L);
        }
        cb4 cb4VarA = db4.a(k0());
        return pm6.C(cb4VarA != null ? cb4VarA.a(f) : f / k0(), 4294967296L);
    }

    default long v(long j) {
        if (j != 9205357640488583168L) {
            return c6c.a(a0(Float.intBitsToFloat((int) (j >> 32))), a0(Float.intBitsToFloat((int) (j & 4294967295L))));
        }
        return 9205357640488583168L;
    }
}
