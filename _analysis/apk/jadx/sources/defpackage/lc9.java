package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class lc9 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;

    public lc9(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
        this.i = j9;
        this.j = j10;
        this.k = j11;
        this.l = j12;
        this.m = j13;
    }

    public final lc9 a(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13) {
        return new lc9(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d, j5 != 16 ? j5 : this.e, j6 != 16 ? j6 : this.f, j7 != 16 ? j7 : this.g, j8 != r1 ? j8 : this.h, j9 != r1 ? j9 : this.i, j10 != r1 ? j10 : this.j, j11 != r1 ? j11 : this.k, j12 != r1 ? j12 : this.l, j13 != 16 ? j13 : this.m);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof lc9)) {
            return false;
        }
        lc9 lc9Var = (lc9) obj;
        return f9b.a(this.a, lc9Var.a) && f9b.a(this.b, lc9Var.b) && f9b.a(this.c, lc9Var.c) && f9b.a(this.d, lc9Var.d) && f9b.a(this.e, lc9Var.e) && f9b.a(this.f, lc9Var.f) && f9b.a(this.g, lc9Var.g) && f9b.a(this.h, lc9Var.h) && f9b.a(this.i, lc9Var.i) && f9b.a(this.j, lc9Var.j) && f9b.a(this.k, lc9Var.k) && f9b.a(this.l, lc9Var.l) && f9b.a(this.m, lc9Var.m);
    }

    public final int hashCode() {
        return Long.hashCode(this.m) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31), this.l, 31);
    }
}
