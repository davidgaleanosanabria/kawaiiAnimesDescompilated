package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class nta {
    public sl7 a;
    public long b;

    public nta(long j, sl7 sl7Var) {
        this.a = sl7Var;
        this.b = j;
    }

    public static long a(nta ntaVar, long j, float f) {
        long jF = zg7.f(ntaVar.b, j);
        ntaVar.b = jF;
        float fC = ntaVar.a == null ? zg7.c(jF) : Math.abs(ntaVar.b(jF));
        if (fC <= 0.0f || fC < f) {
            return 9205357640488583168L;
        }
        sl7 sl7Var = ntaVar.a;
        long j2 = ntaVar.b;
        if (sl7Var == null) {
            float fC2 = zg7.c(j2);
            return zg7.e(ntaVar.b, zg7.g(f, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 >> 32)) / fC2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j2 & 4294967295L)) / fC2)) & 4294967295L)));
        }
        float fB = ntaVar.b(j2) - (Math.signum(ntaVar.b(ntaVar.b)) * f);
        long j3 = ntaVar.b;
        sl7 sl7Var2 = ntaVar.a;
        sl7 sl7Var3 = sl7.E;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (sl7Var2 == sl7Var3 ? j3 & 4294967295L : j3 >> 32));
        if (ntaVar.a == sl7Var3) {
            return (((long) Float.floatToRawIntBits(fB)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L);
        }
        return (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fB)) & 4294967295L);
    }

    public final float b(long j) {
        return Float.intBitsToFloat((int) (this.a == sl7.E ? j >> 32 : j & 4294967295L));
    }

    public /* synthetic */ nta(sl7 sl7Var) {
        this(0L, sl7Var);
    }
}
