package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class fa1 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public fa1(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final fa1 a(long j, long j2, long j3, long j4) {
        return new fa1(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof fa1)) {
            return false;
        }
        fa1 fa1Var = (fa1) obj;
        return f9b.a(this.a, fa1Var.a) && f9b.a(this.b, fa1Var.b) && f9b.a(this.c, fa1Var.c) && f9b.a(this.d, fa1Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }
}
