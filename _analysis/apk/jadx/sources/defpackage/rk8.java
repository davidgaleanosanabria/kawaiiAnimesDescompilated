package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class rk8 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public rk8(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof rk8)) {
            return false;
        }
        rk8 rk8Var = (rk8) obj;
        return f9b.a(this.a, rk8Var.a) && f9b.a(this.b, rk8Var.b) && f9b.a(this.c, rk8Var.c) && f9b.a(this.d, rk8Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }
}
