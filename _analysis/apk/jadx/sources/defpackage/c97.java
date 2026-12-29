package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class c97 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public c97(long j, long j2, long j3, long j4, long j5, long j6, long j7) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
        this.e = j5;
        this.f = j6;
        this.g = j7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c97)) {
            return false;
        }
        c97 c97Var = (c97) obj;
        return f9b.a(this.a, c97Var.a) && f9b.a(this.d, c97Var.d) && f9b.a(this.b, c97Var.b) && f9b.a(this.e, c97Var.e) && f9b.a(this.c, c97Var.c) && f9b.a(this.f, c97Var.f) && f9b.a(this.g, c97Var.g);
    }

    public final int hashCode() {
        return Long.hashCode(this.g) + dl4.d(dl4.d(dl4.d(dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.d, 31), this.b, 31), this.e, 31), this.c, 31), this.f, 31);
    }
}
