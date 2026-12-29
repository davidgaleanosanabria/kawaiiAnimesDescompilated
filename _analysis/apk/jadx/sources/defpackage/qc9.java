package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class qc9 {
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

    public qc9(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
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
    }

    public final qc9 a(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12) {
        return new qc9(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d, j5 != 16 ? j5 : this.e, j6 != 16 ? j6 : this.f, j7 != 16 ? j7 : this.g, j8 != r1 ? j8 : this.h, j9 != r1 ? j9 : this.i, j10 != r1 ? j10 : this.j, j11 != r1 ? j11 : this.k, j12 != 16 ? j12 : this.l);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof qc9)) {
            return false;
        }
        qc9 qc9Var = (qc9) obj;
        return f9b.a(this.a, qc9Var.a) && f9b.a(this.b, qc9Var.b) && f9b.a(this.c, qc9Var.c) && f9b.a(this.d, qc9Var.d) && f9b.a(this.e, qc9Var.e) && f9b.a(this.f, qc9Var.f) && f9b.a(this.g, qc9Var.g) && f9b.a(this.h, qc9Var.h) && f9b.a(this.i, qc9Var.i) && f9b.a(this.j, qc9Var.j) && f9b.a(this.k, qc9Var.k) && f9b.a(this.l, qc9Var.l);
    }

    public final int hashCode() {
        return Long.hashCode(this.l) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31), this.j, 31), this.k, 31);
    }
}
