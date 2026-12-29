package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class vc6 {
    public long a;
    public long b;
    public long c;
    public long d;
    public final Object e;
    public Object f;
    public Object g;

    public vc6() {
        x17 x17Var = da5.a;
        this.e = new x17();
        this.a = -1L;
        this.b = 0L;
        this.c = 0L;
    }

    public final void a(sma smaVar, long j, long j2, float[] fArr, long j3) {
        long j4 = smaVar.g;
        if (j3 - j4 > 0 || j4 == Long.MIN_VALUE) {
            smaVar.g = j3;
            smaVar.a(smaVar.e, smaVar.f, j, j2, fArr);
        }
    }

    public final boolean b(long j, long j2, float[] fArr, int i, int i2) {
        boolean z;
        if (ea5.a(j2, this.b)) {
            z = false;
        } else {
            this.b = j2;
            z = true;
        }
        if (!ea5.a(j, this.c)) {
            this.c = j;
            z = true;
        }
        if (fArr != null) {
            this.g = fArr;
            z = true;
        }
        long j3 = (((long) i) << 32) | (((long) i2) & 4294967295L);
        if (j3 == this.d) {
            return z;
        }
        this.d = j3;
        return true;
    }

    public vc6(long j, tq2 tq2Var, long j2) {
        this.a = j;
        this.e = tq2Var;
        this.f = tq2Var.a;
        this.b = j2;
        this.g = yr8.J;
    }
}
