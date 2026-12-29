package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class jt6 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public jt6(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public static jt6 a(jt6 jt6Var, long j, long j2, long j3, long j4, long j5, long j6) {
        long j7 = jt6Var.g;
        long j8 = jt6Var.h;
        long j9 = j != 16 ? j : jt6Var.a;
        long j10 = j2 != 16 ? j2 : jt6Var.b;
        long j11 = j3 != 16 ? j3 : jt6Var.c;
        return new jt6(j9, j10, j11, j4 != 16 ? j4 : jt6Var.d, j5 != 16 ? j5 : jt6Var.e, j6 != 16 ? j6 : jt6Var.f, j7, j8);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof jt6)) {
            return false;
        }
        jt6 jt6Var = (jt6) obj;
        return f9b.a(this.a, jt6Var.a) && f9b.a(this.g, jt6Var.g) && f9b.a(this.b, jt6Var.b) && f9b.a(this.c, jt6Var.c) && f9b.a(this.d, jt6Var.d) && f9b.a(this.e, jt6Var.e) && f9b.a(this.f, jt6Var.f) && f9b.a(this.h, jt6Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.g, 31), this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31);
    }
}
