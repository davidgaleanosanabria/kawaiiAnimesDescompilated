package defpackage;

/* JADX INFO: compiled from: r8-map-id-24dc0fd0101331642c866da720077f15808490b0e26c437b64a19659683d9592 */
/* JADX INFO: loaded from: classes.dex */
public final class m05 {
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public m05(long j, long j2, long j3, long j4) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = j4;
    }

    public final m05 a(long j, long j2, long j3, long j4) {
        return new m05(j != 16 ? j : this.a, j2 != 16 ? j2 : this.b, j3 != 16 ? j3 : this.c, j4 != 16 ? j4 : this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof m05)) {
            return false;
        }
        m05 m05Var = (m05) obj;
        return f9b.a(this.a, m05Var.a) && f9b.a(this.b, m05Var.b) && f9b.a(this.c, m05Var.c) && f9b.a(this.d, m05Var.d);
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + dl4.d(dl4.d(Long.hashCode(this.a) * 31, this.b, 31), this.c, 31);
    }
}
