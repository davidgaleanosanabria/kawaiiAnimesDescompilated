package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public class tg2 implements ta9 {
    public final long a;
    public final long b;
    public final int c;
    public final long d;
    public final int e;
    public final long f;
    public final boolean g;
    public final boolean h;

    public tg2(long j, long j2, int i, int i2, boolean z, boolean z2) {
        this.a = j;
        this.b = j2;
        this.c = i2 == -1 ? 1 : i2;
        this.e = i;
        this.g = z;
        this.h = z2;
        if (j == -1) {
            this.d = -1L;
            this.f = -9223372036854775807L;
        } else {
            long j3 = j - j2;
            this.d = j3;
            this.f = ((Math.max(0L, j3) << 3) * 1000000) / ((long) i);
        }
    }

    @Override // defpackage.ta9
    public final boolean c() {
        return this.d != -1 || this.g;
    }

    @Override // defpackage.ta9
    public final boolean e() {
        return this.h;
    }

    @Override // defpackage.ta9
    public sa9 f(long j) {
        long j2 = this.d;
        long j3 = this.b;
        if (j2 == -1 && !this.g) {
            va9 va9Var = new va9(0L, j3);
            return new sa9(va9Var, va9Var);
        }
        int i = this.e;
        long j4 = this.c;
        long jMin = (((((long) i) * j) / 8000000) / j4) * j4;
        if (j2 != -1) {
            jMin = Math.min(jMin, j2 - j4);
        }
        long jMax = Math.max(jMin, 0L) + j3;
        long jMax2 = ((Math.max(0L, jMax - j3) << 3) * 1000000) / ((long) i);
        va9 va9Var2 = new va9(jMax2, jMax);
        if (j2 != -1 && jMax2 < j) {
            long j5 = jMax + j4;
            if (j5 < this.a) {
                return new sa9(va9Var2, new va9(((Math.max(0L, j5 - j3) << 3) * 1000000) / ((long) i), j5));
            }
        }
        return new sa9(va9Var2, va9Var2);
    }

    @Override // defpackage.ta9
    public long h() {
        return this.f;
    }
}
