package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class tr9 {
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

    public tr9(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10) {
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
    }

    public final long a(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.c : this.e;
        }
        return z2 ? this.h : this.j;
    }

    public final long b(boolean z, boolean z2) {
        if (z) {
            return z2 ? this.b : this.d;
        }
        return z2 ? this.g : this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof tr9)) {
            return false;
        }
        tr9 tr9Var = (tr9) obj;
        return f9b.a(this.a, tr9Var.a) && f9b.a(this.b, tr9Var.b) && f9b.a(this.c, tr9Var.c) && f9b.a(this.d, tr9Var.d) && f9b.a(this.e, tr9Var.e) && f9b.a(this.f, tr9Var.f) && f9b.a(this.g, tr9Var.g) && f9b.a(this.h, tr9Var.h) && f9b.a(this.i, tr9Var.i) && f9b.a(this.j, tr9Var.j);
    }

    public final int hashCode() {
        return Long.hashCode(this.j) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31), this.d, 31), this.e, 31), this.f, 31), this.g, 31), this.h, 31), this.i, 31);
    }
}
