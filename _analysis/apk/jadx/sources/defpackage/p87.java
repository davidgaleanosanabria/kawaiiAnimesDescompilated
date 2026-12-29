package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class p87 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;

    public p87(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
        this.h = j8;
    }

    public final p87 a(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8) {
        return new p87(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d, j5 != 16 ? j5 : this.e, j6 != 16 ? j6 : this.f, j7 != 16 ? j7 : this.g, j8 != 16 ? j8 : this.h);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof p87)) {
            return false;
        }
        p87 p87Var = (p87) obj;
        return f9b.a(this.a, p87Var.a) && f9b.a(this.e, p87Var.e) && f9b.a(this.b, p87Var.b) && f9b.a(this.c, p87Var.c) && f9b.a(this.f, p87Var.f) && f9b.a(this.d, p87Var.d) && f9b.a(this.g, p87Var.g) && f9b.a(this.h, p87Var.h);
    }

    public final int hashCode() {
        return Long.hashCode(this.h) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.e, 31), this.b, 31), this.c, 31), this.f, 31), this.d, 31), this.g, 31);
    }
}
